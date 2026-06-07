# Manual Test Cases

Stage 14 creates manual test cases for the console program. These cases are prepared for human testing after Checkpoint 4.

Important rule: testing results must not be fabricated. The `Actual Output`, `Result`, and `Bug Found` fields should be based on real program runs. Most original cases were filled by the human tester; post-audit corrected cases were updated only after rechecking the relevant console inputs.

Common setup before testing:

```powershell
$sources = Get-ChildItem -Recurse -Filter *.java src | ForEach-Object { $_.FullName }
javac -encoding UTF-8 -d out $sources
java -cp out hok.Main
```

## TC-001

Test ID: TC-001

Function Tested: Admin login success

Input:

```text
1
admin
admin123
0
```

Expected Output:

* Program accepts the admin username and password.
* Program displays `Login successful. Current user: System Admin (Admin)`.
* The next main menu shows `Current User: System Admin (Admin)`.
* Program exits with `Goodbye.` after option `0`.

Actual Output: [The system logged in successfully and displayed the current user as admin.]

Result: [Pass]

Bug Found: [None]

## TC-002

Test ID: TC-002

Function Tested: Player login success

Input:

```text
1
p001
player123
0
```

Expected Output:

* Program accepts the player username and password.
* Program displays `Login successful. Current user: Fly (Player)`.
* The next main menu shows `Current User: Fly (Player)`.
* Program exits with `Goodbye.` after option `0`.

Actual Output: [The system logged in successfully and displayed the current user as the player account.]

Result: [Pass]

Bug Found: [None]

## TC-003

Test ID: TC-003

Function Tested: Logout after successful login

Input:

```text
1
admin
admin123
1
y
0
```

Expected Output:

* Program logs in as `System Admin (Admin)`.
* Choosing option `1` again asks whether to log out.
* Entering `y` displays `Logged out successfully.`
* The next main menu shows `Current User: Not logged in`.
* Program exits with `Goodbye.` after option `0`.

Actual Output: [The system logged out successfully and the current user changed back to Not logged in.]

Result: [Pass]

Bug Found: [None]

## TC-004

Test ID: TC-004

Function Tested: Wrong password handling

Input:

```text
1
admin
wrongpass
0
```

Expected Output:

* Program displays `Login failed. Please check username and password.`
* The current user remains `Not logged in`.
* Program does not crash.
* Program exits with `Goodbye.` after option `0`.

Actual Output: [The system rejected the wrong password and returned to the main menu without crashing.]

Result: [Pass]

Bug Found: [None]

## TC-005

Test ID: TC-005

Function Tested: Player lookup by ID

Input:

```text
2
p001
0
```

Expected Output:

* Program displays `===== Player Lookup =====`.
* Report includes `ID: p001`.
* Report includes `Name: Fly`.
* Report includes team, level, matches, wins, win rate, owned heroes, and compatible equipment.
* Program exits with `Goodbye.` after option `0`.

