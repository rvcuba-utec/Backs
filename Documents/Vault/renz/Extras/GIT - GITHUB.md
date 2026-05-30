### 2. Initial Configuration

Bash

```
# Set your identity (do this once)
git config --global user.name "Your Name"
git config --global user.email "your.email@example.com"

# Editor for commit messages
git config --global core.editor vim    # or code, nano, notepad, etc.

# Line ending normalization (recommended)
git config --global core.autocrlf input   # macOS/Linux
# git config --global core.autocrlf true   # Windows

# Check settings
git config --global --list
```

### 3. Creating a Repository

**Initialize a new repo:**

Bash

```
mkdir my-project
cd my-project
git init
```

**Clone an existing repo:**

Bash

```
git clone https://github.com/user/repo.git
# or with SSH: git clone git@github.com:user/repo.git
```

### 4. Basic Workflow (The Core Loop)

text

```
Working Directory → Staging Area (Index) → Repository
```

**Key commands:**

Bash

```# Check status
git status

# Stage files
git add file.txt              # single file
git add *.js                  # pattern
git add .                     # everything
git add -p                    # interactive patch

# Unstage (remove from index)
git restore --staged file.txt

# Commit
git commit -m "Add login feature"

# Commit + stage all tracked files in one go
git commit -am "Fix bug"

# View commit history
git log
git log --oneline --graph --all   # nice compact view
git log -p file.txt               # changes to a file
```

**Useful aliases** (add to ~/.gitconfig):

ini

```
[alias]
  st = status
  ci = commit
  co = checkout
  br = branch
  lg = log --oneline --graph --all
```

### 5. Branching

Bash

```
# Create and switch to new branch
git checkout -b feature/new-ui
# or (newer way)
git switch -c feature/new-ui

# List branches
git branch
git branch -a          # remote too

# Switch branches
git switch main
git checkout main

# Rename branch
git branch -m old-name new-name

# Delete branch
git branch -d feature/old
```

### 6. Merging

Bash

```
# From main branch
git switch main
git merge feature/new-ui

# If fast-forward is possible → clean history
# Otherwise → merge commit
```

**Merge conflicts:** Git marks conflicts in files:

diff

```
<<<<<<< HEAD
Current changes
=======
Incoming changes
>>>>>>> feature/new-ui
```

Edit manually → git add the file → git commit.

### 7. Rebasing (Cleaner History)

Bash

```
git switch feature/new-ui
git rebase main

# Interactive rebase (powerful!)
git rebase -i HEAD~3     # edit last 3 commits
```

**Golden rule**: Never rebase public/shared branches.

### 8. Remote Repositories (GitHub, GitLab, Bitbucket)

Bash

```
# Add remote
git remote add origin https://github.com/user/repo.git

# Push
git push -u origin main          # first time
git push                         # subsequent

# Pull (fetch + merge)
git pull
# or separately:
git fetch origin
git merge origin/main

# Push a new branch
git push -u origin feature/new-ui
```

**Common remote operations:**

Bash

```
git remote -v                    # list remotes
git remote rename origin github
git fetch --all --prune          # update all
```

### 9. Stashing

Temporarily save unfinished work:

Bash

```
git stash push -m "WIP login"
git stash list
git stash pop                    # apply and remove
git stash apply stash@{1}        # apply specific
git stash drop stash@{0}
```

### 10. Undoing Things

|Situation|Command|
|---|---|
|Undo last commit (keep changes)|git reset --soft HEAD~1|
|Undo last commit (discard)|git reset --hard HEAD~1|
|Change last commit message|git commit --amend|
|Unmodify a file|git restore file.txt|
|Revert a commit (safe)|git revert <commit-hash>|
|Recover lost commit|git reflog then git reset|

### 11. Advanced / Useful Commands

**Tagging:**

Bash

```
git tag v1.0.0
git tag -a v1.0.0 -m "Release 1.0"
git push --tags
```

**Cherry-pick:**

Bash

```
git cherry-pick <commit-hash>
```

**Submodules:**

Bash

```
git submodule add https://github.com/user/lib.git libs/lib
git submodule update --init --recursive
```

**Worktrees (multiple branches at once):**

Bash

```
git worktree add ../feature-branch feature/new-ui
```

**Blame & Bisect:**

Bash

```
git blame file.txt
git bisect start
git bisect bad
git bisect good <good-commit>
```

### 12. .gitignore

Create .gitignore file:

text

```
# Example
node_modules/
*.log
.env
dist/
```

Global ignore: git config --global core.excludesfile ~/.gitignore_global

### 13. Git Flow / Modern Workflows

**Classic Git Flow:**

- main (production)
- develop (integration)
- feature/, release/, hotfix/

**Modern (GitHub Flow):**

- main is always deployable
- Short-lived feature branches
- Pull Requests for review

### 14. Best Practices

1. Commit often, with small focused changes.
2. Write meaningful commit messages (imperative mood).
3. Use branches for everything new.
4. Pull before you start working.
5. Never force push to shared branches (git push --force-with-lease is safer).
6. Review your changes before committing (git diff --staged).
7. Keep history clean but don't obsess.

**Good commit message:**

text

```
Add user authentication using JWT

- Implement login/register endpoints
- Add password hashing with bcrypt
- Include refresh token logic
```

### 15. GUI Tools (Optional)

- **GitHub Desktop**
- **GitKraken** (visual)
- **Sourcetree**
- VS Code built-in Git support (excellent)
- **Tower** (paid, very good)

### Quick Command Reference

Bash

```
git status
git add .
git commit -m "msg"
git push
git pull
git branch -a
git switch -c new-branch
git merge branch
git rebase main
git stash
git log --oneline --graph
```

**Learning Resources:**

- Official: [https://git-scm.com/book/en/v2](https://git-scm.com/book/en/v2) (free Pro Git book)
- Visual: [https://learngitbranching.js.org/](https://learngitbranching.js.org/)
- Interactive: [https://gitimmersion.com/](https://gitimmersion.com/)

Practice by creating a small project and pushing it to GitHub. The more you use Git daily, the more natural it becomes.

You now have a **complete foundation**. Start using it and refer back when you hit specific scenarios. Happy coding! 🚀
