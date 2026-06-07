# Design Document

## 1. Design Goals

This project will be a console-based Java information management system for Honor of Kings. The design focuses on:

* Meeting the coursework requirements clearly.
* Separating menu flow, business logic, file I/O, and input validation.
* Demonstrating required Java concepts in a readable way.
* Keeping the project explainable for a first-year Java student.
* Supporting high-score evidence through CSV persistence, recommendation logic, testing evidence, and Git history.

The project will not start with a GUI. The console version is the priority because it is easier to test, easier to explain, and better suited to the required Java concepts.

## 2. Package Structure

The source code will use this package structure:

| Package | Purpose |
| --- | --- |
| `hok` | Contains `Main`, the console entry point. |
| `hok.model` | Contains core data model classes. |
| `hok.service` | Contains business logic services. |
| `hok.storage` | Contains CSV save and load logic. |
| `hok.util` | Contains input helper and data initializer classes. |
| `hok.enums` | Contains fixed category enums. |
| `hok.interfacepkg` | Contains project interfaces. |

This structure prevents `Main.java` from becoming a giant class. `Main` should mainly display menus, read choices, and call service methods.

## 3. Model Classes

### Person

`Person` will be an abstract superclass for users of the system.

Main fields:

* `id`
* `name`
* `username`
* `password`
* `role`

Main responsibility:

* Store common account information shared by players and admins.
* Provide common getters and setters.
* Support polymorphism by allowing the logged-in user to be stored as a `Person`.

Reason for abstract class:

* The system should not create a plain `Person`.
* A real user should be either a `Player` or an `Admin`.

### Player

`Player` extends `Person` and represents a game player.

Main fields:

* `level`
* `teamId`
* `ownedHeroIds`
* `matchCount`
* `winCount`

Main responsibility:

* Store player performance and hero ownership.
* Calculate win rate.
* Produce a display summary through `Reportable`.

### Admin

`Admin` extends `Person` and represents a user who can manage system data.

Main fields:

* `permissionLevel`

Main responsibility:

* Identify users who can access admin data management features.
* Demonstrate role-based permission checks with `AuthenticationService`.

### Hero

`Hero` represents a playable Honor of Kings hero.

Main fields:

* `heroId`
* `name`
* `heroType`
* `difficulty`
* `attack`
* `defense`
* `health`
* `compatibleEquipmentIds`

Main responsibility:

* Store hero details and base stats.
* Store compatible equipment links by equipment ID.
* Produce a readable detail report.

### Equipment

`Equipment` represents an item that can be recommended or ranked.

Main fields:

* `equipmentId`
* `name`
* `equipmentType`
* `price`
* `usageCount`
* `averageRating`
* `description`

Main responsibility:

* Store item information.
* Provide data for equipment statistics and recommendations.

### Team

`Team` represents an esports team.

Main fields:

* `teamId`
* `name`
* `region`
* `playerIds`

Main responsibility:

* Store team identity and member IDs.
* Support team overview features such as average level and win rate.

Relationship type:

* A team aggregates players. Players can still be stored in the main player collection and referenced by ID.

### MatchRecord

`MatchRecord` stores one match result.

Main fields:

* `matchId`
* `date`
* `teamAId`
* `teamBId`
* `winningTeamId`
* `result`
* `heroIds`
* `playerIds`
* `mvpPlayerId`
* `notes`

Main responsibility:

* Store match history.
* Connect teams, selected heroes, participant players, MVP player, result, and date.
* Support match lookup by player or team.

## 4. Interfaces

### Reportable

`Reportable` will define a method such as:

```java
String getReport();
```

Planned implementing classes:

* `Player`
* `Hero`
* `Equipment`
* `Team`
* `MatchRecord`

Note: `Admin` does not implement `Reportable` because admin accounts are primarily used for permission control, not for public information display.

Why this is meaningful:

* Different model classes can provide their own report text.
* Services and menu code can display summaries without needing to know every field.
* This demonstrates interface usage and polymorphism in a simple way.

## 5. Enums

The project will use enums to avoid unclear string categories.

