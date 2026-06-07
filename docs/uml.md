# UML Draft

This file uses text-based UML so the class design can be read directly in GitHub without extra tools.

## 1. Core Class Relationship Diagram

```text
Person <|-- Player
Person <|-- Admin

Reportable <|.. Player
Reportable <|.. Hero
Reportable <|.. Equipment
Reportable <|.. Team
Reportable <|.. MatchRecord

Team o-- Player
Player --> Hero
Hero --> Equipment
MatchRecord --> Team
MatchRecord --> Hero
MatchRecord --> Player

GameDataManager --> Player
GameDataManager --> Admin
GameDataManager --> Hero
GameDataManager --> Equipment
GameDataManager --> Team
GameDataManager --> MatchRecord
GameDataManager --> all data collections

Main --> AuthenticationService
Main --> SearchService
Main --> RankingService
Main --> RecommendationService
Main --> FileStorageService
Main --> InputHelper
Main --> service classes

AuthenticationService --> GameDataManager
SearchService --> GameDataManager
RankingService --> GameDataManager
RecommendationService --> GameDataManager
FileStorageService --> GameDataManager
FileStorageService --> data files
RecommendationService --> Hero / Equipment / Player
DataInitializer --> GameDataManager
```

## 2. Class Details

```text
abstract class Person
--------------------------------
- id: String
- name: String
- username: String
- password: String
- role: Role
+ getId(): String
+ getName(): String
+ getUsername(): String
+ getPassword(): String
+ getRole(): Role
+ setName(name: String): void
+ setPassword(password: String): void
```

```text
class Player extends Person implements Reportable
--------------------------------
- level: int
- teamId: String
- ownedHeroIds: List<String>
- matchCount: int
- winCount: int
+ getWinRate(): double
+ addHero(heroId: String): void
+ removeHero(heroId: String): boolean
+ getReport(): String
```

```text
class Admin extends Person
--------------------------------
- permissionLevel: int
+ getPermissionLevel(): int
+ setPermissionLevel(permissionLevel: int): void
```

```text
class Hero implements Reportable
--------------------------------
- heroId: String
- name: String
- heroType: HeroType
- difficulty: int
- attack: int
- defense: int
- health: int
- compatibleEquipmentIds: List<String>
+ addCompatibleEquipment(equipmentId: String): void
+ getReport(): String
```

```text
class Equipment implements Reportable
--------------------------------
- equipmentId: String
- name: String
- equipmentType: EquipmentType
- price: int
- usageCount: int
- averageRating: double
- description: String
+ getReport(): String
```

```text
class Team implements Reportable
--------------------------------
- teamId: String
- name: String
- region: String
- playerIds: List<String>
+ addPlayer(playerId: String): void
+ removePlayer(playerId: String): boolean
+ getReport(): String
```

```text
class MatchRecord implements Reportable
--------------------------------
- matchId: String
- date: String
- teamAId: String
- teamBId: String
- winningTeamId: String
- result: MatchResult
- heroIds: List<String>
- playerIds: List<String>
- mvpPlayerId: String
- notes: String
+ involvesTeam(teamId: String): boolean
+ involvesHero(heroId: String): boolean
+ involvesPlayer(playerId: String): boolean
+ getReport(): String
```

## 3. Service And Utility Classes

```text
class GameDataManager
--------------------------------
- players: List<Player>
- admins: List<Admin>
- heroes: List<Hero>
- equipment: List<Equipment>
- teams: List<Team>
- matchRecords: List<MatchRecord>
+ initializeData(): void
+ getAllPlayers(): List<Player>
+ getAllAdmins(): List<Admin>
+ getAllHeroes(): List<Hero>
+ getAllEquipment(): List<Equipment>
+ getAllTeams(): List<Team>
+ getAllMatchRecords(): List<MatchRecord>
+ findPlayerById(id: String): Player
+ findPlayerByName(name: String): Player
+ findPlayerByUsername(username: String): Player
+ findAdminByUsername(username: String): Admin
+ findTeamById(id: String): Team
+ findTeamByName(name: String): Team
+ findHeroById(id: String): Hero
+ findHeroByName(name: String): Hero
+ findEquipmentById(id: String): Equipment
+ findEquipmentByName(name: String): Equipment
+ findMatchRecordById(id: String): MatchRecord
+ addPlayer(player: Player): boolean
+ updatePlayer(player: Player): boolean
+ deletePlayer(playerId: String): boolean
```

