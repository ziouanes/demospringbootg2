@echo off
REM Quick Git Push Script for Windows
echo ====================================
echo Pushing to GitHub
echo ====================================
echo.

cd /d "C:\Users\HP\Downloads\movies\demospringbootg2"

echo Staging all files...
git add .

echo.
echo Committing changes...
git commit -m "Complete banking application with locale fixes"

echo.
echo Checking current remote...
git remote -v

echo.
echo Current branch:
git branch --show-current

echo.
echo ====================================
echo Next Steps:
echo ====================================
echo.
echo 1. Create a new repository on GitHub: https://github.com/new
echo    - Name: demospringbootg2
echo    - DO NOT initialize with README
echo.
echo 2. After creating the repo, run these commands:
echo.
echo    git remote add origin https://github.com/YOUR_USERNAME/demospringbootg2.git
echo    git branch -M main
echo    git push -u origin main
echo.
echo Or if remote already exists:
echo    git push -u origin main
echo.
echo ====================================
pause

