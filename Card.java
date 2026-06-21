public class Card {

    // UNO Card Attributes
    private String color; 
    private String value; 


    /** Constructor for an individual UNO Card
     * @param color Color value of UNO Card: "Red" (r), "Blue" (b), "Green" (g), "Yellow" (y)
     * @param value Value type of UNO: "0-9" (number value), "+2" (add), "+4" (add), skip/block (skip/block instantenous turn), change (change color of user color-objective), reverse (reverse order of player objective)
     */

    Card(String color, String value){
        this.color = color.toLowerCase();
        this.value = value.toLowerCase();
    }
    
    /** Method to return string representation of an UNO Card
     * @return formatted string representation of an ASCII UNO Card
     */
    @Override
    public String toString(){ 
        // Format color & value attributes as display variables
        String tempCardValueHolder = value.toLowerCase();
        String cardSymbol = tempCardValueHolder;
        String colorSymbol = color.substring(0, 1).toUpperCase();
        

        // Handle special value attributes of UNO Card in ASCII characters
        if(tempCardValueHolder.equals("skip")){
            cardSymbol = "Ø";

        } else if(tempCardValueHolder.equals("reverse")){
            cardSymbol = "↺";

        } else if(tempCardValueHolder.equals("change")){
            cardSymbol = "⊚";
        } 
    
        // Handle spacing of color and value attributes of UNO Card representation
            // Format: Seven (7) char approx. horizontally by Five (5) lines down
        String addedColorSpace;
            if (colorSymbol.length() > 1) {
                addedColorSpace = "  ";
            } else {
                addedColorSpace = "   ";
            }

        String addedValueSpace;
            if (cardSymbol.length() > 1) {
                addedValueSpace = " ";
            } else {
                addedValueSpace = "  ";
            }

        // Formatted UNO Card
            // Break into five (5) unique lines with card representation and symbols
        String lineOne = "  ————— ";
        String lineTwo = " | " + colorSymbol + addedColorSpace + "|";
        String lineThree = " |  " + cardSymbol + addedValueSpace + "|";
        String lineFour = " |   " + colorSymbol + " |";
        String lineFive = "  ————— ";

        return lineOne + "\n" + lineTwo + "\n" + lineThree + "\n" + lineFour + "\n" + lineFive;
    }

    /** Method to eturn the color string attribute of an UNO Card
     * @return string representation of the UNO color
     */
    String getColor(){
        return color;
    }

    /** Method to return the value string attribute of an UNO Card
     * @return string representation of the UNO value
     */
    String getValue(){
        return value;
    }

    /** Method to set color attribute of an UNO Card
     * @param col color attribute to be set to original UNO Card attributes
     */
    void setColor(String col){
        this.color = col.toLowerCase();
    }

    /** Method to set value attribute of an UNO Card
     * @param val value attribute to be set to original UNO Card attributes
     */
    void setValue(String val){
        this.value = val;
    }

    /** Returns boolean validity for simultaneous interaction of UNO Cards
     * @param other other UNO Card to be compared
     * @return boolean validity of playable card
     */
    boolean canPlayOn(Card other){
        return this.color.equals("wild") || this.color.equals(other.color) || this.value.equals(other.value) || other.color.equals("wild");
    }
    
    /** Method to evaluate special value-type of UNO Card
     * @return boolean validity of special action-card type
     */
    boolean isActionCard(){
        return this.value.equals("skip") || this.value.equals("reverse") || this.value.equals("+4") || this.value.equals("+2") || this.value.equals("change");
    }
}
