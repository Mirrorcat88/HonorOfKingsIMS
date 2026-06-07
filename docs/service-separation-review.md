# Service Separation Review

This document verifies that the final project keeps model, service, storage, and menu responsibilities separated.

## Core OOP Structure

| Check | Evidence | Result |
| --- | --- | --- |
| `Person` is abstract | `src/hok/model/Person.java` declares `public abstract class Person`. | Pass |
| `Player` extends `Person` | `src/hok/model/Player.java`. | Pass |
| `Admin` extends `Person` | `src/hok/model/Admin.java`. | Pass |
| Model classes use private fields | Core model fields are private. | Pass |
| `Reportable` is meaningful | `Player`, `Hero`, `Equipment`, `Team`, and `MatchRecord` implement it. | Pass |

## Service Classes

| Service | Responsibility |
| --- | --- |
| `AuthenticationService` | Login, logout, current user, role checks. |
| `PlayerProfileService` | Limited player self-edit for name and password. |
| `SearchService` | Player lookup, team overview, hero details, and hero-detail equipment recommendations. |
| `RankingService` | Equipment statistics, participant-based match history, last-N filtering, hero pick rate, and top-X leaderboard. |
| `RecommendationService` | Equipment recommendations for heroes and players. |
| `AdminService` | Add, edit, delete, and list operations for core data. |
| `GameDataManager` | Central in-memory collections and lookup indexes. |

## Storage Separation

`FileStorageService` handles file I/O. It saves and loads players, admins, heroes, equipment, teams, and match records through CSV files in `data/`. Match records include participant player IDs. This keeps persistence logic out of model classes and `Main.java`.

## Main Menu Boundary

`Main.java` displays menu options, reads user input, checks high-level access rules, and delegates feature work to services. It does not own the data collections and does not implement detailed formulas.

## Recommendation Boundary

`RecommendationService` is separated from `RankingService`. This keeps recommendation formulas from mixing with leaderboard and equipment statistics logic.

## Final Compliance Fix Verification

| Fix | Separation Evidence |
| --- | --- |
| Player self-edit | `Main` reads inputs and delegates update rules to `PlayerProfileService`. |
| Match history last N | `Main` reads the requested number; `RankingService` filters and formats displayed matches. |
| Hero pick rate | `RankingService` computes hero appearances and pick rates for displayed matches. |
| Player match participation | `MatchRecord` stores participant player IDs; `RankingService` filters player history with those IDs. |
| Top X leaderboard | `Main` reads top X; `RankingService` sorts and limits each leaderboard section. |
| Admin-only save/load | `Main` checks admin access before delegating persistence to `FileStorageService`. |
| Hero recommendation in details | `SearchService` appends a recommended equipment section to hero detail reports. |

## UML Consistency

The text UML remains consistent with the implemented design:

* `Person <|-- Player`
* `Person <|-- Admin`
* `Reportable <|.. Player`
* `Reportable <|.. Hero`
* `Reportable <|.. Equipment`
* `Reportable <|.. Team`
* `Reportable <|.. MatchRecord`
* `Main --> service classes`
* `FileStorageService --> data files`
* `GameDataManager --> all data collections`
