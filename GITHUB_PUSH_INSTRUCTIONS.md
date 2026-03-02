# GitHub Push Instructions for demospringbootg2

## Method 1: Using the PowerShell Script (Easiest)

1. Open PowerShell in the project directory
2. Run: `.\push-to-github.ps1`
3. Follow the instructions

## Method 2: Manual Steps

### Step 1: Create a GitHub Repository
1. Go to https://github.com/new
2. Repository name: `demospringbootg2` (or any name you prefer)
3. Description: "Spring Boot Banking Application with JPA, Thymeleaf, and MySQL"
4. **Important**: DO NOT initialize with README, .gitignore, or license
5. Click "Create repository"

### Step 2: Push Your Code
Open PowerShell or Git Bash in the project directory and run:

```bash
# Stage all files
git add .

# Commit changes
git commit -m "Initial commit - Banking application with locale fix"

# Add your GitHub repository as remote (replace YOUR_USERNAME with your GitHub username)
git remote add origin https://github.com/YOUR_USERNAME/demospringbootg2.git

# Rename branch to main (if needed)
git branch -M main

# Push to GitHub
git push -u origin main
```

### Step 3: Verify
Go to your GitHub repository URL and verify all files are uploaded.

## Recent Changes Included
- Fixed locale from fr_MA to fr_FR (no more Arabic numerals)
- Added LocaleResolver bean for consistent number formatting
- Updated all templates to use formatDecimal() instead of formatCurrency()
- Fixed Maven dependencies (removed non-existent test artifacts)

## Project Structure
```
demospringbootg2/
├── src/
│   ├── main/
│   │   ├── java/org/o7planning/demospringbootg2/
│   │   │   ├── entities/          # Client, Compte, Operation
│   │   │   ├── repositories/      # JPA Repositories
│   │   │   ├── web/               # Controllers
│   │   │   └── Demospringbootg2Application.java
│   │   └── resources/
│   │       ├── templates/         # Thymeleaf templates
│   │       ├── static/            # CSS & JS
│   │       └── application.properties
├── pom.xml
└── README.md (you should create this)
```

## Troubleshooting

### If you get "remote origin already exists"
```bash
git remote remove origin
git remote add origin https://github.com/YOUR_USERNAME/demospringbootg2.git
```

### If you need to force push
```bash
git push -f origin main
```

### If you have authentication issues
- Use a Personal Access Token instead of password
- Configure SSH keys: https://docs.github.com/en/authentication/connecting-to-github-with-ssh

