<#
.SYNOPSIS
    Commits every new, modified, or deleted file as its own separate Git commit
    and pushes all commits to the remote repository.

.DESCRIPTION
    Instead of bundling multiple changed or untracked files into one commit,
    this script inspects all pending files (expanding untracked folders with -uall),
    sorts them chronologically by modification time, creates one commit per file,
    and pushes the branch to origin.

.PARAMETER DryRun
    Preview the files and commit messages without creating commits or pushing.

.PARAMETER NoPush
    Create one commit per file locally without pushing to GitHub.
#>
[CmdletBinding()]
param(
    [switch]$DryRun,
    [switch]$NoPush
)

$ErrorActionPreference = 'Continue'

function Get-CommitMessage {
    param(
        [string]$StatusCode,
        [string]$RelativePath,
        [string]$OldPath
    )

    if ($StatusCode -match '^[RC]') {
        return "Rename $OldPath to $RelativePath"
    }

    $verb = if ($StatusCode -eq '??' -or $StatusCode[0] -eq 'A' -or $StatusCode[1] -eq 'A') {
        'Add'
    } elseif ($StatusCode[0] -eq 'D' -or $StatusCode[1] -eq 'D') {
        'Remove'
    } else {
        'Update'
    }

    $normalized = $RelativePath -replace '\\', '/'
    $parts = $normalized -split '/'
    $leaf = $parts[-1]
    $folder = if ($parts.Count -gt 1) { ($parts[0..($parts.Count - 2)] -join '/') } else { '' }

    # Keep full filename for dotfiles (e.g. .gitignore) and non-Java files; strip .java for Java classes
    $displayName = if ($leaf.StartsWith('.')) {
        $leaf
    } elseif ($leaf.EndsWith('.java', [System.StringComparison]::OrdinalIgnoreCase)) {
        [System.IO.Path]::GetFileNameWithoutExtension($leaf)
    } else {
        $leaf
    }

    if ([string]::IsNullOrWhiteSpace($folder)) {
        return "$verb $displayName"
    }

    return "$verb $displayName ($folder)"
}

function Unquote-GitPath {
    param([string]$RawPath)
    $trimmed = $RawPath.Trim()
    if ($trimmed.StartsWith('"') -and $trimmed.EndsWith('"') -and $trimmed.Length -ge 2) {
        return $trimmed.Substring(1, $trimmed.Length - 2)
    }
    return $trimmed
}

$repoRoot = (& git rev-parse --show-toplevel 2>$null)
if ($LASTEXITCODE -ne 0 -or [string]::IsNullOrWhiteSpace($repoRoot)) {
    Write-Host 'Error: Current directory is not inside a Git repository.' -ForegroundColor Red
    exit 1
}
$repoRoot = $repoRoot.Trim()

