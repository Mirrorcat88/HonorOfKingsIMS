# AI Reflection Draft

This reflection is a draft for human review. Factual project evidence can be checked against Git history, `ai/prompts.md`, `ai/agent-log.md`, and `docs/test-cases.md`.

Personal experience sections are marked with `[TO BE EDITED BY HUMAN]` because the AI must not invent what the human student learned, felt, or personally decided.

## 1. Which AI tools or models were used?

Factual draft:

* The project evidence records AI-assisted work using Codex with GPT model entries recorded in `ai/prompts.md`.
* AI roles included Architect Agent, Implementation Agent, Testing/Reviewer Agent, Fix Agent, and Documentation Agent.

Human reflection:

In this coursework project, I used Codex as the main coding and project execution assistant. Codex helped me create the Java project structure, implement model classes, service classes, CSV persistence, recommendation logic, documentation files, and Git evidence. I also used ChatGPT as a planning and review assistant. ChatGPT helped me understand the coursework requirements, design the stage-by-stage development workflow, review checkpoints, and decide how to use AI without letting it completely replace human judgment.

I did not use AI as a one-click solution to finish the whole project at once. Instead, I used AI in a semi-automated workflow. Codex worked stage by stage, and I stopped at important checkpoints to manually review the design, run the program, test the menu functions, and fill in real test results. This helped me keep the project more controllable and made the development process easier to explain.

## 2. Which prompts were useful?

Factual draft:

* Stage prompts were written around small goals, such as planning, UML design, model classes, data initialization, menu skeleton, search, ranking, authentication, admin management, file storage, recommendation, review, fixes, manual test cases, README, and reflection.
* The staged prompts helped keep the project from becoming one large unreviewed code generation step.

Human reflection:

The most useful prompt was the semi-autonomous project execution prompt. This prompt was useful because it did not simply ask Codex to “finish the Java project.” Instead, it gave Codex a clear workflow, including project structure, required classes, Java concepts, service design, Git commit rules, AI evidence rules, and manual review checkpoints.

The prompt required Codex to update ai/prompts.md and ai/agent-log.md after each stage, make meaningful Git commits, run compilation commands, and stop at checkpoints before continuing. This was especially helpful because it turned Codex from a simple code generator into a more disciplined project assistant. It also reduced the risk of getting one huge piece of code that I could not understand or explain.

Another useful part of the prompt was the rule that Codex must not fabricate manual test results or personal reflection. This reminded me that some parts of the coursework must be completed by me, especially actual testing and final reflection.

## 3. Which AI suggestions were accepted, modified, or rejected?

Factual draft:

* Accepted suggestions included a console-first design, service classes, CSV persistence, role-based login, recommendation scoring, and manual testing evidence.
* Modified suggestions included using `0` for Exit, strengthening default data requirements, documenting relationship IDs, and keeping manual actual outputs human-filled.
* Rejected or avoided suggestions included GUI work, unnecessary redesign, fabricated testing results, and overly complex game simulation.

Human reflection:

One incomplete AI-generated part was related to testing. Codex could generate a good test-case structure, including test IDs, functions tested, inputs, and expected outputs, but it could not honestly provide the actual outputs because those had to come from real manual testing. For this reason, I kept the “Actual Output,” “Result,” and “Bug Found” fields as placeholders first, then manually tested the console program and filled them in myself.

Another possible risk was that AI sometimes tends to make a project more complex than necessary. For example, it could suggest extra features or more complicated class relationships. I chose to keep the project as a console-based information management system and avoided starting with GUI development. This was a better decision because the core coursework requirements focused on Java OOP concepts, data management, AI evidence, Git history, and testing.

I also noticed that AI-generated workflows can be fragile if the conversation history is lost. During the project, the Codex conversation was lost because of a network issue and computer restart. However, because the project had Git commits, ai/prompts.md, and ai/agent-log.md, the project state could still be recovered from the repository. This showed me that relying only on AI chat memory is risky, while keeping evidence in project files and Git history is much safer.

## 4. How was AI-generated code checked?

Factual draft:

* The project used staged Git commits so changes could be reviewed in small steps.
* Compile checks were run after implementation stages.
* Smoke tests were run for major console functions.
* Stage 12 performed a strict reviewer pass.
* Stage 14 created manual test cases, and the human tester later filled actual outputs, results, and bug findings.

Human reflection:

I checked the AI-generated code in several ways.

First, I compiled the whole project using javac. This helped verify that the Java files, package declarations, imports, class names, and method calls were consistent. If the project could not compile, then the AI-generated code was clearly not acceptable.

Second, I ran the console program from hok.Main and manually tested the menu functions. I tested login and logout, player lookup, team overview, hero details, equipment statistics, match history, leaderboard, recommendation, admin data management, saving data, loading data, invalid input handling, and exiting the program. These manual tests were important because code can compile but still fail during real user interaction.

Third, I checked the design documents and UML documents to see whether the code matched the planned architecture. I wanted to make sure that Main.java did not become a giant class and that business logic was separated into service classes such as SearchService, RankingService, AuthenticationService, RecommendationService, and GameDataManager.

Fourth, I used Git history to check whether development happened stage by stage. The meaningful commit history helped me verify that the project was not created in one final commit. It also made the AI-assisted development process more transparent.

## 5. What bugs were found and fixed?

Factual draft:

* Stage 12 found no must-fix functional bugs during the automated review pass.
* Stage 13 recorded a no-code fix stage because no blocking issues were identified.
* Known limitations were documented instead of hidden.
* Human-filled manual test results are recorded in `docs/test-cases.md`.

