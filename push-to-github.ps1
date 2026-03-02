# Script to push the project to GitHub
# Run this script in PowerShell

Write-Host "=== Pushing demospringbootg2 to GitHub ===" -ForegroundColor Green
Write-Host ""

# Navigate to project directory
Set-Location "C:\Users\HP\Downloads\movies\demospringbootg2"

# Check git status
Write-Host "Checking git status..." -ForegroundColor Cyan
git status

# Stage all changes
Write-Host "`nStaging all changes..." -ForegroundColor Cyan
git add .

# Commit changes
Write-Host "`nCommitting changes..." -ForegroundColor Cyan
git commit -m "Fix locale settings and number formatting - Changed from Arabic numerals to standard French numerals"

# Check if remote exists
Write-Host "`nChecking for remote repository..." -ForegroundColor Cyan
$remoteExists = git remote -v

if ($remoteExists) {
    Write-Host "Remote repository already configured:" -ForegroundColor Yellow
    git remote -v

    # Push to existing remote
    Write-Host "`nPushing to existing remote..." -ForegroundColor Cyan
    $branch = git branch --show-current
    git push -u origin $branch

    Write-Host "`n✓ Successfully pushed to GitHub!" -ForegroundColor Green
} else {
    Write-Host "No remote repository configured." -ForegroundColor Yellow
    Write-Host ""
    Write-Host "Please follow these steps:" -ForegroundColor Yellow
    Write-Host "1. Create a new repository on GitHub (https://github.com/new)" -ForegroundColor White
    Write-Host "2. DO NOT initialize it with README, .gitignore, or license" -ForegroundColor White
    Write-Host "3. Copy the repository URL (e.g., https://github.com/yourusername/demospringbootg2.git)" -ForegroundColor White
    Write-Host "4. Run the following commands:" -ForegroundColor White
    Write-Host ""
    Write-Host "   git remote add origin https://github.com/yourusername/demospringbootg2.git" -ForegroundColor Cyan
    Write-Host "   git branch -M main" -ForegroundColor Cyan
    Write-Host "   git push -u origin main" -ForegroundColor Cyan
    Write-Host ""
    Write-Host "Or run this script again after adding the remote." -ForegroundColor Yellow
}

Write-Host "`nPress any key to continue..."
$null = $Host.UI.RawUI.ReadKey("NoEcho,IncludeKeyDown")

