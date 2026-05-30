**Updated & Enhanced Git Tutorial**  
*(Installation section removed as requested)*

### 3. Creating a Repository (Quick Reminder)

```bash
mkdir my-project
cd my-project
git init

# Or clone existing
git clone https://github.com/user/repo.git
```

### 4. Basic Workflow + Handling Changes

```bash
git status          # Always run this first!
git add .           # Stage new files, modified files, deletions
git commit -m "Clear message"
```

**When you add, modify, or delete files:**

- **New file**: `git add newfile.txt` (or `git add .`)
- **Modified file**: `git add modified.txt`
- **Delete a file**:
  ```bash
  git rm oldfile.txt           # Delete + stage the deletion
  # or delete manually then:
  git add -u                   # Stage all deletions and modifications
  ```
- Commit and push:
  ```bash
  git commit -m "Remove old config file"
  git push
  ```

Git automatically tracks **added files**, **modified files**, and **deletions** once you `git add` them.

### 5. Branching + Pushing Branches

```bash
# Create and switch to new branch
git switch -c feature/new-payment

# Make changes → add → commit

# Push the new branch to remote (first time)
git push -u origin feature/new-payment
```

**After someone else adds a new branch:**

```bash
git fetch origin                    # Get latest info from remote
git branch -a                       # See all branches (remote ones appear as origin/xxx)
git switch feature/other-branch     # or git checkout -b feature/other-branch origin/feature/other-branch
```

**Delete a branch locally and remotely:**

```bash
# Delete locally
git branch -d feature/old-branch

# Delete on remote (GitHub/GitLab)
git push origin --delete feature/old-branch
```

**Someone deleted a branch (Only if you did checkout):**

```bash
# Deletes the link to GitHub
git fetch --prune

# Removes the folder from your computer
git branch -d branch-name
```

### 6. Syncing with Remote Changes (When Others Make Changes)

This is the most important part for team work.

```bash
# Best practice workflow every time you start working:
git fetch origin                    # Downloads all changes without merging
git switch main
git pull                            # or: git merge origin/main

# If you're on a feature branch:
git fetch origin
git rebase origin/main              # Cleaner history (recommended)
# or
git merge origin/main
```

**What `git fetch` vs `git pull` does:**

- `git fetch` → Safely downloads new commits, branches, tags, files added by others.
- `git pull` → `git fetch` + `git merge` (can create merge commits).

**When others add/delete files or branches:**

1. Run `git fetch origin`
2. `git status` will show if you're behind.
3. `git pull` or `git rebase` to bring changes into your local branch.
4. If there are conflicts → resolve them, `git add`, then continue.

### 7. Remote Repositories – Full Commands

```bash
git remote -v                       # Check remotes
git fetch --all --prune             # Update everything + remove deleted remote branches

# Push your changes (commits, new files, deletions)
git push

# Force push only when necessary (use with caution)
git push --force-with-lease         # Safer than --force
```

**Pushing specific things:**

- Push a new branch → `git push -u origin branch-name`
- Push tags → `git push --tags`
- Push deletions (of files or branches) → included automatically after `git rm` + commit, or using `--delete` for branches.

### 8. Stashing (When You Need to Pull but Have Uncommitted Changes)

```bash
git stash push -m "WIP database changes"
git pull                            # or git rebase
git stash pop                       # Bring your work back
```

### 9. Undoing & Recovery

```bash
git reflog                          # History of all actions (very useful after mistakes)
```

### Complete Daily Workflow (Recommended)

1. `git fetch origin`
2. `git switch main && git pull`
3. `git switch -c feature/your-task` (or continue on existing branch)
4. Work → `git add .` → `git commit -m "..."` (multiple times)
5. `git fetch origin` again
6. `git rebase origin/main` (or merge)
7. `git push -u origin feature/your-task`

**When someone else pushed changes:**
- You will see “Your branch is behind” in `git status`
- Run `git pull` or `git rebase` to update

### Quick Reference – Changes & Sync

| Action                            | Command                                      |
|-----------------------------------|----------------------------------------------|
| Add new file                      | `git add filename`                           |
| Delete file                       | `git rm filename`                            |
| Stage all changes + deletions     | `git add -A` or `git add .`                  |
| Push commits + files              | `git push`                                   |
| Create & push new branch          | `git switch -c name && git push -u origin name` |
| Delete remote branch              | `git push origin --delete branch-name`       |
| Get others' changes               | `git fetch origin`                           |
| Update your branch                | `git pull` or `git rebase origin/main`       |
| See all remote branches           | `git branch -a`                              |

You now have full coverage on:
- Adding files
- Deleting files
- Creating/deleting branches
- Pushing your changes
- Receiving and integrating changes made by others

Use this workflow consistently and Git will feel natural very quickly. Let me know if you want examples for specific scenarios (e.g., handling merge conflicts in detail or GitHub Pull Requests). Happy coding! 🚀

.gitignore

# Dependency directories
node_modules/
venv/
.venv/

# Build outputs
dist/
build/
*.pyc

# OS junk
.DS_Store
Thumbs.db

# Secrets
.env
*.log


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
