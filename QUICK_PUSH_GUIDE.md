# 🚀 Quick Guide: Push to GitHub

## Option 1: Using the Batch Script (Easiest for Windows)

1. Double-click `push-to-github.bat` in the project folder
2. Follow the instructions shown
3. Create your GitHub repo when prompted
4. Run the final push command

## Option 2: Manual Commands (Copy & Paste)

### Step 1: Open PowerShell or Git Bash
```powershell
cd C:\Users\HP\Downloads\movies\demospringbootg2
```

### Step 2: Stage and Commit All Changes
```bash
git add .
git commit -m "Complete banking application with locale fixes and documentation"
```

### Step 3: Create a GitHub Repository
1. Go to: https://github.com/new
2. Repository name: **demospringbootg2**
3. Description: "Spring Boot Banking Application"
4. **DO NOT** check "Initialize with README"
5. Click **Create repository**

### Step 4: Connect and Push
Replace `YOUR_USERNAME` with your actual GitHub username:

```bash
git remote add origin https://github.com/YOUR_USERNAME/demospringbootg2.git
git branch -M main
git push -u origin main
```

### If Remote Already Exists:
```bash
git remote set-url origin https://github.com/YOUR_USERNAME/demospringbootg2.git
git push -u origin main
```

## ✅ Verification

After pushing, visit your repository URL:
```
https://github.com/YOUR_USERNAME/demospringbootg2
```

You should see all your files including:
- ✅ README.md
- ✅ src/ folder with all Java code
- ✅ pom.xml
- ✅ templates/ folder
- ✅ And all other project files

## 🔐 Authentication

If GitHub asks for authentication:
- **Username**: Your GitHub username
- **Password**: Use a [Personal Access Token](https://github.com/settings/tokens) (NOT your account password)

To create a token:
1. Go to: https://github.com/settings/tokens
2. Click "Generate new token (classic)"
3. Select scopes: `repo` (full control)
4. Copy the token and use it as your password

## 🎉 Done!

Your project is now on GitHub! Share the link with others:
```
https://github.com/YOUR_USERNAME/demospringbootg2
```

## Need Help?

Common issues:
- **"remote origin already exists"**: Use `git remote remove origin` first
- **"authentication failed"**: Use a Personal Access Token instead of password
- **"rejected"**: Try `git pull origin main --rebase` then push again

