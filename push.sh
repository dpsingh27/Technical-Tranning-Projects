#!/bin/bash

# Stage all changes
git add -A

# Commit with a descriptive message
git commit -m "Add Java training projects: AnimalHierarchy, BankingSystem, exp3, exp4 with polymorphism examples"

# Push to the repository
git push origin main

# Show status
echo "Git status:"
git status
