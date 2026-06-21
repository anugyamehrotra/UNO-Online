import java.util.ArrayList;
import java.util.Scanner;

public class Game {
    private ArrayList<Player> players;
    private Deck drawPile;
    private ArrayList<Card> discardPile;
    private int currentPlayerIndex;
    private boolean isReversed;
    private Scanner input;

    /**
     * Constructor for the UNO Game
     *
     * @param players  player instances interacting in a game
     * @param drawPile   assorted draw pile for players
     * @param discardPile  discarded UNO card list
     * @param currentPlayerIndex  instantaneous player index in a game
     * @param isReversed  boolean to indicate the directional sequence of an UNO game
     */
    Game(ArrayList<Player> players, Deck drawPile, ArrayList<Card> discardPile, int currentPlayerIndex,
            boolean isReversed) {
        this.players = players;
        this.drawPile = drawPile;
        this.discardPile = discardPile;
        this.currentPlayerIndex = currentPlayerIndex;
        this.isReversed = isReversed;
        this.input = input;
    }

    /**
     * Method to set up the initial state of an UNO Game
     * Initializes a randomized, shuffled draw pile to deal seven (7) cards to individual participating players
     */
    void setupGame() {
        drawPile.initializeDeck();
        for (Player current : players) {
            for (int i = 0; i < 7; i++) {
                current.addCard(drawPile.drawCard());
            }
        }
    }

    /**
     * Method to dynamically increment or decrement player index of UNO Game
     * Set index incrementation/decrementation to current player direction based on boolean validity of reversed player direction
     */
    void nextTurn() {
        // Forward (clockwise) player direction
        if (!isReversed) {
            currentPlayerIndex++;
            if (currentPlayerIndex >= players.size()) {
                currentPlayerIndex = 0;
            }
        } else {
            // Backward (counter-clockwise) player direction
            currentPlayerIndex--;
            if (currentPlayerIndex < 0) {
                currentPlayerIndex = players.size() - 1;
            }
        }
    }


    /**
     * Method to draw cards for a given player
     * @param player the player to draw a card currently
     */
    void drawCard(Player player) {
        if (drawPile.isEmpty()) {
            Card topStored = discardPile.remove(discardPile.size() - 1);
            for (Card c : discardPile) {
                drawPile.addCard(c);
            }

            discardPile.clear();
            discardPile.add(topStored);
            drawPile.shuffle();
        }
        player.addCard(drawPile.drawCard());
    }

    /**
     * Method to check whether the current player can play or needs to draw a card
     * @param player  the current player taking their turn
     * @param topCard the card at the top of the pile
     * @return boolean whether or not the player can play
     */
    boolean canPlayCard(Player player, Card topCard) {
        System.out.println("Player " + (currentPlayerIndex + 1) + "'s turn");
        System.out.println(topCard.toString());
        player.displayHand(player.getHand());

        boolean canPlay = false;
        for (int i = 0; i < player.getHand().size(); i++) {
            Card currCard = player.getHand().get(i);
            if (topCard.getColor().equals("wild")) {
                canPlay = true;
                break;
            }
            if (currCard.canPlayOn(topCard)) {
                canPlay = true;
            }
        }
        return canPlay;
    }


    /**
     * Method to handle user card input until absolute validity based on UNO Decl
     * Prevents crashing of UNO Game by rejecting non-numeric input and out of range values
     * @param player the current player drawing a card from UNO Deck
     * @return valid index of selected user card
     */
    int getPlayerCardInput(Player player){
        while(true){
            System.out.printf("\nEnter the card number to play (Cards: 0 - %d) or 'EXIT' to close the game: ", player.getHand().size()-1);
            String userInput = input.nextLine().trim().toLowerCase();

            if(userInput.matches("\\d+")){
                int userCardInput = Integer.valueOf(userInput);

                if(userCardInput >= 0 && userCardInput <= player.getHand().size()-1){
                    return userCardInput;
                }
            } else if (userInput.equals("exit") || userInput.equals("quit") || userInput.equals("close")){
                System.out.println("\nGoodbye!");
                System.exit(0);
            }

            System.out.printf("\nInvalid card number input! Please try again with a card from 0 - %d:\n ", player.getHand().size()-1);
        }
    }

