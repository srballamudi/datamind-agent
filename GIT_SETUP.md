# Git & GitHub Setup Guide

## ✅ Local Git Repository

Your project is now under version control locally. Here's what was set up:

```
Repository:    C:\Users\askmb\Downloads\spring-di-demo\.git
Branch:        master
Initial Commit: 3d848d7
Files Tracked: 18
```

## 🚀 Next Steps: Push to GitHub

### Option 1: Create New Repository on GitHub

1. **Go to GitHub:** https://github.com/new
2. **Create repository:**
   - Name: `datamind-agent` (or your choice)
   - Description: "AI-powered database query agent with Spring Boot & LangChain4j"
   - Visibility: Public or Private
   - **Do NOT initialize with README** (you already have one)
3. **Copy the repository URL** (HTTPS or SSH)

### Option 2: Link to Existing Repository

If you already have a GitHub repo, get its URL from the repo's Code button.

---

## 📌 Add Remote & Push

### Using HTTPS (Easier for first time):

```powershell
cd c:\Users\askmb\Downloads\spring-di-demo

# Add remote
git remote add origin https://github.com/YOUR-USERNAME/datamind-agent.git

# Rename branch (GitHub uses 'main' by default)
git branch -M main

# Push
git push -u origin main
```

### Using SSH (Recommended):

```powershell
# Add remote
git remote add origin git@github.com:YOUR-USERNAME/datamind-agent.git

# Push
git push -u origin main
```

---

## 🔑 GitHub Authentication

### HTTPS (Token-based):
1. Generate Personal Access Token: https://github.com/settings/tokens
2. When prompted for password, use the token
3. Optionally save credentials: `git config --global credential.helper wincred`

### SSH (Key-based):
1. Generate SSH key: `ssh-keygen -t ed25519 -C "your-email@example.com"`
2. Add to GitHub: https://github.com/settings/keys
3. Test: `ssh -T git@github.com`

---

## 📋 Git Workflow

### Daily Development:

```powershell
# See changes
git status

# Stage changes
git add .
# or specific files:
git add src/main/java/com/example/demo/agent/DataAgent.java

# Commit
git commit -m "Add feature X"

# Push to GitHub
git push
```

### Creating Feature Branches:

```powershell
# Create branch
git checkout -b feature/add-conversation-memory

# Work on it...
git add .
git commit -m "Implement conversation memory"

# Push branch
git push -u origin feature/add-conversation-memory

# Create Pull Request on GitHub
# Then merge when ready
```

### Common Commands:

```powershell
# View history
git log --oneline

# See differences
git diff

# Undo last commit (keep changes)
git reset --soft HEAD~1

# Undo last commit (discard changes)
git reset --hard HEAD~1

# Switch branches
git checkout main

# Delete branch
git branch -d feature/old-feature
```

---

## .gitignore Review

Your `.gitignore` already ignores:
- ✅ `target/` - Maven build artifacts
- ✅ `.idea/` - IntelliJ IDEA
- ✅ `.vscode/` - VS Code
- ✅ `*.class` - Compiled Java files
- ✅ `*.jar` - JAR files
- ✅ `.env` - Environment files
- ✅ `*.log` - Log files

**Never commit:**
- API keys or secrets
- Passwords
- `.env` files
- Build outputs

---

## 📊 GitHub Repository Tips

### Add Badges to README.md:

```markdown
[![Java](https://img.shields.io/badge/Java-17-orange)](https://www.oracle.com/java/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.3.4-green)](https://spring.io/projects/spring-boot)
[![License](https://img.shields.io/badge/License-MIT-blue)](LICENSE)
```

### Create Issues:
- GitHub Issues → New Issue
- Label as `bug`, `feature`, `enhancement`, etc.

### Create Project Board:
- GitHub Projects → New project
- Track tasks and progress
- Link to issues/PRs

---

## 🔒 Protect Main Branch

In GitHub settings:

1. Go to **Settings → Branches**
2. Add rule for `main` branch:
   - Require pull request reviews
   - Require branches to be up to date
   - Dismiss stale PR reviews
3. Enforce: Direct pushes to main are blocked

---

## 📚 Resources

- **Git Docs:** https://git-scm.com/doc
- **GitHub Guides:** https://guides.github.com/
- **GitHub Flow:** https://guides.github.com/introduction/flow/

---

## Commands Cheat Sheet

| Command | Purpose |
|---------|---------|
| `git init` | Initialize repo |
| `git add .` | Stage all changes |
| `git commit -m "msg"` | Create commit |
| `git push` | Upload to GitHub |
| `git pull` | Download from GitHub |
| `git status` | Show changes |
| `git log` | View history |
| `git branch` | List branches |
| `git checkout -b name` | Create branch |
| `git merge name` | Merge branch |

---

**Next:** Push to GitHub and start collaborating! 🚀
