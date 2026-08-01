import java.awt.Color;
import java.awt.Desktop;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.io.File;
import java.net.URI;
import java.util.ArrayList;

import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

public class GamePanelGUI extends JPanel {

    // GamePanel Attributes

    // instance dimensions
    public static int player_deck_x_dist = 200;
    public static int player_deck_y_dist = 465;
    public static int discard_pile_x_dist = 485;
    public static int discard_pile_y_distance = 187;
    public static int draw_pile_x_dist = 80;
    public static int draw_pile_y_dist = 468;

    public static int discard_pile_x_length = 120;
    public static int discard_pile_y_img_height = 190; 
    
    public static int card_img_width = 100;
    public static int card_img_height = 150;

    // game state
    private enum GameState { MENU, PLAYING }
    private GameState currentState = GameState.MENU;

    // game frames
    private Image mainMenuBackground;
    private Image gameBoardBackground;

    // main menu buttons
    private GameButtonGUI menuPlayButton;
    private GameButtonGUI menuRulesButton;
    private GameButtonGUI menuQuitButton;

    // back-end game attributes
    private Deck drawPile;
    private ArrayList<Player> players;
    private ArrayList<Card> discardPile;
    private int currentPlayerIndex = 0;
    private boolean isReversed = false;

    private int selectedCardIndex = -1;
    private long lastActivatedPlayerClick = 0;

    /**
     * Method to generate a high-quality, 'smoothened' image icon of UNO Online Assets
     * Smoothens assets of main menu, game-board, Uno cards, etc.
     * @param imgFilePath The relative file path to image assets in UNO Online
     * @param img_width 'smoothened' width of the image icon
     * @param img_height 'smoothened' height of the image icon
     * @return scaled, high-quality image icon of Uno Assets 
     */
    public static ImageIcon getHighQualityIcon(String imgFilePath, int img_width, int img_height) {
        ImageIcon icon = new ImageIcon(imgFilePath); // instance of new image
        Image scaledImage = icon.getImage().getScaledInstance(img_width, img_height, Image.SCALE_SMOOTH); // scaled-smooth instance of new image icon
        return new ImageIcon(scaledImage);
    }

    /** 
     * Constructor for GamePanel GUI in UNO Online 
     * Initializes the main panel layout, loads assets, and sets up dyanamic player-interaction connections
     */
    public GamePanelGUI() {
        setLayout(null);
        
        // main backgrounds of game
        mainMenuBackground = getHighQualityIcon("assets/main_menu_screen.png", 1107, 708).getImage();
        gameBoardBackground = getHighQualityIcon("assets/game_base_frame.png", 1107, 708).getImage();

        setupMenuButtons(); // declare & display all menu buttons (of type: play, rules, & quit)

        // declare functions to handle player actions & events
        addMouseListener(new MouseListener() {
            @Override
            public void mouseClicked(MouseEvent cardClickAction) {
                if (currentState == GameState.PLAYING) {
                    handlePlayerAction(cardClickAction); // respective handle action player (for cards & inner-game functions)
                }
            }

            @Override
            // handle mouse pressed event
            public void mousePressed(MouseEvent cardPressAction) {
            }

            @Override
            // handle mouse released event
            public void mouseReleased(MouseEvent cardReleaseAction) {
            }

            @Override
            // handle mouse entered (twice) event --> triggers card release from deck
            public void mouseEntered(MouseEvent cardSelectionAction) {
            }

            @Override
            // handle mouse exited event (click once upon single-press to deactivate current card selection)
            public void mouseExited(MouseEvent cardDeselectAction) {
            }
        });
    }

