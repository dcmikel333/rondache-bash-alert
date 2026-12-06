# Rondache Bash Alert

A lightweight RuneLite Plugin Hub plugin that makes it easier to see when your Rondache's Shield Bash is ready, without opening the Combat Styles tab.

## Features

| Shield charges | Alert |
| --- | --- |
| 0–9 | Dimmed shield indicator |
| 10–19 | Pulsing gold **Shield Bash Ready** indicator and text |
| 20 | Pulsing red **Shield Bash Ready** indicator and text |

The indicator appears while the Rondache is equipped, updates as charges change, and returns to its inactive state after Shield Bash consumes the charges. The alert indicates sufficient charges, not whether a particular target can be attacked.

## Installation

1. Open RuneLite and select the Plugin Hub in the configuration sidebar.
2. Search for **Rondache Bash Alert**.
3. Click **Install**.
4. Equip your Rondache.

## Settings

- **Pulse when ready:** Toggle the animated alert.
- **Show inactive indicator:** Show or hide the dimmed indicator when Shield Bash is not ready.
- Reposition the overlay using RuneLite's normal Alt-drag overlay controls.

## About

Published through the [RuneLite Plugin Hub](https://runelite.net/plugin-hub/show/rondache-bash-alert). This plugin is a read-only visual overlay: it does not activate Shield Bash, simulate clicks or keystrokes, modify game state, or send data to external services.

The initial release passed offline tests and the Plugin Hub build and review process. Live in-game behavior has not yet been independently validated by the developer. If you encounter an issue with charge detection or positioning, please [report it on GitHub](https://github.com/dcmikel333/rondache-bash-alert/issues).

Licensed under the BSD 2-Clause License.
