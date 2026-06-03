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

## Prompt 02

Time: 2026-06-03 14:40:51 +08:00
Tool/Model: Codex / GPT-5.5
Agent Role: Architect Agent
Related Commit: 020b5ab

### My Prompt

Stage 1: plan.md

Goal:
Write a strong plan.md.

plan.md must include:

* Project Goal
* Requirement Analysis
* Required Java Concepts
* Class Design
* UML Draft Plan
* Data Design
* AI Usage Plan
* Prompt Strategy
* Development Timeline
* Testing Plan
* Risk Analysis
* Final Reflection Placeholder

Important:
plan.md should sound like a human project plan, not a generic AI-generated essay.

Mention:

* console application first
* GUI not prioritized
* RecommendationService as high-score feature
* CSV persistence
* Git evidence
* AI prompt evidence
* manual testing evidence

Stop at Checkpoint 1 after this stage.

### AI Response Summary

* Replaced the placeholder `plan.md` with a complete coursework project plan.
* Covered project goal, requirement analysis, required Java concepts, class design, UML plan, data design, AI usage, prompt strategy, timeline, testing, risks, and reflection placeholder.
* Prioritized a console application and explicitly rejected GUI work for now.
* Included CSV persistence, RecommendationService, Git evidence, AI prompt evidence, and manual testing evidence as high-score submission priorities.
* Ran the required compile step; because no Java source files exist yet, `javac` reported no source files.
* Checked that `Main.java` does not exist yet, so the smoke test was not run.

### My Decision

Human reviewed and edited `plan.md` on 2026-06-03 15:04:48 +08:00.

Accepted:

* The plan uses a staged workflow with human checkpoints.
* The plan keeps the project first-year friendly and console based.
* The plan includes RecommendationService, CSV persistence, Git evidence, AI evidence, and manual testing evidence.

Modified:

* The compile command is documented with PowerShell quoting for `'@sources.txt'` to avoid the splatting issue.
* The plan keeps data and features realistic instead of adding a GUI or advanced unrelated game mechanics.
* Human strengthened the data requirements so each player should own at least 3 heroes and each hero should have at least 2 compatible equipment items.
* Human clarified that `Reportable` should be implemented by several model classes.
* Human added `HashMap` as an optional collection for faster lookup by ID or name.
* Human clarified that CSV relationships should be stored using IDs.
* Human added a clear target of at least 12 meaningful Git commits with required prefixes.

Rejected:

* GUI implementation is not prioritized before core features are stable.
* Manual test actual outputs are not fabricated.

Reason:

* The plan should maximize coursework marks while staying understandable and honest about AI-assisted development.

## Prompt 03

Time: 2026-06-03 15:05:49 +08:00
Tool/Model: Codex / GPT-5.5
Agent Role: Architect Agent
Related Commit: 08fd501

### My Prompt

Stage 2: design.md and uml.md

Goal:
Create docs/design.md and docs/uml.md.

Design must include:

* class responsibilities
* inheritance
* association
* aggregation/composition
* interfaces
* service classes
* storage class
* enum usage
* recommendation feature
* file persistence design
* ranking formula
* tie handling

Text-based UML must include:

* Person <|-- Player
* Person <|-- Admin
* Team o-- Player
* Player --> Hero
* Hero --> Equipment
* MatchRecord --> Team
* MatchRecord --> Hero
* GameDataManager --> all data collections
* Main --> service classes
* FileStorageService --> data files
* RecommendationService --> Hero / Equipment / Player

Stop at Checkpoint 2 after this stage.

### AI Response Summary

* Replaced placeholder `docs/design.md` with a full architecture design document.
* Replaced placeholder `docs/uml.md` with a text-based UML draft.
* Documented model responsibilities, inheritance, aggregation, associations, interface usage, enum usage, service classes, storage design, and utility classes.
* Included CSV persistence design using IDs for relationships between files.
* Documented equipment ranking formula, player leaderboard formula, tie handling, and RecommendationService scoring.
* Verified the required UML relationship lines are present.
* Ran the required compile step; because Java implementation has not started yet, `javac` reported no source files.
* Checked that `Main.java` does not exist yet, so no smoke test was run.

### My Decision

Human reviewed and edited `docs/design.md` and `docs/uml.md` on 2026-06-03 15:27:03 +08:00.
Human Review Commit: PENDING

Accepted:

* The design keeps `Main.java` focused on menu flow and places feature logic in services.
* The design uses `Person`, `Player`, `Admin`, `Hero`, `Equipment`, `Team`, and `MatchRecord` as required model classes.
* The design includes CSV persistence and RecommendationService as high-score features.
* The design uses ID-based relationships to make save/load easier to explain.

Modified:

* Added literal summary UML lines such as `GameDataManager --> all data collections` and `Main --> service classes` to match the rubric wording.
* Used a text-based UML format so the design can be reviewed directly in GitHub.
* Human clarified that `Admin` does not implement `Reportable` because it is used mainly for permission control.
* Human added username and ID lookup methods that will be useful for authentication, search, storage, and admin management.
* Human strengthened the default data requirements so each player must own at least 3 heroes and each hero must have at least 2 compatible equipment items.
* Human changed the exit menu option from `12` to `0` for a more conventional console menu.
* Human added a simple composition explanation for `GameDataManager` owning the in-memory collections.
* Human added planned CSV load helper methods to the UML for `FileStorageService`.

Rejected:

* Did not add GUI design.
* Did not add unnecessary complex game simulation before core requirements are stable.

Reason:

* A clear architecture draft should be reviewed before Java implementation begins, reducing the chance of a giant `Main.java` or confusing data relationships.
