# Project Plan

## 1. Project Goal

The goal of this coursework project is to build a console-based Java information management system for the game Honor of Kings. The system will manage players, admins, heroes, equipment, teams, and match records.

My aim is not only to make the program run, but also to prepare a complete coursework submission. This means the final project should include readable Java code, design documentation, AI usage evidence, Git history evidence, manual test cases, and a final review before GitHub upload.

The project will focus on a console application first. A GUI is not prioritized because the required Java concepts and data management functions are more important for the marking criteria. A simple and reliable console program is better than an unfinished GUI.

## 2. Requirement Analysis

The system must support the following main functions:

* Login and logout for admins and players.
* Player lookup by ID or name.
* Team overview with player list and basic statistics.
* Hero details, including type, attributes, and compatible equipment.
* Equipment statistics and ranking.
* Match history lookup.
* Leaderboard for player performance.
* Admin data management for players, heroes, equipment, teams, and matches.
* Save data to CSV files.
* Load data from CSV files.
* Recommendation feature as a high-score extension.

The project data must include at least:

* 3 teams.
* 15 players total, with at least 5 players in each team.
* 15 heroes.
* 20 equipment items.
* 10 match records.
* Each player should own at least 3 heroes.
* Each hero should have at least 2 compatible equipment items.

The program should handle invalid input gracefully. It should not crash if the user types the wrong menu option, enters an unknown player name, or tries to load a missing data file.

## 3. Required Java Concepts

This project will demonstrate the following Java concepts:

| Concept | Planned Evidence |
| --- | --- |
| Abstract class | `Person` will be abstract because both players and admins are people but should not be created as plain `Person` objects. |
| Inheritance | `Player` and `Admin` will extend `Person`. |
| Interface | `Reportable` will define a method for producing display summaries and will be implemented by model classes such as `Player`, `Hero`, `Equipment`, `Team`, and `MatchRecord`. |
| Encapsulation | Model fields will be private with constructors, getters, setters, and controlled update methods. |
| Polymorphism | The current logged-in user can be stored as a `Person`, while the real object may be a `Player` or `Admin`. |
| Collections | `ArrayList` and `List` will store ordered data, while `HashMap` can support faster lookup by ID or name. |
| Exception handling | Input errors and file I/O errors will be handled with `try-catch` blocks. |
| File I/O | CSV save and load will be implemented in `FileStorageService`. |
| Enums | `Role`, `HeroType`, `EquipmentType`, and `MatchResult` will make fixed categories clearer and safer. |

## 4. Class Design

The required model classes will be:

| Class | Responsibility |
| --- | --- |
| `Person` | Abstract parent class for shared ID, name, username, password, and role information. |
| `Player` | Stores player level, team name or team ID, owned heroes, match count, wins, and display summary. |
| `Admin` | Represents an admin user with permission to manage data. |
| `Hero` | Stores hero name, type, difficulty, attack, defense, health, and compatible equipment. |
| `Equipment` | Stores equipment name, type, price, usage count, rating, and description. |
| `Team` | Stores team ID, name, region, and team members. |
| `MatchRecord` | Stores match ID, date, two teams, result, selected heroes, MVP, and match notes. |

The supporting classes will be:

| Class | Responsibility |
| --- | --- |
| `Main` | Controls menu flow and calls service classes. It should not contain most business logic. |
| `GameDataManager` | Stores and manages all main collections. |
| `AuthenticationService` | Handles login, logout, and current user state. |
| `SearchService` | Handles player lookup, team overview, and hero detail queries. |
| `RankingService` | Handles equipment statistics, match history, and leaderboards. |
| `RecommendationService` | Provides high-score recommendation logic. |
| `FileStorageService` | Saves and loads CSV data files. |
| `InputHelper` | Reads and validates console input safely. |
| `DataInitializer` | Creates the starting sample dataset. |

## 5. UML Draft Plan

The design document will later include a text UML diagram. The planned relationships are:

* `Person` is the abstract superclass of `Player` and `Admin`.
* `Team` contains multiple `Player` objects.
* `Player` owns multiple `Hero` objects.
* `Hero` has compatible `Equipment` items.
* `MatchRecord` connects teams, selected heroes, match result, date, and MVP information.
* `GameDataManager` stores collections of players, admins, heroes, equipment, teams, and match records.
* `Main` uses service classes instead of doing all work directly.
* `FileStorageService` reads and writes files in the `data/` folder.
* `RecommendationService` uses hero, equipment, and player data to produce recommendations.

The UML should be simple enough to understand without special tools. A text-based UML is acceptable for this coursework and easier to keep in Git.

## 6. Data Design

The starting dataset will be created in `DataInitializer`. It should be large enough to demonstrate the system but not so large that it becomes difficult to explain.

Planned data:

* Teams such as Wolves, AG Super Play, and eStar Pro.
* At least 15 player records with IDs like `p001`, `p002`, and so on.
* Admin account with username `admin` and password `admin123`.
* Player demo account with username `p001` and password `player123`.
* At least 15 heroes with different `HeroType` values.
* At least 20 equipment items with different `EquipmentType` values.
* At least 10 match records using `MatchResult`.

The CSV persistence design will save separate files in the `data/` folder, likely:

* `players.csv`
* `admins.csv`
* `heroes.csv`
* `equipment.csv`
* `teams.csv`
* `matches.csv`

