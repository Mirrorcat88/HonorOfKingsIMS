# AI Reflection

This file follows the 10 required reflection questions from requirement.pdf section 6.4.

Important: replace every `[TO BE WRITTEN BY HUMAN]` placeholder with your own honest reflection before submission.

## 1. Which AI tools or models did you use?

In this project, I mainly used Codex and ChatGPT. Codex was used as the main coding assistant inside the project folder. It helped me create the Java files, organize the project structure, implement service classes, update documentation, maintain prompts.md and agent-log.md, and make Git commits during the development process.

I also used ChatGPT as a planning and review assistant. Before asking Codex to implement the project, I used ChatGPT to help me understand the coursework requirements, design a step-by-step workflow, decide how to use Git properly, and create a safer semi-automated development plan. Later, I also used ChatGPT to review checkpoints, understand terminal errors, decide whether the Git history was strong enough, and check whether the project really matched the requirement document.

I did not use AI as a single “finish everything” button. The project was developed in stages. Codex helped with many technical tasks, but I still had to review the plan, test the program, check Git history, fill in manual test outputs, and make final decisions before continuing to the next stage.

## 2. Which prompt was the most useful? Why?

The most useful prompt was the long semi-automated project execution prompt. Instead of simply telling Codex to “make a Java project,” the prompt gave Codex a clear workflow: create the project stage by stage, update ai/prompts.md and ai/agent-log.md, make meaningful Git commits, run compilation checks, and stop at checkpoints for human review.

This prompt was useful because it made Codex behave more like a project assistant rather than just a code generator. It forced the work to be separated into planning, architecture, implementation, review, testing, documentation, and final audit stages. That helped me avoid the common problem where AI generates a large amount of code at once and I cannot understand what changed.

The checkpoint rule was also very important. For example, Codex stopped after the plan, after the design documents, after the core functions, after the test case templates, and before GitHub push. These stops gave me time to open the files, test the program, and decide whether the project should continue. Without this prompt, the project would probably have been less organized and the AI evidence would have been much weaker.

## 3. Which AI-generated suggestion was wrong, incomplete, or misleading?

One incomplete part was related to testing. Codex could create test case templates, but it could not honestly provide the real actual outputs. At first, it was easy to think that AI could fill everything in, but actual output must come from running the program manually. Because of that, I had to run the console system myself, test the menu options, and fill in the real results in docs/test-cases.md.

Another incomplete part was Git evidence. At one point, the project had many good commits, but I noticed that the Architect Agent commits were not clearly enough marked. Codex’s audit was a little too generous because it counted some human planning commits as architect-linked. I realized that if the teacher only checks commit prefixes strictly, that might be risky. So I asked Codex to add clearer architecture evidence commits with [AI-Architect] prefixes and matching entries in agent-log.md.

There was also a command-line issue. The compile command using @sources.txt did not work correctly in PowerShell because PowerShell treats @ specially. This was not really a Java bug, but it showed that AI-generated or AI-suggested commands still need to be tested in the real environment. Later, I used a more robust PowerShell command that stores source files in an array before calling javac.

## 4. How did you check whether AI-generated code was correct?

I checked the AI-generated code in several ways. First, I compiled the whole project using javac. If the code did not compile, then the implementation was not acceptable no matter how good it looked. I also learned that the compile command itself had to be suitable for PowerShell, especially when dealing with @sources.txt.

Second, I ran the program from hok.Main and manually tested the console menu. I tested login/logout, player lookup, team overview, hero details, equipment statistics, match history, leaderboard, recommendation, admin data management, save data, load data, invalid input, exit, and later the new player self-edit and improved match history features.

Third, I checked whether the code matched the design documents. I paid attention to whether Main.java was only controlling the menu flow and whether the real business logic was placed in service classes such as SearchService, RankingService, AuthenticationService, RecommendationService, PlayerProfileService, and FileStorageService.

Fourth, I checked the evidence files and Git history. I looked at prompts.md, agent-log.md, reflection.md, test-cases.md, and git-history.txt to make sure the project process was visible and not just one final commit. This helped me confirm that the project was AI-assisted in a documented way.

## 5. What bugs did you fix yourself instead of asking AI to fix?

One issue I handled myself was the PowerShell compile command problem. When I tried to run javac -encoding UTF-8 -d out @sources.txt, PowerShell reported an error because it treated @sources.txt as a special syntax. I learned that the problem was not the Java code but the terminal command. I then used a safer command style, such as passing source files as a PowerShell array or using cmd /c for the @sources.txt version.