```text
class AuthenticationService
--------------------------------
- dataManager: GameDataManager
- currentUser: Person
+ login(username: String, password: String): boolean
+ logout(): void
+ getCurrentUser(): Person
+ isLoggedIn(): boolean
+ isAdmin(): boolean
```

```text
class SearchService
--------------------------------
- dataManager: GameDataManager
+ getPlayerLookupReport(keyword: String): String
+ getTeamOverviewReport(keyword: String): String
+ getHeroDetailsReport(heroName: String): String
```

```text
class RankingService
--------------------------------
- dataManager: GameDataManager
+ getEquipmentStatisticsReport(): String
+ getMatchHistoryForPlayer(playerIdOrName: String, lastN: int): String
+ getMatchHistoryForTeam(teamIdOrName: String, lastN: int): String
+ getLeaderboardReport(): String
+ getLeaderboardReport(topX: int): String
```

```text
class RecommendationService
--------------------------------
- dataManager: GameDataManager
+ recommendEquipmentForHero(heroName: String): String
+ recommendEquipmentForPlayer(playerIdOrName: String): String
```

```text
class FileStorageService
--------------------------------
- dataFolderPath: String
+ saveAll(dataManager: GameDataManager): boolean
+ loadAll(dataManager: GameDataManager): boolean
- savePlayers(players: List<Player>): void
- saveAdmins(admins: List<Admin>): void
- saveHeroes(heroes: List<Hero>): void
- saveEquipment(equipment: List<Equipment>): void
- saveTeams(teams: List<Team>): void
- saveMatches(matches: List<MatchRecord>): void
- loadPlayers(): List<Player>
- loadAdmins(): List<Admin>
- loadHeroes(): List<Hero>
- loadEquipment(): List<Equipment>
- loadTeams(): List<Team>
- loadMatches(): List<MatchRecord>
```

```text
class InputHelper
--------------------------------
- scanner: Scanner
+ readString(prompt: String): String
+ readInt(prompt: String, min: int, max: int): int
+ readMenuChoice(min: int, max: int): int
```

```text
class DataInitializer
--------------------------------
+ initialize(dataManager: GameDataManager): void
```

```text
class Main
--------------------------------
- dataManager: GameDataManager
- authService: AuthenticationService
- searchService: SearchService
- rankingService: RankingService
- recommendationService: RecommendationService
- storageService: FileStorageService
- inputHelper: InputHelper
+ main(args: String[]): void
- run(): void
- showMainMenu(): void
- handleAdminMenu(): void
- handleLeaderboard(): void
- handleSaveData(): void
- handleLoadData(): void
```

## 4. Enum Details

```text
enum Role
--------------------------------
ADMIN
PLAYER
```

```text
enum HeroType
--------------------------------
TANK
WARRIOR
MAGE
ASSASSIN
MARKSMAN
SUPPORT
```

```text
enum EquipmentType
--------------------------------
ATTACK
MAGIC
DEFENSE
MOVEMENT
JUNGLE
SUPPORT
```

```text
enum MatchResult
--------------------------------
TEAM_A_WIN
TEAM_B_WIN
DRAW
```

## 5. Relationship Notes

Inheritance:

* `Person <|-- Player`
* `Person <|-- Admin`

Aggregation:

* `Team o-- Player`
* `GameDataManager` aggregates all main collections.

Associations:

* `Player --> Hero`
* `Hero --> Equipment`
* `MatchRecord --> Team`
* `MatchRecord --> Hero`
* `MatchRecord --> Player`
* `RecommendationService --> Hero / Equipment / Player`

File persistence:

* `FileStorageService --> data files`
* Data files store IDs for relationships instead of full object text, including participant player IDs in `matches.csv`.

Menu dependency:

* `Main --> service classes`
* `Main` should call service methods rather than implementing feature logic directly.
