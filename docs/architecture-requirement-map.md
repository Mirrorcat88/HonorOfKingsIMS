# Architecture Requirement Map

This document maps the coursework requirements to the final project architecture. It is architecture evidence for the final compliance fix pass.

## Required Classes

| Requirement | Project Evidence | Architecture Role |
| --- | --- | --- |
| `Person` | `src/hok/model/Person.java` | Abstract superclass for system users. |
| `Player` | `src/hok/model/Player.java` | Player account and performance model; extends `Person`. |
| `Admin` | `src/hok/model/Admin.java` | Admin account model; extends `Person`. |
| `Hero` | `src/hok/model/Hero.java` | Playable hero model with type, stats, and compatible equipment IDs. |
| `Equipment` | `src/hok/model/Equipment.java` | Equipment model with type, price, usage, rating, and description. |
| `Team` | `src/hok/model/Team.java` | Team model that stores player IDs. |
| `MatchRecord` | `src/hok/model/MatchRecord.java` | Match model that connects teams, heroes, participant players, result, date, MVP, and notes. |

## Java Concepts

| Concept | Project Evidence |
| --- | --- |
| Abstract class | `Person` is declared abstract. |
| Inheritance | `Player` and `Admin` extend `Person`. |
| Interface | `Reportable` is implemented by `Player`, `Hero`, `Equipment`, `Team`, and `MatchRecord`. |
| Encapsulation | Model fields are private and accessed through constructors, getters, setters, and helper methods. |
| Polymorphism | `AuthenticationService` stores the current user as `Person`. |
| Collections | `GameDataManager` uses `List`, `ArrayList`, `Map`, and `HashMap`. |
| Exception handling | `InputHelper` handles invalid numeric input; `FileStorageService` handles I/O and invalid CSV rows. |
| File I/O | `FileStorageService` saves and loads CSV files in `data/`. |
| Enums | `Role`, `HeroType`, `EquipmentType`, and `MatchResult`. |
| Association | Player-to-hero, hero-to-equipment, and match-to-participant relationships are stored by IDs. |
| Aggregation | `Team` stores player IDs; `GameDataManager` owns the in-memory collections. |

## Core Functions And Services

| Function | Service Or Class |
| --- | --- |
| Login and logout | `AuthenticationService`, `Main` |
| Player lookup | `SearchService` |
| Team overview | `SearchService` |
| Hero details | `SearchService`, including recommended equipment output |
| Equipment statistics | `RankingService` |
| Match history | `RankingService`, filtered by player participation or team |
| Leaderboard | `RankingService`, with user-selected top X |
| Recommendation feature | `RecommendationService` |
| Admin data management | `AdminService`, `AdminMenuHandler` |
| Save and load data | `Main` admin checks, then `FileStorageService` |
| Player self-edit | `PlayerProfileService` |

## Main Class Boundary

`Main.java` mainly controls menu flow, reads user choices through `InputHelper`, and delegates work to services. It does not store the main data collections or implement the detailed report formulas.

## Persistence Boundary

`FileStorageService` is the only storage class. It handles CSV file creation, save, load, missing-file messages, skipped invalid rows, and ID-list relationship fields, including participant player IDs in `matches.csv`.

## Extra Feature Boundary

`RecommendationService` is the high-score extension. It keeps recommendation logic separate from `RankingService` and uses a simple formula based on compatibility, rating, and usage.

## Final Compliance Fix Evidence

| Final Fix Requirement | Project Evidence |
| --- | --- |
| Player self-edit supported | Menu option `12. Edit My Profile` delegates to `PlayerProfileService`; only name and password can change. |
| Player self-edit restricted | Admin and unauthenticated users receive access messages; players cannot edit ID, role, team, level, matches, wins, or owned heroes. |
| Last-N match history supported | `Main` asks for last N and passes it to `RankingService`. |
| Hero pick rate supported | `RankingService` prints hero appearances and pick rate for displayed matches. |
| Player match history uses participants | `MatchRecord` stores participant player IDs and `RankingService` filters player history with them. |
| Top X leaderboard supported | `Main` asks for top X and passes it to `RankingService`. |
| Hero details include recommendations | `SearchService` prints a recommended equipment section for hero detail reports. |
| Save/load restricted to admin | `Main` denies save/load unless the current user is an admin. |