Actual Output: [The system displayed the matching player's ID, name, team, level, win rate, owned heroes, and related information.]

Result: [Pass]

Bug Found: [None]

## TC-006

Test ID: TC-006

Function Tested: Player lookup by name

Input:

```text
2
Fly
0
```

Expected Output:

* Program displays `===== Player Lookup =====`.
* Report includes `ID: p001`.
* Report includes `Name: Fly`.
* Report includes owned heroes and compatible equipment information.
* Program exits with `Goodbye.` after option `0`.

Actual Output: [The system displayed the matching player's profile when searched by name.]

Result: [Pass]

Bug Found: [None]

## TC-007

Test ID: TC-007

Function Tested: Unknown player lookup

Input:

```text
2
unknown_player
0
```

Expected Output:

* Program displays `Player not found: unknown_player`.
* Program returns to the main menu without crashing.
* Program exits with `Goodbye.` after option `0`.

Actual Output: [The system showed a clear not-found message and returned to the menu without crashing.]

Result: [Pass]

Bug Found: [None]

## TC-008

Test ID: TC-008

Function Tested: Team overview

Input:

```text
3
t001
0
```

Expected Output:

* Program displays `===== Team Overview =====`.
* Report includes `ID: t001`.
* Report includes `Name: Wolves`.
* Report includes region, average level, total matches, wins, win rate, top player, and members.
* Program exits with `Goodbye.` after option `0`.

Actual Output: [The system displayed the team name, members, average level, win rate, and top player information.]

Result: [Pass]

Bug Found: [None]

## TC-009

Test ID: TC-009

Function Tested: Hero details

Input:

```text
4
Luban No7
0
```

Expected Output:

* Program displays `===== Hero Details =====`.
* Report includes `ID: h001`.
* Report includes `Name: Luban No7`.
* Report includes type, difficulty, attack, defense, health, compatible equipment, recommended equipment, and players who own this hero.
* Program exits with `Goodbye.` after option `0`.

Actual Output: [The system displayed the hero type, base stats, compatible equipment, recommended equipment, and related player information.]

Result: [Pass]

Bug Found: [None]

## TC-010

Test ID: TC-010

Function Tested: Equipment statistics

Input:

```text
5
0
```

Expected Output:

* Program displays `===== Equipment Statistics =====`.
* Report includes ranked equipment rows with name, usage, rating, hero count, and score.
* Report includes the formula `usageCount * 0.4 + averageRating * 0.4 + compatibleHeroCount * 0.2`.
* Program exits with `Goodbye.` after option `0`.

Actual Output: [The system displayed equipment statistics with ranking information and score-related values.]

Result: [Pass]

Bug Found: [None]

## TC-011

Test ID: TC-011

Function Tested: Match history

Input:

```text
6
1
2
p001
0
```

Expected Output:

* Program asks for match history type.
* Choosing `1` searches by player.
* Program asks for last N matches and accepts `2`.
* Report displays `===== Match History =====`.
* Report includes `Player: Fly | Team: Wolves`.
* Report includes `Requested Last N: 2`.
* Report includes `Displayed Matches: 2 of 6 available`.
* Report includes match rows with date, teams, opponent, result, winner, focus result, heroes, participants, MVP, and final record.
* Report includes `Hero Pick Rate Summary`.
* Program exits with `Goodbye.` after option `0`.

Actual Output: [The system displayed the match history for player Fly, requested last 2 matches, showed 2 of 6 available matches, listed opponents eStar Pro and AG Super Play, displayed participants and MVP information, showed record 1W-1L-0D, printed the hero pick rate summary, and returned to the menu before exiting normally.]

Result: [Pass]

Bug Found: [None]

## TC-012

Test ID: TC-012

Function Tested: Leaderboard

Input:

```text
7
5
0
```

Expected Output:

* Program displays `===== Leaderboard =====`.
* Program asks for top X players and accepts `5`.
* Report includes `Top X: 5`.
* Report includes sections for win rate, level, match count, and custom score.
* Report includes the custom score formula and tie handling note.
* Program exits with `Goodbye.` after option `0`.

Actual Output: [The system displayed the top 5 player leaderboard sections and sorted player information correctly.]

Result: [Pass]

Bug Found: [None]

## TC-013

Test ID: TC-013

Function Tested: Recommendation feature - equipment for hero

Input:

```text
8
1
h001
0
```

Expected Output:

* Program asks for recommendation type.
* Choosing `1` searches by hero.
* Report displays `===== Equipment Recommendation For Hero =====`.
* Report includes `Hero: Luban No7`.
* Report includes recommended equipment rows and the recommendation formula.
* Program exits with `Goodbye.` after option `0`.

Actual Output: [The system displayed recommended equipment for the selected hero with recommendation scores and reasons. The program returned to the menu normally.]

Result: [Pass]

Bug Found: [None]

## TC-014

Test ID: TC-014

Function Tested: Recommendation feature - equipment for player

Input:

```text
8
2
p001
0
```

Expected Output:

* Program asks for recommendation type.
* Choosing `2` searches by player.
* Report displays `===== Equipment Recommendation For Player =====`.
* Report includes `Player: Fly`.
* Report includes owned heroes, recommended equipment rows, and the recommendation formula.
* Program exits with `Goodbye.` after option `0`.

Actual Output: [The system displayed recommended equipment for the selected player based on the player's owned heroes. The output included recommendation-related information and returned to the menu normally.]

Result: [Pass]

Bug Found: [None]

## TC-015

Test ID: TC-015

Function Tested: Admin add player

Input:

```text
1
admin
admin123
9
1
1
p900
Temp Add Player
p900
temp123
10
t001
h001|h002|h003
0
0
4
0
0
0
```

Expected Output:

* Program logs in as admin successfully.
* Program opens Admin Data Management and Manage Players.
* Add operation displays `Player added successfully.`
* List operation includes `p900` and `Temp Add Player`.
* Program returns to the main menu and exits with `Goodbye.` after option `0`.

Actual Output: [After logging in as admin, the system allowed adding a new player and showed a success message.]

Result: [Pass]

Bug Found: [None]

## TC-016

Test ID: TC-016

Function Tested: Admin edit player

Input:

```text
1
admin
admin123
9
1
1
p901
Temp Edit Player
p901
temp123
10
t001
h001|h002|h003
1
0
2
p901
Temp Edited Player
p901
temp456
11
t001
h001|h002|h003
2
1
4
0
0
0
```

Expected Output:

* Program logs in as admin successfully.
* Add operation displays `Player added successfully.`
* Edit operation displays `Player updated successfully.`
* List operation includes `p901` and `Temp Edited Player`.
* Program returns to the main menu and exits with `Goodbye.` after option `0`.

Actual Output: [After logging in as admin, the system allowed editing player information and showed the updated information correctly.]

Result: [Pass]

Bug Found: [None]

## TC-017

Test ID: TC-017

Function Tested: Admin delete player

Input:

```text
1
admin
admin123
9
1
1
p902
Temp Delete Player
p902
temp123
10
t001
h001|h002|h003
0
0
3
p902
4
0
0
0
```

Expected Output:

* Program logs in as admin successfully.
* Add operation displays `Player added successfully.`
* Delete operation displays `Player deleted. Warning: related team or match references are not fully cleaned automatically.`
* List operation no longer includes `p902`.
* Program returns to the main menu and exits with `Goodbye.` after option `0`.

Actual Output: [After logging in as admin, the system allowed deleting the selected player and the deleted player could no longer be found.]

Result: [Pass]

Bug Found: [None]

## TC-018

Test ID: TC-018

Function Tested: Save data

Input:

```text
1
admin
admin123
10
0
```

Expected Output:

* Program logs in as admin successfully.
* Program saves data to the `data` folder.
* Program displays `Data saved successfully to data`.
* CSV files for admins, equipment, heroes, matches, players, and teams are created or updated.
* Program exits with `Goodbye.` after option `0`.

Actual Output: [After admin login, the system displayed a save success message and data files were saved in the data folder.]

Result: [Pass]

Bug Found: [None]

## TC-019

Test ID: TC-019

Function Tested: Load data

Input:

```text
1
admin
admin123
11
0
```

Expected Output:

* Program logs in as admin successfully.
* Program attempts to load data from the `data` folder.
* If CSV files are present, output includes loaded messages for players, admins, heroes, equipment, teams, and matches.
* Program displays `Current user logged out after loading data.`
* Program exits with `Goodbye.` after option `0`.

Actual Output: [After admin login, the system loaded data successfully, logged out the current user after loading, and the main functions still worked after loading.]

Result: [Pass]

Bug Found: [None]

## TC-020

Test ID: TC-020

Function Tested: Invalid menu input handling

Input:

```text
abc
13
0
```

Expected Output:

* Program displays `Invalid input. Please enter a whole number.` for `abc`.
* Program displays `Please enter a number from 0 to 12.` for `13`.
* Program continues running after invalid input.
* Program exits with `Goodbye.` after valid option `0`.

Actual Output: [The system handled invalid menu input and returned to the menu without crashing.]

Result: [Pass]

Bug Found: [None]

## TC-021

Test ID: TC-021

Function Tested: Exit

Input:

```text
0
```

Expected Output:

* Program accepts option `0`.
* Program exits the main loop.
* Program displays `Goodbye.`

Actual Output: [The system exited normally and returned to the PowerShell terminal.]

Result: [Pass]

Bug Found: [None]

## TC-022

Test ID: TC-022

Function Tested: Player edits own name

Input:

```text
1
p001
player123
12
Fly Updated

0
```

Expected Output:

* Program logs in as player `p001`.
* Choosing option `12` opens `===== Edit My Profile =====`.
* The system accepts a new name and leaves the password unchanged.
* Program displays `Profile updated successfully. Changed fields: name.`
* The current user summary uses the updated player name.

Actual Output: [The system logged in as player p001, opened Edit My Profile, accepted the new name, left the password unchanged, displayed `Profile updated successfully. Changed fields: name.`, and the next menu showed `Current User: Fly Updated (Player)`.]

Result: [Pass]

Bug Found: [None]

## TC-023

Test ID: TC-023

Function Tested: Player edits own password

Input:

```text
1
p001
player123
12

newpass123
1
y
1
p001
newpass123
0
```

Expected Output:

* Program logs in as player `p001`.
* Choosing option `12` opens `===== Edit My Profile =====`.
* The system accepts a new password and leaves the name unchanged.
* Program displays `Profile updated successfully. Changed fields: password.`
* After logout, the player can log in with the new password during the same program session.

Actual Output: [After logging in as player p001, the system accepted a new password while leaving the name unchanged, displayed `Profile updated successfully. Changed fields: password.`, logged out successfully, and allowed the player to log in again with the new password during the same program session.]

Result: [Pass]

Bug Found: [None]

## TC-024

Test ID: TC-024

Function Tested: Admin cannot use player self-edit

Input:

```text
1
admin
admin123
12
0
```

Expected Output:

* Program logs in as admin.
* Choosing option `12` does not open the player edit form.
* Program displays `Edit My Profile is only for player users.`

Actual Output: [After logging in as admin, the system did not open the player edit form and displayed `Edit My Profile is only for player users.`]

Result: [Pass]

Bug Found: [None]

## TC-025

Test ID: TC-025

Function Tested: Unlogged user cannot use player self-edit

Input:

```text
12
0
```

Expected Output:

* Program does not open the player edit form.
* Program displays `Please login as a player to edit your profile.`
* Program returns to the main menu without crashing.

Actual Output: [Without logging in, the system did not open the player edit form and displayed `Please login as a player to edit your profile.`]

Result: [Pass]

Bug Found: [None]

## TC-026

Test ID: TC-026

Function Tested: Match history last N works

Input:

```text
6
1
2
p001
0
```

Expected Output:

* Program asks for match history type.
* Program asks for last N matches.
* Entering `2` displays only the two most recent available matches for player `p001`'s team.
* Report includes `Requested Last N: 2` and `Displayed Matches: 2`.

Actual Output: [The system asked for the number of recent matches and displayed the most recent available matches according to the requested N value.]

Result: [Pass]

Bug Found: [None]

## TC-027

Test ID: TC-027

Function Tested: Match history invalid N is handled

Input:

```text
6
1
0
2
p001
0
```

Expected Output:

* Program rejects `0` for last N.
* Program displays `Please enter a number from 1 to 1000.`
* Program accepts the next valid value `2`.
* Program continues to display match history instead of crashing.

Actual Output: [The system handled the invalid N input gracefully and did not crash.]

Result: [Pass]

Bug Found: [None]

## TC-028

Test ID: TC-028

Function Tested: Match history hero pick rate is displayed

Input:

```text
6
2
3
t001
0
```

Expected Output:

* Program searches match history by team.
* Program displays the three most recent available matches for team `t001`.
* Report includes `Hero Pick Rate Summary`.
* Report includes the formula `heroAppearancesInDisplayedMatches / displayedMatchCount * 100%`.

Actual Output: [The match history output included a hero pick rate summary for the displayed matches.]

Result: [Pass]

Bug Found: [None]
