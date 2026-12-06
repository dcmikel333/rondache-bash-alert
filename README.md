# Rondache Bash Alert — v0.3.0 development candidate

Not approved by RuneLite. Do not deploy on a live account before review.

## Changes
- 10–19 charges: original gold pulse and gold text. 20 charges: red pulse, red orb background and red text. The label remains Shield Bash Ready. Both states honor the pulse and inactive-display settings.
- Reads the public RuneLite VarbitID.RONDACHE_CHARGES (16438), found in the API dump from the successful v0.1 build.
- Uses reported minimum of 10 charges and cap of 20. The numeric value semantics and threshold must still be verified in game. Ready means sufficient charge only, not a valid target or guaranteed attack.
- No mouse or keyboard hooks, simulated input, game-state writes, network calls or predictive combat logic.
- Keeps previous overlay and appearance, with a simulated charge spinner in the standalone demo.

## Offline test (Windows)
Extract to a new folder. Run offline-preview.bat with Java 11 or later. It compiles the shared logic and renderer, runs 36 assertions and opens a preview. Test 9, 10, 19, 20, 19 and 0 charges, unequip, and missing charge data. No game or client installation required.

## Build (Windows)
Open Command Prompt in this project folder. With the existing Gradle 8.14.7 on PATH, run `gradle clean build --stacktrace`. Dependency is pinned to RuneLite 1.13.9 as in v0.1. Do not run the developer launcher on a live account.

## Remaining verification
Confirm the item ID and varbit values in-game, including charge consumption, decay, equipment changes, world transitions, and native UI readiness. Confirm positioning in fixed and resizable modes. The plugin is enabled by default when installed and requires Plugin Hub review. No guarantee of account safety before approval.

Sources: user-supplied RuneLite VarbitID dump line 10935; https://oldschoolrunescape.org/items/rondache/ (reported 10-charge minimum, 20-charge cap); https://github.com/runelite/runelite/wiki/Plugin-Hub-Review ; https://oldschool.runescape.wiki/w/Rondache