    /**
     * Method to handle player action cards
     * @param playerCard the UNO card placed by a player
     */
    void handleActionCard(Card playerCard, Scanner input) {
        String action = playerCard.getValue();

        if (action.equals("reverse")) {
            isReversed = !isReversed;
            System.out.printf("Direction reversed! Player %d now plays! \n", currentPlayerIndex + 1);

            // Handle 2 player game exception (to avoid skipping turns)
            if (players.size() == 2) {
                nextTurn();
            }

        } else if (action.equals("skip")) { // skip / block
            System.out.printf("Player %d skipped! Next player loses their turn! \n", currentPlayerIndex + 1);
            nextTurn();

        } else if (action.equals("change")) {
            System.out.printf(
                    "Player %d played a wild card! Enter the new color of cards to be played (Red, Blue, Green, Yellow): \n",
                    currentPlayerIndex + 1);
            String newPlayerColor = input.next();
            playerCard.setColor(newPlayerColor);

            System.out.printf("The new color to be played is: %s", newPlayerColor);

        } else if (action.equals("+2")) {
            System.out.printf("Player %d played a +2 card! Next player has to draw two (2) cards! \n",
                    currentPlayerIndex + 1);
            nextTurn();

            Player playerToPlayCards = players.get(currentPlayerIndex);

            for (int i = 0; i < 2; i++) {
                if (!drawPile.isEmpty()) {
                    playerToPlayCards.addCard(drawPile.drawCard());
                }
            }

        } else if (action.equals("+4")) {
            System.out.printf("Player %d played a +4 card! Next player has to draw four (4) cards! \n",
                    currentPlayerIndex + 1);
            nextTurn();

            Player playerToPlayCards = players.get(currentPlayerIndex);

            for (int i = 0; i < 4; i++) {
                if (!drawPile.isEmpty()) {
                    playerToPlayCards.addCard(drawPile.drawCard());
                }
            }
        }
    }

    /**
     * Method of gameplay loop of UNO Game
     * Handles playability of current players & validity of card-player actions
     */
    void play() {
        Player player = players.get(currentPlayerIndex);
        Card topCard = discardPile.get(discardPile.size() - 1);
        boolean canPlay = canPlayCard(player, topCard);

        if (!canPlay) {
            System.out.println("No playable cards, drawing from the pile.");
            drawCard(player);
            return;
        } else {
            while (true) {
                int cardNum = getPlayerCardInput(player);
                Card chosenCard = player.getHand().get(cardNum);

                if (chosenCard.canPlayOn(topCard)) {
                    player.playCard(cardNum);
                    discardPile.add(chosenCard);

                    if (chosenCard.isActionCard()) {
                        handleActionCard(chosenCard, input);
                    }
                    break;
                } else {
                    System.out.println("This card cannot be played currently, choose another.");
                }
            }
        }
        return;
    }

    /**
     * Method to initialize the UNO Game through game loop
     * Handles initialization of user decks, placement of first instantaneous card, and validity of player win(s) 
     */
    void startGame() {
        input = new Scanner(System.in);
        setupGame();
        discardPile.add(drawPile.drawCard());

        if (discardPile.get(0).isActionCard()) {
            handleActionCard(discardPile.get(0), input);
        }
        while (true) {
            play();
            if (players.get(currentPlayerIndex).hasWon()) {
                System.out.println("\n****************************************");
                System.out.println("          PLAYER " + (currentPlayerIndex) + " HAS WON          ");
                System.out.println("****************************************");
                break;
            }
            nextTurn();
        }
    }

    /**
     * Method to return instantaneous player index in an UNO Game
     * @return current active player in round of UNO Game
     */
    public int getCurrentPlayerIndex() {
        return this.currentPlayerIndex;
    }

    /**
     * Method to return draw pile of a round in an UNO Game
     * @return Deck object containing uninteracted cards
     */
    public Deck getDrawPile() {
        return this.drawPile;
    }

    /**
     * Method to return primary stack of played cards in UNO Game
     * @return ArrayList attribute containing history of user-played UNO cards
     */
    public ArrayList<Card> getDiscardPile() {
        return this.discardPile;
    }
}