Push-Location -LiteralPath $repoRoot
try {
    $branch = (& git branch --show-current 2>$null)
    if ($LASTEXITCODE -ne 0 -or [string]::IsNullOrWhiteSpace($branch)) {
        Write-Host 'Error: HEAD is detached. Please check out a branch (e.g., Main) first.' -ForegroundColor Red
        exit 1
    }
    $branch = $branch.Trim()

    $rawStatus = @(& git -c core.quotepath=false status --porcelain=v1 -uall)
    if ($LASTEXITCODE -ne 0) {
        Write-Host 'Error: Failed to read git status.' -ForegroundColor Red
        exit 1
    }

    $pendingItems = @()
    $hasRenameOrCopy = $false

    foreach ($line in $rawStatus) {
        if ([string]::IsNullOrWhiteSpace($line) -or $line.Length -lt 4) {
            continue
        }

        $code = $line.Substring(0, 2)
        $pathPart = $line.Substring(3)

        if ($code -match 'U' -or $code -eq 'AA' -or $code -eq 'DD') {
            Write-Host "Error: Unmerged conflict detected at '$pathPart'. Resolve conflicts first." -ForegroundColor Red
            exit 1
        }

        $oldPath = $null
        $targetPath = $pathPart
        if ($code -match '^[RC]') {
            $hasRenameOrCopy = $true
            $splitIdx = $pathPart.IndexOf(' -> ')
            if ($splitIdx -ge 0) {
                $oldPath = Unquote-GitPath $pathPart.Substring(0, $splitIdx)
                $targetPath = Unquote-GitPath $pathPart.Substring($splitIdx + 4)
            } else {
                $targetPath = Unquote-GitPath $pathPart
            }
        } else {
            $targetPath = Unquote-GitPath $pathPart
        }

        $fullPath = Join-Path $repoRoot ($targetPath -replace '/', '\')
        $sortTime = if (Test-Path -LiteralPath $fullPath) {
            (Get-Item -LiteralPath $fullPath -Force).LastWriteTimeUtc
        } else {
            [datetime]::MaxValue
        }

        $pendingItems += [PSCustomObject]@{
            StatusCode = $code
            Path       = $targetPath
            OldPath    = $oldPath
            SortTime   = $sortTime
            Message    = Get-CommitMessage -StatusCode $code -RelativePath $targetPath -OldPath $oldPath
        }
    }

    if ($pendingItems.Count -eq 0) {
        Write-Host 'Working tree is clean — no uncommitted files found.' -ForegroundColor Yellow

        if (-not $NoPush -and -not $DryRun) {
            $aheadCount = (& git rev-list --count "origin/$branch..HEAD" 2>$null)
            if ($LASTEXITCODE -eq 0 -and [int]$aheadCount -gt 0) {
                Write-Host "Found $aheadCount unpushed local commit(s). Pushing to origin/$branch..." -ForegroundColor Cyan
                & git push -u origin $branch
                if ($LASTEXITCODE -ne 0) {
                    Write-Host 'Error: git push failed.' -ForegroundColor Red
                    exit 1
                }
                Write-Host "Successfully pushed $aheadCount commit(s) to origin/$branch." -ForegroundColor Green
            }
        }
        exit 0
    }

    $orderedItems = @($pendingItems | Sort-Object -Property SortTime, Path)
    $total = $orderedItems.Count

    Write-Host ''
    Write-Host "Found $total file(s) to commit one by one on branch '$branch':" -ForegroundColor Cyan
    for ($i = 0; $i -lt $total; $i++) {
        $item = $orderedItems[$i]
        Write-Host ("  [{0}/{1}] {2}  ->  ""{3}""" -f ($i + 1), $total, $item.Path, $item.Message)
    }
    Write-Host ''

    if ($DryRun) {
        Write-Host 'Dry run complete. No commits or pushes were made.' -ForegroundColor Yellow
        exit 0
    }

    # Unstage pre-staged non-rename changes so each commit contains strictly one file
    if (-not $hasRenameOrCopy) {
        & git reset -q HEAD 2>$null
    }

    $committedCount = 0
    for ($i = 0; $i -lt $total; $i++) {
        $item = $orderedItems[$i]
        $stepNum = $i + 1

        if ($hasRenameOrCopy) {
            if ($item.OldPath) {
                & git add -A -- $item.OldPath $item.Path
                if ($LASTEXITCODE -ne 0) {
                    Write-Host "Error: Failed to stage '$($item.Path)'." -ForegroundColor Red
                    exit 1
                }
                & git commit -m $item.Message -- $item.OldPath $item.Path
            } else {
                & git add -A -- $item.Path
                if ($LASTEXITCODE -ne 0) {
                    Write-Host "Error: Failed to stage '$($item.Path)'." -ForegroundColor Red
                    exit 1
                }
                & git commit -m $item.Message -- $item.Path
            }
        } else {
            & git add -A -- $item.Path
            if ($LASTEXITCODE -ne 0) {
                Write-Host "Error: Failed to stage '$($item.Path)'." -ForegroundColor Red
                exit 1
            }

            & git diff --cached --quiet -- $item.Path
            if ($LASTEXITCODE -eq 0) {
                Write-Host "  [$stepNum/$total] Skipped '$($item.Path)' (no effective changes)." -ForegroundColor Yellow
                continue
            }

            & git commit -m $item.Message
        }

        if ($LASTEXITCODE -ne 0) {
            Write-Host "Error: Failed to commit '$($item.Path)'." -ForegroundColor Red
            exit 1
        }

        $committedCount++
        Write-Host ("  [{0}/{1}] Committed: {2}" -f $stepNum, $total, $item.Message) -ForegroundColor Green
    }

    if ($NoPush) {
        Write-Host ''
        Write-Host "Created $committedCount commit(s) locally (-NoPush specified)." -ForegroundColor Green
        exit 0
    }

    Write-Host ''
    Write-Host "Pushing $committedCount commit(s) to origin/$branch..." -ForegroundColor Cyan
    & git push -u origin $branch
    if ($LASTEXITCODE -ne 0) {
        Write-Host "Error: Local commits succeeded ($committedCount), but 'git push' failed. Check network/remote status and push again." -ForegroundColor Red
        exit 1
    }

    Write-Host ''
    Write-Host "Done! $committedCount separate commit(s) created and pushed to origin/$branch." -ForegroundColor Green
}
finally {
    Pop-Location
}
