# Architecture Risk Review

This document records final architecture risks and how the project design controls them.

## Risk: Giant Main Class

Problem:
Putting all menu logic, data storage, search logic, ranking formulas, persistence, and admin management into `Main.java` would weaken the Java design score.

Design response:
`Main.java` stays mostly responsible for menu flow. Search, ranking, recommendation, authentication, profile editing, admin management, file storage, data initialization, and input validation are separated into service or utility classes.

## Risk: Unclear ID Relationships

Problem:
Players, teams, heroes, equipment, and match records are related. Saving full object text inside other objects would make CSV loading confusing and hard to explain.

Design response:
Relationships are stored by IDs. Examples include player-owned hero IDs, hero-compatible equipment IDs, team player IDs, match team/hero/MVP IDs, and match participant player IDs. This is simpler to save, load, display, and explain.

## Risk: CSV Loading Inconsistency

Problem:
CSV data can be missing, incomplete, or invalid.

Design response:
`FileStorageService` checks whether each CSV file exists, keeps existing data when a file is missing, skips invalid rows, and reports skipped rows. It also refreshes indexes after loading.

## Risk: Admin Deletes Leaving References

Problem:
Deleting a player, hero, equipment item, or team can leave IDs in other records.

Design response:
The project keeps delete behavior simple and warns the user that related references are not fully cleaned automatically. This limitation is documented in README and design evidence. Full cascading cleanup was not added because it would increase complexity and risk late in the project.

## Risk: Recommendation Logic Becomes Too Complex

Problem:
A realistic game recommendation engine could become difficult to explain and test.

Design response:
`RecommendationService` uses an explainable score based on compatibility, normalized rating, and normalized usage. The formula is documented and remains separate from ranking logic.

## Risk: GUI Increases Complexity

Problem:
Adding Swing or JavaFX late could create layout, event-handling, and testing problems while not being required for the core marks.

Design response:
The project stays console-based. The console version already demonstrates OOP design, data management, authentication, file I/O, Git evidence, AI evidence, and manual testing evidence.

## Risk: First-Year Explainability

Problem:
Overly advanced abstractions, external libraries, or hidden generated code would make the project harder to explain.

Design response:
The project uses plain Java classes, simple collections, CSV file I/O, direct menu flow, and clear service boundaries. No external libraries are required.

## Final Compliance Fix Risk Control

Player self-edit was implemented in `PlayerProfileService` instead of placing all logic in `Main.java`. Match history last-N filtering and hero pick rate were implemented inside `RankingService`, preserving service separation.

The final requirement fixes also keep save/load permission checks in `Main`, storage details in `FileStorageService`, top-X leaderboard logic in `RankingService`, participant-based player match filtering in `RankingService`, and hero-detail recommendation output in `SearchService`.
