<img width="2447" height="610" alt="Group 70 (1)" src="https://github.com/user-attachments/assets/4b1b1227-f901-42be-baf4-074545eb9432" />

# UNO Online

[![Java](https://img.shields.io/badge/Java-%23ED8B00.svg?logo=openjdk&logoColor=white)](#) [![Figma](https://img.shields.io/badge/Figma-F24E1E?logo=figma&logoColor=white)](#)

## Overview

**UNO Online** is a Java-based implementation of the traditional card game, built to support both terminal-based Command Line Interface (CLI) play and an interactive Graphical User Interface (GUI) built with Java Swing.

The game supports 2 to 10 players in a local pass-and-play format. The core game logic models standard UNO rules, including card matching by color or number, handling special action cards (Skip, Reverse, Draw 2, Wild, Wild Draw 4), dynamic deck shuffling, and draw-pile recycling. 

In GUI mode, players interact with styled buttons and anti-aliased visual card layouts. In CLI mode, player hands and cards are rendered dynamically in ASCII art representations.

---

## Features & Languages Used & External Dependencies

### Key Features
* **Dual Execution Modes**: Play via terminal text prompts with multi-line ASCII card representations (`Main.java`) or via a Java Swing interface (`MainGUI.java`)
* **Complete Deck Engine**: Generates a standard deck including color number cards (0–9), action cards (+2, Skip, Reverse), and Wild cards (+4, Change Color).
* **Dynamic Card Interactions**: Card playability is checked using `canPlayOn()` rules matching card color, card value, or Wild card status.
* **Action Card Handlers**:
  * **Reverse (`↺`)**: Reverses play direction; handles two-player turn-skipping logic.
  * **Skip (`Ø`)**: Forces the next player in sequence to forfeit their turn.
  * **Draw 2 (`+2`)**: Forces the next player to draw two cards and forfeit their turn.
  * **Wild Color Change (`⊚`)**: Allows the player to select a new active color (Red, Blue, Green, Yellow).
  * **Wild Draw 4 (`+4`)**: Prompts for a new active color and forces the next player to draw four cards.
* **Custom Graphical Interface**:
  * **Anti-Aliased Custom Rendering**: Uses `Graphics2D` rendering hints for smooth visual components and card assets.
  * **Interactive Controls**: Single-click to select and elevate cards (20px vertical offset float effect); double-click to play.
  * **Smooth Asset Scaling**: Custom image scaling helper (`getHighQualityIcon`) loads smooth card graphics from the assets folder.
  * **Dynamic Path Mapping**: Automatically maps `Card` objects to matching file paths (e.g., `assets/red_cards/Red_Skip.png` or `assets/wild-spec_cards/Wild_Draw_4.png`).
* **ASCII Hand Rendering**: Formats player hands horizontally into 5-line vertical ASCII block grids during terminal gameplay.
* **Deck Recycling**: Automatically recycles discarded cards back into the draw pile when empty, retaining only the top card on the discard stack.

### Languages & Frameworks Used
* **Java**: Core programming language.
* **Java Swing & AWT**: Used for UI components (`JFrame`, `JPanel`, `JButton`, `Graphics2D`, `Image`, `JOptionPane`).
* **Figma**: UI layout design and visual asset mockups.

### External Dependencies
* **Standard Java Development Kit (JDK 8 or higher)**: No third-party external libraries are required. The project relies entirely on built-in standard Java packages:
  * `java.util.*` (ArrayList, Scanner)
  * `java.awt.*` (Color, Font, Graphics, Graphics2D, RenderingHints, Image, Desktop, Cursor, MouseEvent)
  * `javax.swing.*` (JFrame, JPanel, JButton, ImageIcon, JOptionPane, SwingUtilities)

---

## Project Structure

```text
UNO-Online/
│
├── assets/                          # GUI Graphical Assets
│   ├── main_menu_screen.png         # Main menu background asset
│   ├── game_base_frame.png          # Main gameboard background asset
│   ├── red_cards/                   # Red color card assets (Red_0 to Red_9, Draw_2, Skip, Reverse)
│   ├── blue_cards/                  # Blue color card assets
│   ├── green_cards/                 # Green color card assets
│   ├── yellow_cards/                # Yellow color card assets
│   └── wild-spec_cards/             # Wild cards (Wild.png, Wild_Draw_4.png)
│
└── src/                             # Java Source Code
    ├── Card.java                    # Card model; attributes, playability rules, and ASCII rendering
    ├── Deck.java                    # Deck initialization, card storage, Fisher-Yates shuffling, draw logic
    ├── Game.java                    # Terminal gameplay loop, action handling, turn sequencing, win detection
    ├── GameButtonGUI.java           # Custom Swing JButton component with anti-aliasing and hover effects
    ├── GamePanelGUI.java            # Main GUI JPanel canvas managing render loops, event handlers, and game states
    ├── Main.java                    # Terminal CLI application main entry point
    ├── MainGUI.java                 # Graphical Swing application main entry point (1107x708 fixed window)
    └── Player.java                  # Player model managing player names, hands, and ASCII hand layout display

```

## License

This project is open-source and available under the standard MIT License.

```text
MIT License

Copyright (c) 2026 Anugya Mehrotra

Permission is hereby granted, free of charge, to any person obtaining a copy
of this software and associated documentation files (the "Software"), to deal
in the Software without restriction, including without limitation the rights
to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
copies of the Software, and to permit persons to whom the Software is
furnished to do so, subject to the following conditions:

The above copyright notice and this permission notice shall be included in all
copies or substantial portions of the Software.

THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
SOFTWARE.

```

## Acknowledgements

Built by [Anugya Mehrotra](https://github.com/anugyamehrotra) & [CreativeLapse](https://github.com/CreativeLapse)

* **UNO Game Rules**: Mechanics and rule logic are modeled after official UNO game standards (refer to [UNO Rules](https://www.unorules.com/)).
* **UI/UX Design**: Interface mockups and visual asset layout constructed using Figma.
* **Java Swing**: Developed using standard Java AWT and Swing GUI utility toolkits.


