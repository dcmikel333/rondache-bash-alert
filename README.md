# Rondache Bash Alert

**Know when your Shield Bash is ready at a glance.**

Rondache Bash Alert adds a lightweight, customizable visual indicator to your RuneLite interface, allowing you to focus on combat without constantly checking your shield charges.

## Shield Bash Alert States

| Not Ready | Ready | Fully Charged |
| :---: | :---: | :---: |
| ![Not ready — dimmed shield indicator](https://raw.githubusercontent.com/dcmikel333/rondache-bash-alert/main/docs/images/rondache-hud-not-ready.png) | ![Ready — pulsing gold shield indicator](https://raw.githubusercontent.com/dcmikel333/rondache-bash-alert/main/docs/images/rondache-hud-gold-ready.gif) | ![Fully charged — pulsing red shield indicator](https://raw.githubusercontent.com/dcmikel333/rondache-bash-alert/main/docs/images/rondache-hud-red-full.gif) |
| **0–9 Charges** | **10–19 Charges** | **20 Charges** |
| Dimmed indicator | Pulsing gold alert | Pulsing red alert |

*Overlay previews demonstrating the three charge states and suggested placement beneath the minimap. The alert graphics are rendered offline; these are not live gameplay captures.*

## Features

- Automatically detects when the Rondache is equipped.
- Monitors your shield's current charges.
- Pulses gold when Shield Bash becomes available.
- Pulses red when maximum charges are reached.
- Automatically resets as charges are consumed after using Shield Bash.
- Customizable overlay positioning.
- Optional pulsing animation.
- Option to hide the inactive indicator.

The alert indicates sufficient charges, not whether a particular target can be attacked.

## Configuration

| Setting | Description |
| --- | --- |
| **Pulse when ready** | Enable or disable the pulsing animation. |
| **Show inactive indicator** | Display the dimmed shield indicator when Shield Bash is not ready. |

**Make it your own:** Hold **Alt** and drag the indicator to your preferred location using RuneLite's native overlay controls. Exact positioning may depend on your client layout.

## Installation

1. Open the RuneLite Plugin Hub.
2. Search for **Rondache Bash Alert**.
3. Click **Install**.
4. Equip your Rondache.

## About the Plugin

Rondache Bash Alert is a read-only quality-of-life plugin published through the [official RuneLite Plugin Hub](https://runelite.net/plugin-hub/show/rondache-bash-alert). It provides visual notifications without automating gameplay, simulating inputs, or activating special attacks.

The alert renderer and build have been tested offline; live in-game behavior and positioning have not yet been independently verified by the developer. Player feedback is welcome.

## Feedback & Support

Have a suggestion or encountered a bug? Feedback is always welcome!

[Report an issue or suggest a feature](https://github.com/dcmikel333/rondache-bash-alert/issues) · [View source code on GitHub](https://github.com/dcmikel333/rondache-bash-alert)

---

*Developed by Michael · BSD 2-Clause License*