The format should use simple comma-separated text and avoid external libraries. If a data file is missing, the program should show a warning and continue using initialized data where possible.

Relationships between data files should be stored using IDs rather than full object text. For example, `teams.csv` can store player IDs, `players.csv` can store owned hero IDs, and `matches.csv` can store team IDs, hero IDs, and MVP player ID. This makes the file format easier to save, load, debug, and explain.

## 7. AI Usage Plan

AI will be used as a project assistant, not as a replacement for human review. The AI will help with planning, design, implementation, review, fixes, and documentation. However, the human student must still review key documents and manually test the final program.

The project will use the following AI roles:

* Architect Agent for plan, design, UML, and architecture checks.
* Implementation Agent for writing Java classes and features in small stages.
* Testing/Reviewer Agent for requirement checks and bug finding.
* Fix Agent for minimal fixes after review.
* Documentation Agent for README, test-case formatting, AI logs, and reflection drafts.

AI evidence will be stored in:

* `ai/prompts.md`
* `ai/agent-log.md`
* `ai/reflection.md`

The evidence files must not pretend that the human has reviewed or tested something before it actually happens.

## 8. Prompt Strategy

Prompts will be organized by development stage. Each prompt record should include:

* Time.
* Tool or model.
* Agent role.
* Related commit.
* The prompt text for that stage.
* A summary of what the AI did.
* A draft decision section with accepted, modified, and rejected parts.

For human review checkpoints, the AI will stop and ask the human to review the required files. If the human edits files manually, the AI will re-read the working tree, summarize the human changes, update evidence if needed, and commit the changes separately.

This is important because the coursework should show AI-assisted development with human control, not one unreviewed generated project.

## 9. Development Timeline

The planned stages are:

| Stage | Main Work |
| --- | --- |
| 0 | Create structure, Git repository, and starter evidence files. |
| 1 | Write `plan.md` and stop for human review. |
| 2 | Create design document and UML, then stop for human review. |
| 3 | Implement model classes, enums, and interface. |
| 4 | Implement `DataInitializer` and `GameDataManager`. |
| 5 | Implement menu skeleton and input helper. |
| 6 | Implement search features. |
| 7 | Implement ranking, equipment statistics, match history, and leaderboard. |
| 8 | Implement authentication and role-based permission. |
| 9 | Implement admin data management. |
| 10 | Implement CSV save and load. |
| 11 | Implement recommendation feature. |
| 12 | Run strict AI reviewer pass. |
| 13 | Apply minimal fixes and stop for human functional review. |
| 14 | Create manual test cases and stop for human testing output. |
| 15 | Update README and reflection draft. |
| 16 | Export Git history. |
| 17 | Run final pre-push review and stop before GitHub push. |

Commits should be meaningful and stage-based, not one giant commit at the end.

The final Git history should contain at least 12 meaningful commits. Commit messages should use clear prefixes such as `[Human]`, `[AI-Architect]`, `[AI-Implementation]`, `[AI-Review]`, `[Fix]`, `[Test]`, and `[Docs]` to show the development process.

## 10. Testing Plan

Testing will include compile checks, smoke tests, reviewer checks, and manual test cases.

Compile command:

```powershell
Get-ChildItem -Recurse -Filter *.java src | ForEach-Object { $_.FullName } > sources.txt
javac -encoding UTF-8 -d out '@sources.txt'
```

PowerShell note: the Java argfile should be quoted as `'@sources.txt'` so PowerShell passes it to `javac` correctly.

Run command after `Main.java` exists:

```powershell
java -cp out hok.Main
```

Manual tests will cover:

* Admin login success.
* Player login success.
* Wrong password.
* Player lookup by ID.
* Player lookup by name.
* Unknown player lookup.
* Team overview.
* Hero details.
* Equipment statistics.
* Match history.
* Leaderboard.
* Recommendation feature.
* Admin add/edit/delete operations.
* Save data.
* Load data.
* Invalid input handling.
* Exit.

Actual output fields in `docs/test-cases.md` must be filled by the human after real testing. They must not be invented by AI.

## 11. Risk Analysis

The main risks are:

| Risk | Prevention |
| --- | --- |
| `Main.java` becomes too large | Keep business logic in service classes and use `Main` mainly for menu flow. |
| Data relationships become confusing | Keep IDs and names simple, document relationships, and avoid unnecessary systems. |
| CSV load/save becomes fragile | Use simple file formats and handle missing or invalid files with clear messages. |
| Admin management becomes too complex | Implement simple CRUD features first and document limitations honestly. |
| AI evidence becomes shallow | Update `ai/prompts.md` and `ai/agent-log.md` at every stage. |
| Manual testing is accidentally fabricated | Leave actual output fields for the human tester only. |
| Project becomes too advanced to explain | Use first-year-friendly Java code and avoid external libraries. |
| Git history is weak | Commit after every stage with meaningful messages. |

## 12. Final Reflection Placeholder

The final reflection will be drafted in `ai/reflection.md` near the end of the project. It should discuss:

* Which AI tools or models were used.
* Which prompts were useful.
* Which AI suggestions were accepted, modified, or rejected.
* How AI-generated code was checked.
* What bugs were found and fixed.
* Which Java concepts became clearer.
* Which parts still need more human confidence.
* Which parts were mainly AI-assisted and which parts were mainly human-reviewed.

Personal experience and final opinions must be reviewed and edited by the human student before submission.