| Enum | Example Values | Used By |
| --- | --- | --- |
| `Role` | `ADMIN`, `PLAYER` | `Person`, login checks |
| `HeroType` | `TANK`, `WARRIOR`, `MAGE`, `ASSASSIN`, `MARKSMAN`, `SUPPORT` | `Hero`, recommendation logic |
| `EquipmentType` | `ATTACK`, `MAGIC`, `DEFENSE`, `MOVEMENT`, `JUNGLE`, `SUPPORT` | `Equipment`, ranking logic |
| `MatchResult` | `TEAM_A_WIN`, `TEAM_B_WIN`, `DRAW` | `MatchRecord` |

Using enums makes invalid categories less likely and makes the code easier to read.

## 6. Service Classes

### GameDataManager

`GameDataManager` stores the main collections and provides safe access methods.

Main collections:

* `List<Player> players`
* `List<Admin> admins`
* `List<Hero> heroes`
* `List<Equipment> equipment`
* `List<Team> teams`
* `List<MatchRecord> matchRecords`

Optional lookup maps:

* `HashMap<String, Player> playerById`
* `HashMap<String, Hero> heroById`
* `HashMap<String, Equipment> equipmentById`
* `HashMap<String, Team> teamById`

The lists keep ordered display data. The maps can make ID lookup faster and clearer. If maps are used, they must be refreshed when records are added, edited, or deleted.

Main methods:

* `initializeData()`
* `getAllPlayers()`
* `getAllAdmins()`
* `getAllHeroes()`
* `getAllEquipment()`
* `getAllTeams()`
* `getAllMatchRecords()`
* `findPlayerById(String id)`
* `findPlayerByName(String name)`
* `findPlayerByUsername(String username)`
* `findAdminByUsername(String username)`
* `findTeamById(String id)`
* `findTeamByName(String name)`
* `findHeroById(String id)`
* `findHeroByName(String name)`
* `findEquipmentById(String id)`
* `findEquipmentByName(String name)`
* `findMatchRecordById(String id)`
* Add, edit, and delete methods for admin management.

### AuthenticationService

`AuthenticationService` handles login and logout.

Main responsibilities:

* Check username and password against players and admins.
* Store the current user as a `Person`.
* Return whether the current user is an admin or player.
* Prevent player users from accessing admin-only functions.

Polymorphism evidence:

* `currentUser` can be declared as `Person`.
* The object can actually be a `Player` or an `Admin`.

### PlayerProfileService

`PlayerProfileService` handles limited self-editing for logged-in player users.

Main responsibilities:

* Allow only logged-in `Player` users to edit their own profile.
* Allow changes only to the player's name and password.
* Prevent players from editing ID, role, team, level, win count, match count, or owned heroes.
* Reject admin and unauthenticated access with clear messages.
* Refresh `GameDataManager` lookup indexes after a name change.

### SearchService

`SearchService` handles display queries.

Main responsibilities:

* Player lookup by ID or name.
* Team overview by ID or name.
* Hero details by name.
* Case-insensitive searching and trimming extra spaces.
* Graceful messages when records are not found.

### RankingService

`RankingService` handles statistics and sorted outputs.

Main responsibilities:

* Equipment statistics.
* Match history by player participation or team with last-N filtering.
* Hero pick rate summary for the displayed match history.
* Player leaderboard with user-selected top X output.

Equipment ranking formula:

```text
equipmentScore = usageCount * 0.4 + averageRating * 0.4 + compatibleHeroCount * 0.2
```

Explanation:

* `usageCount` rewards commonly used equipment.
* `averageRating` rewards equipment quality.
* `compatibleHeroCount` rewards equipment that fits many heroes.

The values can be displayed to one or two decimal places.

Leaderboard formula:

```text
playerScore = winRate * 0.5 + level * 0.3 + matchCount * 0.2
```

Tie handling:

* Sort by the selected main score first.
* If tied, sort by player level in descending order.
* If still tied, sort by player name in ascending alphabetical order.

This keeps ranking behavior predictable and easy to explain.

Match history enhancement:

```text
heroPickRate = heroAppearancesInDisplayedMatches / displayedMatchCount * 100%
```

