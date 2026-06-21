import java.util.ArrayList;

public class Deck {
    private ArrayList<Card> cards;

    /** Initialize a new empty deck
     * 
     */
    Deck(){
        this.cards = new ArrayList<Card>();
    }

    /** Method to add a card to the deck
     * @param c card to be added to the deck
     */

    void addCard(Card c){
        cards.add(c);
    }

    
    /** Method to dynamically initialize an UNO Deck 
     * Iterates into color & action sets and assigns to attribute values of an UNO Card
     * Dynamically shuffle initialized deck into a random set
     */ 
    void initializeDeck(){
        String[] colors = new String[] {"Red", "Blue", "Green", "Yellow"};
        String[] actions = new String[] {"+2", "+4", "skip", "change", "reverse"};

        for(String c : colors){
            // Declare set of ten (10) color cards (range: 0-9)
            for(int i = 0; i <= 9; i++){
                cards.add(new Card(c, String.valueOf(i)));
            }

            // Declare set of nine (9) color cards (range: 1-9)
            for(int i = 1; i <= 9; i++){
                cards.add(new Card(c, String.valueOf(i)));
            }

            // Declare set of two (2) color cards for actions of: "skip", "reverse", "+2"
            for(int i = 0; i < 2; i ++){
                cards.add(new Card(c, actions[2])); // 2 block cards ("skip")
                cards.add(new Card(c, actions[4])); // 2 swap cards ("reverse")
                cards.add(new Card(c, actions[0])); // 2 +2 swap cards ("+2")
            }
        }

        // Declare set of four (4) color cards for actions of: "swap" & "+4"
        for (int i = 0; i < 4; i++) {
            cards.add(new Card("Wild", actions[3])); // 4 swap color cards ("change")
            cards.add(new Card("Wild", actions[1])); // 4 +4 random color cards ("+4")
        }

        shuffle();

    }

    /** Method to dynamically shuffle UNO Deck
     * Iterates backward into deck by dynamically swapping individual cards with a random unshuffled selection
     * Dynamically update randomized order of ArrayList UNO Cards
     */
    void shuffle(){ 
        for(int i = this.cards.size() - 1; i >= 0; i --){

            int indexSelection = (int) (Math.random() * (i+1));
            
            Card tempHolder = this.cards.get(i);
            this.cards.set(i, this.cards.get(indexSelection));
            this.cards.set(indexSelection, tempHolder);
        }
    }

    /** Method to update index instances in new empty deck
     * @return modified deck with an UNO card drawn
     */
    Card drawCard(){
        return cards.remove(cards.size()-1);
    }

    /** Method to confirm null validity of an UNO Card
     * @return boolean validity of card size
     */
    boolean isEmpty(){
        return cards.size() == 0;
    }

    /** Method to return the last instance of an UNO Card on the Uno Game Draw Pile
     * @return a valid UNO Card of the last instance in the Draw Pile
     */
    Card displayLastDrawCard() {
        if(cards.isEmpty()){
            return null;
        } else {
            return cards.get(cards.size() -1);
        }
    }
}