    /**
     * Method to initialize & display menu buttons on Main Menu Screen for UNO Online 
     * Initializes buttons & respective positons of 'Play', 'Rules', & 'Quit' for the Main Menu
     */
    private void setupMenuButtons() {


        // button types
        menuPlayButton = new GameButtonGUI("Play");
        menuRulesButton = new GameButtonGUI("Rules");
        menuQuitButton = new GameButtonGUI("Quit");

        // button qualities & sizing

        menuPlayButton.setOpaque(false);
        menuPlayButton.setContentAreaFilled(false);
        menuPlayButton.setBorderPainted(false);
        menuPlayButton.setForeground(Color.WHITE);

        menuRulesButton.setOpaque(false);
        menuRulesButton.setContentAreaFilled(false);
        menuRulesButton.setBorderPainted(false);
        menuRulesButton.setForeground(Color.WHITE);

        menuQuitButton.setOpaque(false);
        menuQuitButton.setContentAreaFilled(false);
        menuQuitButton.setBorderPainted(false);
        menuQuitButton.setForeground(Color.WHITE);


        int buttonImageWidth = 200;
        int buttonImageHeight = 60;
        int imageOriginalWidth = (1107 - buttonImageWidth) / 2; 
        int imageOriginalHeight = 380;

        // button on-screen positions
        menuPlayButton.setBounds(imageOriginalWidth, imageOriginalHeight - 11, buttonImageWidth, buttonImageHeight);
        menuRulesButton.setBounds(imageOriginalWidth, imageOriginalHeight + 82, buttonImageWidth, buttonImageHeight);
        menuQuitButton.setBounds(imageOriginalWidth, imageOriginalHeight + 174, buttonImageWidth, buttonImageHeight);
        

        // action listener to enter game
        menuPlayButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent activateGameAction) {
                startGamePrompt();
            }
        });
        
        // action listener to open official uno rules
        menuRulesButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent activeRulesAction) {
                openRules();
            }
        });
        
        // action listner to exit game
        menuQuitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent activateQuitAction) {
                System.exit(0);
            }
        });

        add(menuPlayButton);
        add(menuRulesButton);
        add(menuQuitButton);
    }

    /**
     * Method to open official UNO Rules in the Player's default desktop web browser.
     */
    private void openRules() {
        try {
            Desktop.getDesktop().browse(new URI("https://www.unorules.com/"));
        } catch (Exception openLinkException) {
            openLinkException.printStackTrace(); // handle error with respective default web browser or other fail
        }
    }

    /**
     * Method to set-up UNO Online Game through user prompting
     * Validates user-input of two (2) or ten (10) players & checks if game is valid
     */
    private void startGamePrompt() {
        String userMenuInput = JOptionPane.showInputDialog(this, "Enter number of players (2-10):", "Game Setup", JOptionPane.QUESTION_MESSAGE);
        if (userMenuInput != null) {
            if (userMenuInput.matches("\\d+")) {
                int numOfPlayers = Integer.parseInt(userMenuInput);
                if (numOfPlayers >= 2 && numOfPlayers <= 10) {
                    initializeGame(numOfPlayers);
                    displayGamePanel();
                } else {
                    JOptionPane.showMessageDialog(this, "Please enter a valid number between 2 and 10.");
                }
            } else {
                JOptionPane.showMessageDialog(this, "Please enter a valid number between 2 and 10.");
            }
        }
    }

    /**
     * Method to dynamically initialize game function of UNO Online
     * Initializes functions of draw pile, player hand, discard piles, & additional game qualities (player index, turn validity, etc.)
     * @param numOfPlayers
     */
    private void initializeGame(int numOfPlayers) {
        drawPile = new Deck();
        drawPile.initializeDeck();

        // assign player-hand decks
        players = new ArrayList<>();
        for (int i = 0; i < numOfPlayers; i++) {
            players.add(new Player("Player " + (i + 1), new ArrayList<>()));
        }

        // Iterates into color & action sets and assigns to attribute values of an UNO Card
        // Dynamically shuffle initialized deck into a random set

        for (int playerAmount = 0; playerAmount < players.size(); playerAmount++) {
            Player player = players.get(playerAmount);
            for (int i = 0; i < 7; i++) {
                player.addCard(drawPile.drawCard());
            }
        }

        // assign discard pile to empty (to be placed in middle-frame)
        discardPile = new ArrayList<>();
        discardPile.add(drawPile.drawCard());

        currentPlayerIndex = 0;
        isReversed = false;
        selectedCardIndex = -1;
    }

    /**
     * Method to re-initialize & hide display menu buttons on Main Menu Screen for UNO Online 
     * Alters current game state (to playing) & removes main menu screen & buttons to load game-frame
     */
    private void displayGamePanel() {
        currentState = GameState.PLAYING;
        remove(menuPlayButton);
        remove(menuRulesButton);
        remove(menuQuitButton);
        repaint();
        
        showTurnTransition(); 
    }

    /**
     * Method to dynamically handle player-actions in UNO Online
     * Processes device-click events during gameplay, triggering events of drawing cards (double-click) from a player's hand, selecting cards (single-click) from their assorted deck, or deactivating currently-selected cards (single-click). 
     * @param cardClickAction event triggered by a Player's click in UNO Online
     */
    private void handlePlayerAction(MouseEvent cardClickAction) {
        int horitzontalUserClick = cardClickAction.getX();
        int verticalUserClick = cardClickAction.getY();
        long playerClickTime = System.currentTimeMillis();
        
        boolean isDoubleClick = false;
        if ((playerClickTime - lastActivatedPlayerClick) < 300) {
            isDoubleClick = true;
        }
        lastActivatedPlayerClick = playerClickTime;

        Player currentPlayer = players.get(currentPlayerIndex);
        ArrayList<Card> hand = currentPlayer.getHand();

        // validate click is in valid x-y distance of player deck/hand & cards
        if (horitzontalUserClick >= draw_pile_x_dist && horitzontalUserClick <= draw_pile_x_dist + card_img_width) {
            if (verticalUserClick >= draw_pile_y_dist && verticalUserClick <= draw_pile_y_dist + card_img_height) {
                
                boolean canPlayAnyCard = false;
                Card topCard = discardPile.get(discardPile.size() - 1);
                
                // ensure if card can be played or not
                for (int i = 0; i < hand.size(); i++) {
                    Card playerCard = hand.get(i);
                    if (topCard.getColor().equals("wild")) {
                        canPlayAnyCard = true;
                        break;
                    } else if (playerCard.canPlayOn(topCard)) {
                        canPlayAnyCard = true;
                        break;
                    }
                }

                // once validated, allow user to draw cards
                if (canPlayAnyCard == false) {
                    if (drawPile.isEmpty()) {
                        Card topStored = discardPile.remove(discardPile.size() - 1);
                        
                        for (int i = 0; i < discardPile.size(); i++) {
                            Card card = discardPile.get(i);
                            drawPile.addCard(card);
                        }
                        
                        discardPile.clear();
                        discardPile.add(topStored);
                        drawPile.shuffle(); // shuffle for absolute randomness
                    }
                    currentPlayer.addCard(drawPile.drawCard());
                    selectedCardIndex = -1;
                    repaint();
                } else {
                    JOptionPane.showMessageDialog(this, "You have playable cards!");
                }
                return;
            }
        }

        // card spacing & image attributes
        int deckCardSpacing = 40; // precise click distance
        int currentCardsImageWidth = (hand.size() - 1) * deckCardSpacing + card_img_width;
        int handimageOriginalWidth = player_deck_x_dist + (700 - currentCardsImageWidth) / 2; 

        // produce anims ('float' of cards) upon user-click
        for (int i = hand.size() - 1; i >= 0; i--) {
            int horitzontalCardClick = handimageOriginalWidth + (i * deckCardSpacing);
            int verticalCardClick = player_deck_y_dist;
            if (i == selectedCardIndex) {
                verticalCardClick = verticalCardClick - 20; 
            }

            if (horitzontalUserClick >= horitzontalCardClick && horitzontalUserClick <= horitzontalCardClick + card_img_width) {
                if (verticalUserClick >= verticalCardClick && verticalUserClick <= verticalCardClick + card_img_height) {
                    
                    if (isDoubleClick && selectedCardIndex == i) {
                        playSelectedCard(i);
                    } else {
                        if (selectedCardIndex == i) {
                            selectedCardIndex = -1; 
                        } else {
                            selectedCardIndex = i; 
                        }
                        repaint();
                    }
                    return;
                }
            }
        }
    }

    /**
     * Method to draw selected cards from Player's hand in UNO Online
     * Validates if card can be played, while simultaneously checking for win conditions, action types, and game effects
     * @param index index of selected Player's Card from hand
     */
    private void playSelectedCard(int index) {
        Player currentPlayer = players.get(currentPlayerIndex);
        Card chosenCard = currentPlayer.getHand().get(index);
        Card topCard = discardPile.get(discardPile.size() - 1);

        if (chosenCard.canPlayOn(topCard) || topCard.getColor().equals("wild")) {
            currentPlayer.playCard(index);
            discardPile.add(chosenCard);
            selectedCardIndex = -1;

            // pass handle-action depending on card type
            if (chosenCard.isActionCard()) {
                handleActionCard(chosenCard);
            }
            
            // validate win condtions on each player-turn
            if (currentPlayer.hasWon()) {
                JOptionPane.showMessageDialog(this, currentPlayer.getName() + " HAS WON!");
                System.exit(0);
            }
            
            nextTurn();
            showTurnTransition(); 
        } else {
            JOptionPane.showMessageDialog(this, "This card cannot be played on the current top card!");
            selectedCardIndex = -1;
            repaint();
        }
    }

    /**
     * Method to dynamically handle Player-turn transisitons in UNO Online Game
     * Notifies Player's through pop-up text (non-input) UI dialogies
     */
    private void showTurnTransition() {
        JOptionPane.showMessageDialog(this, "Pass the device to " + players.get(currentPlayerIndex).getName());
        repaint();
    }

    /**
     * Method to dynamically handle various Player Action Cards selected by a Player in UNO Online Game
     * Processes specific rules for UNO Cards depending on their value-type attribute (of 'Reverse', 'Skip', 'Wild', 'Draw 2', 'Draw 4', etc.)
     * @param card the specific UNO Card drawn by the current player 
     */
    private void handleActionCard(Card card) {
        String userActionCard = card.getValue();
        if (userActionCard.equals("reverse")) {
            if (isReversed) {
                isReversed = false;
            } else {
                isReversed = true;
            }
            
            // Handle 2 player game exception (to avoid skipping turns)
            if (players.size() == 2) {
                nextTurn();
            }
        } else if (userActionCard.equals("skip")) { // skip / block 
            nextTurn();
        } else if (userActionCard.equals("change")) {

            String[] colorPrompts = {"Red", "Blue", "Green", "Yellow"};
            String newUserColor = (String) JOptionPane.showInputDialog(this, "Select new color:", 
                "Wild Card", JOptionPane.QUESTION_MESSAGE, null, colorPrompts, colorPrompts[0]);

            if (newUserColor != null) {
                card.setColor(newUserColor.toLowerCase());
            } else {
                card.setColor("red"); 
            }
        } else if (userActionCard.equals("+2")) {

            nextTurn();
            Player target = players.get(currentPlayerIndex);
            for (int i = 0; i < 2; i++) {
                if (drawPile.isEmpty() == false) {
                    target.addCard(drawPile.drawCard());
                }
            }
        } else if (userActionCard.equals("+4")) {

            String[] colorPrompts = {"Red", "Blue", "Green", "Yellow"};
            String newUserColor = (String) JOptionPane.showInputDialog(this, "Select new color:", 
                "Wild Card (+4)", JOptionPane.QUESTION_MESSAGE, null, colorPrompts, colorPrompts[0]);
            if (newUserColor != null) {
                card.setColor(newUserColor.toLowerCase());
            } else {
                card.setColor("red");
            }
            
            nextTurn();
            Player targetPlayer = players.get(currentPlayerIndex);
            for (int i = 0; i < 4; i++) {
                if (drawPile.isEmpty() == false) {
                    targetPlayer.addCard(drawPile.drawCard());
                }
            }
        }
    }

    /**
     * Method to dynamically increment or decrement player index of UNO Game
     * Set index incrementation/decrementation to current player direction based on boolean validity of reversed player direction
     */
    private void nextTurn() {
        if (isReversed == false) {
            currentPlayerIndex = currentPlayerIndex + 1;
            if (currentPlayerIndex >= players.size()) {
                currentPlayerIndex = 0;
            }
        } else {
            currentPlayerIndex = currentPlayerIndex - 1;
            if (currentPlayerIndex < 0) {
                currentPlayerIndex = players.size() - 1;
            }
        }
    }

    /**
     * Method to render the game graphics onto the main Game Panel GUI in UNO Online Game
     * Validates current gate sate to draw main menu or active gameboard & cards from Player's hand
     * @param graphics default Graphics rendering
     */
    @Override
    protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);
        Graphics2D gameGraphics = (Graphics2D) graphics;

        if (currentState == GameState.MENU) {
            if (mainMenuBackground != null) {
                graphics.drawImage(mainMenuBackground, 0, 0, getWidth(), getHeight(), this);
            }
        } else if (currentState == GameState.PLAYING) {
            if (gameBoardBackground != null) {
                graphics.drawImage(gameBoardBackground, 0, 0, getWidth(), getHeight(), this);
            }
            
            gameGraphics.setColor(Color.WHITE);
            gameGraphics.setFont(new Font("SansSerif", Font.BOLD, 14));
            String activeColorInfo = discardPile.get(discardPile.size() - 1).getColor().toUpperCase();
            gameGraphics.drawString(players.get(currentPlayerIndex).getName() + " | Draw: " + activeColorInfo, 35, 140);
            
            if (discardPile.isEmpty() == false) {
                Card topCard = discardPile.get(discardPile.size() - 1);
                Image cardImage = getCardImage(topCard, discard_pile_x_length, discard_pile_y_img_height);
                if (cardImage != null) {
                    graphics.drawImage(cardImage, discard_pile_x_dist, discard_pile_y_distance, discard_pile_x_length, discard_pile_y_img_height, this);
                } else {
                    graphics.setColor(Color.WHITE);
                    graphics.fillRect(discard_pile_x_dist, discard_pile_y_distance, card_img_width, card_img_height);
                    graphics.setColor(Color.BLACK);
                    graphics.drawString("NO IMG", discard_pile_x_dist + 25, discard_pile_y_distance + 70);
                }
            }

            
            gameGraphics.setColor(Color.WHITE);
            gameGraphics.setFont(new Font("SansSerif", Font.BOLD, 24));
            gameGraphics.drawString("DRAW PILE", draw_pile_x_dist - 15, draw_pile_y_dist - 29);

            gameGraphics.setColor(new Color(20, 20, 20, 200));
            gameGraphics.fillRoundRect(draw_pile_x_dist, draw_pile_y_dist, card_img_width, card_img_height, 15, 15);
            gameGraphics.setColor(Color.WHITE);
            gameGraphics.setFont(new Font("SansSerif", Font.BOLD, 18));
            gameGraphics.drawString("DRAW", draw_pile_x_dist + 22, draw_pile_y_dist + 75);


            Player player = players.get(currentPlayerIndex);
            ArrayList<Card> hand = player.getHand();
            int deckCardSpacing = 40;
            int currentCardsImageWidth = (hand.size() - 1) * deckCardSpacing + card_img_width;
            int handimageOriginalWidth = player_deck_x_dist + (700 - currentCardsImageWidth) / 2;

            for (int i = 0; i < hand.size(); i++) {
                Card card = hand.get(i);
                int horitzontalCardClick = handimageOriginalWidth + (i * deckCardSpacing);
                int verticalCardClick = player_deck_y_dist;
                

                if (i == selectedCardIndex) {
                    verticalCardClick = verticalCardClick - 20;
                }

                Image cardImage = getCardImage(card, card_img_width, card_img_height);
                if (cardImage != null) {
                    graphics.drawImage(cardImage, horitzontalCardClick, verticalCardClick, card_img_width, card_img_height, this);
                } else {
                    graphics.setColor(Color.WHITE);
                    graphics.fillRoundRect(horitzontalCardClick, verticalCardClick, card_img_width, card_img_height, 15, 15);
                    graphics.setColor(Color.BLACK);
                    graphics.drawRoundRect(horitzontalCardClick, verticalCardClick, card_img_width, card_img_height, 15, 15);
                    graphics.drawString(card.getValue(), horitzontalCardClick + 30, verticalCardClick + 70);
                }
            }

            Image drawImage = null;
            if (drawPile.isEmpty() == false) {
                Card topDraw = drawPile.displayLastDrawCard();
                drawImage = getCardImage(topDraw, card_img_width, card_img_height);
            }

            if (drawImage != null) {
                graphics.drawImage(drawImage, draw_pile_x_dist, draw_pile_y_dist, card_img_width, card_img_height, this);
            } else {
                gameGraphics.setColor(new Color(20, 20, 20, 200));
                gameGraphics.fillRoundRect(draw_pile_x_dist, draw_pile_y_dist, card_img_width, card_img_height, 15, 15);
                gameGraphics.setColor(Color.WHITE);
                gameGraphics.drawString("DRAW", draw_pile_x_dist + 22, draw_pile_y_dist + 75);
            }
        }
    }

    /**
     * Method to dynamically map Card Objects to their respective image icon representation in UNO Online Game
     * Maps a Card object to its corresponding image file in the assets directory. Searches for matching `.png` or `.jpg` assets based on the card's color and value
     * * @param card Card object to find the image for
     * @param img_width  desired width for the returned image
     * @param img_height desired height for the returned image
     * @return a scaled Image of the card, or null if the file cannot be found
     */
    private Image getCardImage(Card card, int img_width, int img_height) {
        String color = card.getColor().toLowerCase();
        String value = card.getValue().toLowerCase();

        // declare standard relative file path (titled 'assets/' in git folder)
        String relativeFilePath = "assets/";
        String fileName = "";
        String fileType = ".png";

        // locate type of card & assign to a set file-name for card sorting
        if (value.equals("change") || value.equals("+4") || color.equals("wild")) {
            relativeFilePath = relativeFilePath + "wild-spec_cards/";
            
            if (value.equals("change")) {
                fileName = "Wild" + fileType;
            } else if (value.equals("+4")) {
                fileName = "Wild_Draw_4" + fileType;
            } else {
                fileName = "Wild" + fileType; 
            }
        } else {
            // common path of cards in assets
            relativeFilePath = relativeFilePath + color + "_cards/";
            
            // substring first letter & type for building type
            String firstLetter = color.substring(0, 1).toUpperCase();
            String restOfWord = color.substring(1);
            String colorPrefix = firstLetter + restOfWord;

            String stringValue = value;
            if (value.equals("skip")) {
                stringValue = "Skip";
            } else if (value.equals("reverse")) {
                stringValue = "Reverse";
            } else if (value.equals("+2")) {
                stringValue = "Draw_2";
            }
            
            // build valid file name to locate across 'assets/' for each specific card type
            fileName = colorPrefix + "_" + stringValue + fileType;

        }
        
        // locate file in .png (standard) or .jpg (alternate) & return valid icon depending on build file name
        File imageFile = new File(relativeFilePath + fileName);
        if (imageFile.exists() == false) {
            String newFileName = fileName.replace(fileType, ".jpg");
            imageFile = new File(relativeFilePath + newFileName);
        }
        
        if (imageFile.exists() == true) {
            String absolutePath = imageFile.getAbsolutePath();
            ImageIcon icon = getHighQualityIcon(absolutePath, img_width, img_height);
            return icon.getImage();
        }
        
        return null; 
    }
}