The match history menu asks for the last N matches to display. If fewer than N matches exist for the selected player or team, all available matches are displayed. Player history filters records by participant player IDs stored in `MatchRecord`. The hero pick rate summary uses only the displayed matches so the rate matches the visible report.

Stage 7 implementation note:

* Equipment statistics use the documented equipment score formula and display usage count, average rating, compatible hero count, and final score.
* Match history can be searched by player or team. Player match history now uses `MatchRecord` participant player IDs.
* Final compliance update: match history asks for last N, limits the displayed records, and prints a hero pick rate summary for the displayed matches.
* Leaderboard output asks for top X and shows separate sections for win rate, level, match count, and custom score.
* The custom score remains `playerScore = winRate * 0.5 + level * 0.3 + matchCount * 0.2`.

### RecommendationService

`RecommendationService` is the high-score extension feature.

Planned recommendation:

* Recommend equipment for a hero.
* Recommend equipment for a player based on owned heroes.

Equipment recommendation formula:

```text
recommendationScore = compatibilityScore * 0.5 + averageRating * 0.3 + usageScore * 0.2
```

Where:

* `compatibilityScore` is `1.0` if the equipment is compatible with the selected hero, otherwise `0.0`.
* `averageRating` is normalized from the equipment rating.
* `usageScore` is normalized from usage count.

For player recommendations:

* Check the player's owned heroes.
* Score equipment based on how many owned heroes it is compatible with.
* Prefer high-rated and frequently used equipment.

The recommendation feature should stay simple and explainable. It should not try to simulate the full game.

Stage 11 implementation note:

* The implemented recommendation feature recommends equipment for a hero or for a player.
* For hero recommendations, `compatibilityScore` is `1.0` when the item is directly compatible with the hero and `0.0` otherwise.
* For player recommendations, `compatibilityScore` is the proportion of the player's owned heroes that are compatible with the item.
* Rating is normalized as `averageRating / 5.0`.
* Usage is normalized as `usageCount / maxUsageCount`.
* The implemented formula is `recommendationScore = compatibilityScore * 0.5 + normalizedRating * 0.3 + normalizedUsage * 0.2`.

## 7. Storage Class

### FileStorageService

`FileStorageService` handles CSV file persistence.

Main responsibilities:

* Save players, admins, heroes, equipment, teams, and match records.
* Load players, admins, heroes, equipment, teams, and match records.
* Use the `data/` folder.
* Handle `IOException` and missing files gracefully.
* Avoid external libraries.

Planned files:

| File | Main Contents |
| --- | --- |
| `data/players.csv` | Player ID, name, username, password, level, team ID, hero IDs, match count, win count |
| `data/admins.csv` | Admin ID, name, username, password, permission level |
| `data/heroes.csv` | Hero ID, name, type, difficulty, attack, defense, health, compatible equipment IDs |
| `data/equipment.csv` | Equipment ID, name, type, price, usage count, average rating, description |
| `data/teams.csv` | Team ID, name, region, player IDs |
| `data/matches.csv` | Match ID, date, team A ID, team B ID, winning team ID, result, hero IDs, participant player IDs, MVP player ID, notes |

Relationship storage rule:

* CSV files should store related records by ID, not by copying whole object text.
* Example: `teams.csv` stores player IDs, and `players.csv` stores owned hero IDs.

Simple list fields can use a separator such as `|` inside one CSV cell:

```text
p001,Fly,fly,player123,15,t001,h001|h002|h003,30,21
```

Stage 10 implementation note:

* CSV files use a header row followed by one record per line.
* Relationship fields store IDs separated by `|`, such as `h001|h002|h003`.
* The implemented files are `players.csv`, `admins.csv`, `heroes.csv`, `equipment.csv`, `teams.csv`, and `matches.csv`.
* `matches.csv` includes participant player IDs so player match history can be filtered by actual participation.
* Plain text fields are kept simple; commas are replaced with spaces during save so the project can use straightforward `split(",")` loading without external libraries.
* Missing files are reported during load, and existing in-memory data is kept for the missing category.

If a file is missing during load:

