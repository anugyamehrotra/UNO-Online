import java.util.ArrayList;
import java.util.Scanner;

class Player {

    // Player attributes
    private String name;
    private ArrayList<Card> hand;

    /** Constructor for an individual Player object
     * @param name Name Value: Individual player names (Format: "Player 1", "Player 2"..)
     * @param hand Deck in Player Hand
     */

    public Player(String name, ArrayList<Card> hand){
        this.name = name;
        this.hand = hand;
    }
    

    /** Method to represent an active player's deck in an UNO Game 
     * @param hand assortment of UNO Cards in a player's deck
     * Dyanmically builds a 2D representation of a player deck by converting individual cards to string representations, isolating into rows and columns, and populating a 2D formatted result (with respective rows and columns of cards) to be outputted for seamless visual performance in game
     */
    public void displayHand(ArrayList<Card> hand){
        if(!(hand.isEmpty())){
            int playerCards = hand.size();

            // 2D representation of Player Deck
            String[][] handOutput = new String[playerCards][];

            // toString individual UNO Cards
            for(int i = 0; i < playerCards; i ++){
                handOutput[i] = hand.get(i).toString().split("\n");
            }

            // Populate 2D Player Deck 
            for(int row = 0; row < 5; row++){
                for(int col = 0; col < playerCards; col++){
                    System.out.print(handOutput[col][row] + " ");
                }
                System.out.println();
            }
        }
    }

    
    /** 
     * Method to return the current card input of a user
     * @param input current input based on user prompt from Game window
     * @return valid index of selected user card
     */
    int getInput(Scanner input){
        int cardNum = 0;
        while (true){
            cardNum = input.nextInt();
            if (cardNum < hand.size() && cardNum >= 0){
                break;
            } else{
                System.out.print("Invalid card number, please try again by choosing a valid card number in your deck");
            }
        }
        return cardNum;
    }

    /** Method to update a player hand based on drawn player action
     * @param index index of player's UNO Card in a deck
     * @return modified player deck with an UNO card drawn
     */
    Card playCard(int index){
        return hand.remove(index);
    }

    /** Method to update a player hand based on add player action
     * @param card UNO card added to player's deck
     */
    void addCard(Card card){
        hand.add(card);
    }

    /** Method to return the name attribute of a player in an UNO Game
     * @return string attribute of user name
     */
    public String getName(){
        return this.name;
    }

    /** Method to return the player-hand attribute of a player in an UNO Game
     * @return ArrayList attribute of user name
     */
    public ArrayList<Card> getHand(){
        return this.hand;
    }

    /** Method to confirm player victory
     * @return boolean validity to confirm empty deck size (indicating win)
     */
    boolean hasWon(){
        return hand.size() == 0;
    }
}
