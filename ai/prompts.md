# AI Prompt Evidence

## Prompt 01

Time: 2026-06-03 14:36:39 +08:00
Tool/Model: Codex / GPT-5.5
Agent Role: Implementation Agent
Related Commit: 15c7be6

### My Prompt

Start now from Stage 0.

Goal:
Create project structure, initialize Git, and create empty evidence files.

Tasks:
1. Create project directories.
2. Create .gitignore.
3. Create README.md.
4. Create plan.md.
5. Create docs/design.md.
6. Create docs/uml.md.
7. Create docs/test-cases.md.
8. Create ai/prompts.md.
9. Create ai/agent-log.md.
10. Create ai/reflection.md.
11. Create data folder.
12. Initialize Git if not already initialized.
13. Commit initial structure.

If the project folder already exists, inspect the current tree first, run git status if Git is initialized, and continue safely without deleting existing work.

### AI Response Summary

* Inspected the current project folder and confirmed it was empty.
* Checked Git state and confirmed the folder was not yet a Git repository.
* Created the required coursework folder structure for source code, documentation, AI evidence, and data.
* Added starter documentation and evidence files with honest placeholder content.
* Added .gitignore for compiled output and temporary Java build files.
* Ran the required Java compile step; because Stage 0 has no Java source files yet, `javac` honestly reported no source files.
* Noted that Windows PowerShell requires quoting the Java argfile as `'@sources.txt'` to avoid treating `@` as splatting syntax.

### My Decision

Draft for human confirmation.

Accepted:

* Initial structure follows the required coursework layout.
* Evidence files are present from the beginning instead of being added later.

Modified:

* Evidence files are not empty because the project rules require prompt and agent-log records for every completed stage.

Rejected:

* No GUI or unrelated features were added.

Reason:

* The project needs a clean foundation before planning, design, implementation, testing, and GitHub preparation.