* Show a clear message.
* Keep current initialized data if possible.
* Do not crash the program.

## 8. Utility Classes

### InputHelper

`InputHelper` safely reads console input.

Main responsibilities:

* Read strings.
* Read integers with retry.
* Read menu choices.
* Avoid `InputMismatchException` crashes.
* Trim unnecessary spaces.

### DataInitializer

`DataInitializer` creates the default sample dataset.

Main responsibilities:

* Create at least 3 teams.
* Create at least 15 players.
* Create at least 15 heroes.
* Create at least 20 equipment items.
* Create at least 10 match records.
* Ensure each player owns at least 3 heroes.
* Ensure each hero has at least 2 compatible equipment items.

## 9. Main Menu Design

`Main.java` will contain the console loop and call services.

Planned menu:

```text
1. Login
2. Player Lookup
3. Team Overview
4. Hero Details
5. Equipment Statistics
6. Match History
7. Leaderboard
8. Recommendation
9. Admin Data Management
10. Save Data
11. Load Data
12. Edit My Profile
0. Exit
```

Rules for `Main`:

* Do not store most business logic in `Main`.
* Use `InputHelper` for input.
* Use services for actual features.
* Check admin permission before admin data management, saving data, and loading data.
* Check player permission before limited profile editing.
* Show friendly messages for invalid choices.

## 10. Relationships

Inheritance:

* `Player` extends `Person`.
* `Admin` extends `Person`.

Interface implementation:

* `Player`, `Hero`, `Equipment`, `Team`, and `MatchRecord` implement `Reportable`.

Aggregation:

* `Team` aggregates players by storing player IDs.
* `GameDataManager` aggregates all main data collections.

Association:

* `Player` is associated with `Hero` through owned hero IDs.
* `Hero` is associated with `Equipment` through compatible equipment IDs.
* `MatchRecord` is associated with teams, heroes, participant players, and MVP player by ID. Note: `MatchRecord` stores selected hero IDs at match level rather than exact player-to-hero mappings for simplicity.
* Services are associated with `GameDataManager` because they use its data.

Composition evidence:

* `GameDataManager` can be considered a composer of its internal collections because it creates and owns the main in-memory data lists during program execution.

Composition is not heavily used because the same records need to be shared across the system. For example, a `Player` should not be destroyed just because a `Team` changes. ID-based relationships make this easier to save and load.

## 11. Admin Management Design

Admin users should be able to:

* Add, edit, and delete players.
* Add, edit, and delete heroes.
* Add, edit, and delete equipment.
* Add, edit, and delete teams.
* Add, edit, and delete match records.

Validation rules:

* Do not allow duplicate IDs.
* Show a message if the target record does not exist.
* Keep delete behavior simple and documented.
* Warn if deleting a record may leave references in other records.

The first implementation can keep relationship cleanup simple, as long as limitations are explained honestly.

## 12. Design Risks

| Risk | Design Response |
| --- | --- |
| `Main.java` becomes too large | Keep feature logic in service classes. |
| CSV relationship loading becomes confusing | Store relationships using IDs and document each file format. |
| Admin CRUD becomes too complicated | Implement simple operations first and avoid advanced validation beyond coursework needs. |
| Recommendation logic becomes unrealistic | Use a simple scoring formula that can be explained in the report. |
| Rankings are unclear | Document formulas and tie handling. |
| Null pointer errors | Check for missing records before displaying details. |
| Project is hard to explain | Avoid external libraries and keep model/service names direct. |

## 13. Expected Java Concept Evidence

| Requirement | Design Evidence |
| --- | --- |
| Abstract class | `Person` |
| Inheritance | `Player extends Person`, `Admin extends Person` |
| Interface | `Reportable` |
| Encapsulation | Private fields and public methods in model classes |
| Polymorphism | `Person currentUser` in `AuthenticationService` |
| Collections | `List`, `ArrayList`, optional `HashMap` |
| Exception handling | Input validation and CSV I/O handling |
| File I/O | `FileStorageService` |
| Enums | `Role`, `HeroType`, `EquipmentType`, `MatchResult` |