Human reflection:

One issue I handled during testing was not a Java code bug, but a command-line problem. In PowerShell, the command javac -encoding UTF-8 -d out @sources.txt caused an error because PowerShell treated @sources.txt as a special syntax. I solved this by using cmd /c "javac -encoding UTF-8 -d out @sources.txt" instead. This showed me that not every problem during development is caused by Java code; sometimes the issue comes from the terminal environment or command syntax.

I also manually reviewed the checkpoint documents, including plan.md, docs/design.md, and docs/uml.md. Some wording needed to be made stricter or clearer. For example, weak phrases such as “where possible” were not ideal for requirements like giving each player at least three heroes or each hero at least two compatible equipment items. These changes helped make the plan more precise and easier for Codex to follow later.

For the test cases, I filled in the actual outputs manually after running the program. I did not let AI invent those results. This was important because testing evidence should reflect what really happened when the program was executed.

## 6. Which Java concepts became clearer?

Factual draft:

The project demonstrates abstract classes, inheritance, interfaces, encapsulation, polymorphism, collections, enums, exception handling, and file I/O.

Human reflection:

I understood polymorphism better through this project. Before this project, I knew the basic definition of polymorphism, but it was still a little abstract. In this system, Person is an abstract superclass, while Player and Admin are subclasses. The current logged-in user can be stored as a Person, but the actual object can be either a Player or an Admin. This made polymorphism more concrete for me because I could see how one parent type can represent different child objects in a real program.

I also understood the purpose of service classes more clearly. At first, it might seem easier to put everything into Main.java, but that would make the program hard to read, test, and maintain. By separating logic into AuthenticationService, SearchService, RankingService, RecommendationService, and FileStorageService, the design became clearer. This helped me understand why larger Java programs should separate responsibilities instead of writing all code in one class.

File I/O also became clearer to me. The CSV persistence part helped me understand how program data can be saved outside memory and loaded again later. I also learned why using IDs to represent relationships between players, teams, heroes, and equipment is easier than trying to save full object text directly.

## 7. Which parts still need more human confidence?

Factual draft:

Possible areas to review again before submission include CSV loading behavior, admin delete limitations, relationship consistency after edits, and whether the final written explanation matches the student's own understanding.

Human reflection:

I still need more confidence in designing larger systems with many related objects. In this project, many records are connected by IDs, such as players, teams, heroes, equipment, and match records. I understand why using IDs makes CSV saving and loading easier, but I am still not fully confident about keeping all relationships consistent when a record is edited or deleted.

For example, if an admin deletes a player, some teams or match records may still contain that player's ID. If a hero is deleted, some players may still have that hero in their owned hero list. I can understand the basic problem, but I still need more practice designing clean update and cleanup logic for these situations.

I also need more practice with file loading and exception handling. The project uses CSV files, and this helped me understand file I/O better, but I still feel that loading complex data from files is more difficult than saving it. The program needs to rebuild relationships correctly after loading, and this requires careful design.

Another part I want to improve is choosing data structures. In this project, `ArrayList` is useful for storing ordered data, while `HashMap` can help with fast ID-based lookup. However, I still need more practice deciding when to use each structure and how to keep different collections synchronized.

Overall, this project made me more confident in Java OOP, service-layer design, and basic file I/O, but I still need more experience with data consistency, relationship management, and larger program design.


## 8. Which parts were mainly AI-assisted and which parts were mainly human-reviewed?

Factual draft:

* AI-assisted parts: staged planning drafts, design drafts, Java implementation, reviewer notes, test-case template creation, README draft, and this reflection draft.
* Human-reviewed or human-owned parts: design checkpoint edits, manual functional testing, filled manual test results, and final reflection wording.

Human reflection:

The project was heavily AI-assisted, but not fully AI-controlled. Codex mainly helped with implementation and documentation work. It created the project structure, implemented Java model classes, service classes, CSV persistence, recommendation logic, menu flow, and admin management functions. It also helped create or update documentation files such as `plan.md`, `docs/design.md`, `docs/uml.md`, `docs/test-cases.md`, `README.md`, `ai/prompts.md`, and `ai/agent-log.md`.

However, the human-reviewed parts were also important. I manually checked the project plan at the first checkpoint and reviewed the design and UML at the second checkpoint. I also manually tested the console program after the core functions were implemented. During this test, I ran the program and checked the menu functions from 0 to 11, including login/logout, player lookup, team overview, hero details, equipment statistics, match history, leaderboard, recommendation, admin data management, save data, load data, invalid input handling, and exit.

The manual testing results in `docs/test-cases.md` were also completed by me. Codex created the test-case structure, but I filled in the actual outputs, results, and bug findings based on real program execution. This was important because AI should not fabricate test results.

The final reflection is also a human-reviewed part. AI helped draft the structure, but I reviewed and edited the content to make sure it matched my real experience. Overall, Codex was very helpful for implementation and organization, while I was responsible for checkpoint review, manual testing, final judgment, and personal reflection.


## 9. Final Personal Reflection

This project helped me understand not only Java programming, but also how to manage an AI-assisted software project. I learned that using AI well requires structure, evidence, and checkpoints. A good prompt is not just a request for code; it should define requirements, roles, workflow, restrictions, testing rules, and documentation rules.

The most important lesson for me is that AI can help with implementation, but the developer still needs to control the project. Git commits, prompt records, agent logs, manual testing, and reflection are all important because they make the development process visible and verifiable. This made the project more reliable and also helped me understand my own work better.
