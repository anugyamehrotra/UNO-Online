<img width="2447" height="610" alt="uno_online_image_banner" src="https://github.com/user-attachments/assets/4b1b1227-f901-42be-baf4-074545eb9432" />

# UNO Online

[![Java](https://img.shields.io/badge/Java-%23ED8B00.svg?logo=openjdk&logoColor=white)](#) [![Figma](https://img.shields.io/badge/Figma-F24E1E?logo=figma&logoColor=white)](#)

## Overview

**UNO Online** is a Java-based implementation of the traditional card game, built to support both terminal-based Command Line Interface (CLI) play and an interactive Graphical User Interface (GUI) built with Java Swing.

The game supports 2 to 10 players in a local pass-and-play format. The core game logic models standard UNO rules, including card matching by color or number, handling special action cards (Skip, Reverse, Draw 2, Wild, Wild Draw 4), dynamic deck shuffling, and draw-pile recycling. 

In GUI mode, players interact with styled buttons and anti-aliased visual card layouts. In CLI mode, player hands and cards are rendered dynamically in ASCII art representations.


### Discover Here

<img width="700" height="480" alt="example_play_screen_variant_1" src="https://github.com/user-attachments/assets/356fdd5d-1541-47e2-81f4-9ece7a5f535c" />
<br><br>
<img width="700" height="480" alt="example_play_screen_variant_2" src="https://github.com/user-attachments/assets/41533399-e5dc-41dd-91cb-fb075e90fc23" />

---

## Features & Languages Used & External Dependencies

### Key Features
* **Dual Execution Modes**: The project offers a complete terminal-based console experience (`Main.java`) featuring multi-line ASCII card representations, alongside a fully interactive Java Swing graphical interface (`MainGUI.java`). Both modes include comprehensive input validation loops using regular expressions (`\d+`) to prevent crashes from non-numeric or out-of-range user inputs.
* **Complete Deck Engine & Dynamic Shuffling**: The system generates a mathematically accurate standard deck consisting of color number cards (one '0' and two '1-9' per color), action cards (two of each '+2', 'Skip', and 'Reverse' per color), and Wild cards (four standard, four '+4'). The deck utilizes a custom backward-iterating shuffle algorithm, dynamically swapping individual cards with random unshuffled selections to ensure absolute randomness.
* **Dynamic Card Interactions & State Management**: Playability is strictly enforced via a `canPlayOn()` boolean check that validates color matching, value matching, or Wild card status before allowing a move. The game dynamically increments or decrements the `currentPlayerIndex` based on an `isReversed` boolean state to seamlessly control forward and backward turn flows.
* **Action Card Handlers**:
  * **Reverse (`↺`)**: Reverses the internal play direction boolean; specifically includes an edge-case handler for two-player games to trigger an extra turn progression, preventing a player from unintentionally skipping their own turn.
  * **Skip (`Ø`)**: Immediately triggers the `nextTurn()` function without prompting the targeted player, forcing the next player in the sequence to forfeit their turn.
  * **Draw 2 (`+2`)**: Forces the next sequential player to draw two cards directly from the initialized draw pile via a loop and subsequently forfeits their turn.
  * **Wild Color Change (`⊚`)**: Allows the active player to select a new active color (Red, Blue, Green, Yellow), which dynamically overwrites the Wild card's internal color attribute via `setColor()` to validate subsequent plays.
  * **Wild Draw 4 (`+4`)**: Combines the color-change prompt mechanism with an immediate draw sequence that deals four cards to the subsequent player before skipping their turn.
* **Custom Graphical Interface**:
  * **Interactive Controls & Click Detection**: The GUI monitors device-click timestamps (`System.currentTimeMillis()`) to differentiate player actions. It uses a 300-millisecond threshold to distinguish between a single-click (which visually elevates a selected card by 20 pixels) and a double-click (which confirms the action to play the card or draw from the pile).
  * **Anti-Aliased Custom Rendering**: Uses `Graphics2D` with `RenderingHints.KEY_ANTIALIASING` applied in the overridden `paintComponent` method to ensure smooth visual components and rounded backgrounds.
  * **Dynamic Asset Path Mapping**: A custom image scaling helper (`getHighQualityIcon`) loads card graphics by automatically mapping `Card` objects to file paths. It dynamically constructs directory strings (e.g., matching a Red Skip to `assets/red_cards/Red_Skip.png`), automatically falling back to `.jpg` extensions if the standard `.png` is missing.
* **ASCII Hand Rendering**: For terminal gameplay, a player's hand is dynamically formatted into a detailed 2D string matrix. The engine isolates individual card strings into rows and columns to print 5-line vertical ASCII block grids side-by-side horizontally across the screen.
* **Deck Recycling**: The engine automatically detects empty draw piles by removing the top card from the discard stack, recycling all underlying discarded cards back into the draw pile, and reshuffling to keep the game continuous.
* **Win Validation**: Game loops actively validate win conditions after every valid turn, using the `hasWon()` method to check if the active player's array list size has reached exactly zero.

### Languages & Frameworks Used

* **Java**: The core programming language used to build the complete backend game logic, object models, terminal interface, and graphical UI.
* **Java Swing & AWT**: Utilized heavily for all graphical rendering and window management. The project specifically leverages UI components like `JFrame`, `JPanel`, and custom transparent `JButton` models, alongside `JOptionPane` for seamless turn-transition pop-ups and color selection dialogs.
* **Figma**: UI layout design and visual asset mockups.

### External Dependencies
* **Standard Java Development Kit (JDK)**: No third-party external libraries are required. The project relies entirely on built-in standard Java packages:
  * `java.util`: Relied upon heavily for dynamic array data structures (`ArrayList`) to hold dynamic decks and player hands, as well as for parsing terminal user input (`Scanner`).
  * `java.awt`: Used across graphical components for window styling, custom fonts, hex colors, cursor modifications (`Cursor.HAND_CURSOR`), mouse event tracking (`MouseListener`), and desktop URI web browsing.
  * `javax.swing`: Manages the application lifecycle (`SwingUtilities.invokeLater`), core visual frameworks, image icon generation (`ImageIcon`), and system dialog prompts without needing external UI toolkits.
---

## Project Structure

```bash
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


---


## Installation

Follow these steps to download, compile, and run the UNO project from GitHub on your local machine.

### Prerequisites
Before you begin, ensure you have the following installed on your system:
* **Java Development Kit (JDK):** Version 8 or higher is required to compile and execute the Java files. You can verify your current installation by running `java -version` and `javac -version` in your terminal.
* **Git:** Required to securely clone the repository to your desktop.

---

### Step 1: Clone the Repository
Open your terminal (Command Prompt, PowerShell, or macOS/Linux Terminal) and run the following command to clone the project:

```bash
git clone https://github.com/anugyamehrotra/UNO-Online.git
```

### Step 2: Navigate to the Project Directory
Once the cloning process is complete, change your active directory to the newly created project folder:

```bash
cd UNO-Online
```

### Step 3: Verify Assets (GUI Requirement)
Check your files to ensure that the `assets/` folder is present in the root directory of the project. The graphical version of the game relies heavily on this directory for rendering card images, background frames, and UI elements. 

### Step 4: Compile the Source Code
Compile all the Java source files in the directory to prepare the game for execution. Run the following command:

```bash
javac *.java
```
> **Note:** This command compiles all `.java` files in the directory (such as `Main.java`, `MainGUI.java`, `Card.java`, etc.) and generates the corresponding `.class` bytecode files required by the Java Virtual Machine.

### Step 5: Run the Game
This project features two distinct ways to play. Choose the command that corresponds to your preferred gameplay mode:

**Option A: Terminal Version**
To play the text-based console version with multi-line ASCII card graphics, run:
```bash
java Main
```

**Option B: GUI Version**
To play the visual version utilizing Java Swing, smooth graphic assets, and mouse interactions, run:
```bash
java MainGUI
```

---

## License

This project is open-source and available under the standard MIT License.

```bash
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