I also manually checked several checkpoints instead of blindly trusting Codex. For example, I reviewed plan.md, docs/design.md, and docs/uml.md and looked for weak wording or missing architecture details. I also noticed that the Git history might not fully satisfy the strict Architect Agent requirement if only commit prefixes were counted, so I asked for clearer architecture evidence instead of assuming it was fine.

Another important part I did myself was manual testing. Codex could prepare test case templates, but I tested the actual menu functions by running the console program. After that, I filled in the actual outputs myself. This was important because if AI invented the test results, the testing evidence would not be trustworthy.

## 6. What Java concept did you understand better after using AI?

I understood polymorphism better through this project. Before this coursework, I knew the basic definition of polymorphism, but it still felt abstract. In this project, Person is an abstract superclass, and Player and Admin extend it. The system can use a Person reference to represent the current logged-in user, while the actual object may be either a player or an admin. That made polymorphism feel more practical.

I also understood service-layer design better. At first, it felt easier to put many functions directly inside Main.java, but that would make the program messy. In this project, the menu is mainly controlled by Main.java, while the actual work is handled by service classes. For example, authentication is handled by AuthenticationService, searching by SearchService, ranking and match history by RankingService, file saving/loading by FileStorageService, and player profile editing by PlayerProfileService.

File I/O also became clearer. The project saves and loads CSV files, so I had to think about how data is stored outside the program and loaded again later. I also understood why using IDs to connect players, teams, heroes, equipment, and match records is simpler than saving full object text everywhere.

## 7. What Java concept are you still unsure about?

I am still not fully confident about designing larger systems with many related objects. This project uses players, teams, heroes, equipment, and match records, and they are connected through IDs. I understand the basic idea, but I still need more practice keeping all relationships consistent when data changes.

For example, if an admin deletes a player, some teams or match records may still refer to that player. If a hero is deleted, some player records may still include that hero ID. I understand why this is a problem, but designing a clean and safe cleanup system is still difficult for me.

I also want to get better at choosing data structures. In this project, ArrayList is useful for storing ordered collections, and HashMap can make lookup faster. But in a larger project, I still need more experience deciding exactly when to use each one and how to keep different collections synchronized.

Exception handling is another area I still need to practice. I can understand simple input validation and file error handling, but writing robust exception handling for all possible user mistakes and file problems is still not easy for me.

## 8. Did AI make the project easier, harder, or both? Explain.

AI made the project much easier in terms of speed and organization. Codex helped generate many Java classes and service methods, and it also helped maintain documents and Git commits. Without AI, building the full system, writing all documentation, and maintaining evidence files would have taken much longer.

However, AI also made the project harder in another way because I had to check whether its output was correct. Sometimes AI could produce something that looked reasonable but was incomplete. For example, test cases could look complete even when actual outputs were only placeholders. Git evidence could look strong even when the Architect Agent commits were not clearly enough marked. Commands could look correct but fail in PowerShell.

So AI made the project easier for implementation, but it did not remove my responsibility. I still had to understand the requirements, run the program, test the features, check the documents, and decide whether the output was safe to submit. I think this project helped me understand that AI is useful, but it still needs human control.

## 9. Which parts of the final project were mainly written by you?

The overall workflow decisions were mainly reviewed by me. I decided to use a semi-automated approach instead of letting Codex finish everything without checking. I reviewed the plan, the design documents, the UML document, and the Git history at different checkpoints.

The manual testing was also mainly done by me. I ran the console program and tested the main menu functions, including login/logout, player lookup, team overview, hero details, equipment statistics, match history, leaderboard, recommendation, admin data management, save/load, player self-edit, invalid input handling, and exit. After testing, I filled in the actual outputs in the test cases based on what I really saw.

The final reflection was also reviewed and edited by me. AI helped with structure and wording, but the reflection needed to match my real experience. I also made final decisions about not adding GUI because the console version was already stable and matched the core requirements better.

## 10. Which parts were mainly generated or heavily assisted by AI?

The Java implementation was heavily assisted by Codex. This includes the model classes, enums, interface, service classes, menu structure, search functions, ranking functions, recommendation feature, CSV persistence, player self-edit feature, and match history improvements. Codex also helped update supporting documents such as README.md, docs/design.md, docs/uml.md, docs/test-cases.md, ai/prompts.md, and ai/agent-log.md.

The architecture evidence documents and Git compliance documents were also heavily AI-assisted. Codex helped create documents that mapped requirements to the project structure, reviewed architecture risks, and checked service separation. This made the final submission evidence more complete.

However, I did not treat these AI-generated parts as automatically correct. I compiled the code, ran the program, checked the menu functions, reviewed documents, and tested the features manually. The final project was therefore AI-assisted, but the final checking and acceptance were still done by me.
