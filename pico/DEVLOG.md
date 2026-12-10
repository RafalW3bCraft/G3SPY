# G3 Family Plan | Making 30 minutes add up

December 10, 2026 · Android track development update

When a family agrees on 30 minutes of screen time, there’s still a decision to make together. How much goes to learning, playing, or making something? G3 Family Plan gives that conversation two views. One board lets you allocate time in five-minute steps. A second window is designed to keep the agreement in sight while you edit it.

The planner is a standalone Kotlin app in the G3SPY repository, built with PICO Spatial SDK 6.3.4. You enter the numbers yourself. It works with a local budget model and has no account setup or connection to the repository’s other apps. Both views read from the same plan, so there is only one set of totals to keep consistent.

One design decision came up immediately. What should happen if a family has already allocated 35 minutes and chooses a 30-minute budget? Silently cutting five minutes would make a decision for the family. The board disables that choice, and the model independently rejects it. You can return time from any activity and then choose the smaller total.

I used Codex to check the budget logic. The four existing unit tests passed on a fresh JVM run of the compiled test classes. A second check enumerated all 1,869 valid plans across the three budgets and exercised 16,821 edits and budget selections. In every case, the activity totals and remaining time matched the expected values. The v0.1 debug APK also passed its archive and Android signature checks.

The next test needs the official PICO OS 6 emulator. With ten minutes in each activity, open **Review our plan**, keep the summary visible, and move five minutes from Play to Create. The expected result is Learn 10, Play 5, Create 15, with zero minutes left. I’m looking for feedback on whether the summary stays readable and updates while the board is being edited. That interaction is still awaiting runtime verification.

[Source, build instructions and test scenario](https://github.com/RafalW3bCraft/G3SPY/tree/a042dfe78508fc2b04e322f4bdd663c9875d7b87/pico)
