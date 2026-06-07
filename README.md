# AI-Assisted Information Management System for Honor of Kings

## Project Overview

This project is a console-based Java information management system for Honor of Kings. It manages players, admins, heroes, equipment, teams, match records, rankings, recommendations, and CSV persistence.

The project was developed in stages with Git commits, AI prompt evidence, reviewer notes, and manual testing evidence. The priority is a readable first-year Java console application rather than a GUI.

## How to Compile and Run

From the project root, run the following commands in PowerShell:

```powershell
if (Test-Path out) { Remove-Item out -Recurse -Force }
New-Item -ItemType Directory -Force out | Out-Null
$sources = Get-ChildItem -Recurse -Filter *.java src | ForEach-Object { $_.FullName }
javac -encoding UTF-8 -d out $sources
java -cp out hok.Main
```

Optional note: a `cmd /c` command using `@sources.txt` can work in simple folder paths, but it is path-sensitive and can fail when the project path contains spaces. The PowerShell commands above are the recommended version.

## Default Login Accounts

| Role | Username | Password |
| --- | --- | --- |
| Admin | `admin` | `admin123` |
| Player | `p001` | `player123` |

Other default player usernames follow the player IDs, such as `p002`, `p003`, and so on, with password `player123`.

## Implemented Features

* Login and logout for admin and player accounts.
* Role-based access control for Admin Data Management.
* Player lookup by ID or name.
* Team overview by ID or name.
* Hero details by hero name or ID, including compatible equipment and recommended equipment.
* Equipment statistics with a custom ranking formula.
* Match history lookup by player participation or team with last-N filtering and hero pick rate summary.
* Player leaderboard by top X, win rate, level, match count, and custom score.
* Equipment recommendation for a hero.
* Equipment recommendation for a player based on owned heroes.
* Player self-edit for limited personal information: name and password only.
* Admin add, edit, delete, and list operations for players, heroes, equipment, teams, and match records.
* Admin-only save data to CSV files in the `data` folder.
* Admin-only load data from CSV files in the `data` folder.
* Invalid input handling for menu choices and number fields.

## Java Concepts Used

| Java Concept | Project Evidence |
| --- | --- |
| Abstract class | `Person` is an abstract parent class. |
| Inheritance | `Player` and `Admin` extend `Person`. |
| Interface | `Reportable` is implemented by several model classes. |
| Encapsulation | Model fields are private with constructors, getters, setters, and helper methods. |
| Polymorphism | `AuthenticationService` stores the current user as a `Person`. |
| Collections | `List`, `ArrayList`, `Map`, and `HashMap` manage project data and lookups. |
| Enums | `Role`, `HeroType`, `EquipmentType`, and `MatchResult` represent fixed categories. |
| Exception handling | Input parsing and file I/O errors are handled gracefully. |
| File I/O | `FileStorageService` saves and loads CSV data. |

## AI Usage Summary

AI was used as an assistant for planning, design, implementation, review, fixes, documentation, and evidence tracking. Prompt records are stored in [ai/prompts.md](ai/prompts.md), and agent activity notes are stored in [ai/agent-log.md](ai/agent-log.md).

The project includes human checkpoints. Most manual testing results in [docs/test-cases.md](docs/test-cases.md) were filled by the human tester, and later corrected cases were updated only after real program runs instead of fabricated outputs.

## Testing Summary

Testing evidence includes compile checks, smoke tests, an AI reviewer pass, and human manual test cases.

Manual test cases are recorded in [docs/test-cases.md](docs/test-cases.md). They cover login/logout, lookup features, team and hero reports, statistics, match history, leaderboard, recommendation, admin data management, admin-only save/load, invalid input, and exit.

The `Actual Output`, `Result`, and `Bug Found` fields are based on real program runs. Earlier fields were filled by the human tester; final corrected fields were updated after rechecking the relevant console inputs.

## Known Limitations

* The program is console-based; no GUI is implemented.
* CSV parsing is intentionally simple and uses comma-separated fields with `|` for ID lists.
* Text commas are sanitized during save to keep CSV loading simple.
* Admin delete operations warn about related references but do not fully cascade cleanup.
* Player match history uses match participant IDs; hero picks are still stored at match level, not as exact player-to-hero assignments.
* Admin edit operations require re-entering full record details rather than editing one field at a time.
