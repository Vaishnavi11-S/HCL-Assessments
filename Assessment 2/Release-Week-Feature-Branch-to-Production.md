git switch -c feature/invoice
git add invoice.c
git commit -m "Add invoice generation"
git fetch origin
git merge origin/main

# Resolve the conflict in invoice.c manually.
# Keep both changes and remove all conflict markers.

git add invoice.c
git commit
git push -u origin feature/invoice
git switch main
git pull origin main
git merge --no-ff feature/invoice -m "Merge feature/invoice into main"
git push origin main
git branch -d feature/invoice
git push origin --delete feature/invoice
