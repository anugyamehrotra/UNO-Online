import java.util.ArrayList;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {

        // UNO DIALOGUE PLAYER -- TERMINAL VERSION
        // TO RUN THE UNO GAME, ENSURE YOU HAVE ALL JAVA PACKAGES, PLUGINS, AND NECESSARY SOFTWARE INSTALLED TO RUN THE JAVA COMPILER
        // AS IDE LOADS, CLICK RUN TO START THE GAME
        // FOLLOW ALL INPUT INSTRUCTIONS PROVIDED IN THE OUTPUT TERMINAL
        
        System.out.println("****************************************");
        System.out.println("*          UNO Online © 2026           *");
        System.out.println("**************************************** \n");

        System.out.println("************* HOW TO PLAY *************");
        System.out.println("*     Start a game with friends        *");
        System.out.println("*    Match cards by color or number    *");
        System.out.println("*    Use special cards to help win     *");
        System.out.println("*    Get rid of all your cards first   *");
        System.out.println("*    First to 0 cards in their deck    *");
        System.out.println("*               wins!                  *");     
        System.out.println("**************************************** \n");

        Scanner mainUserMenuScanner = new Scanner(System.in);

        while(true){
             System.out.println("\nWelcome to UNO Online © 2026");
             System.out.println("Please select your choice: TAKE ME TO MENU (ENTER 'PLAY' or 'START') | TAKE ME TO RULES (ENTER 'RULES' or 'HELP' | OR EXIT (ENTER 'EXIT' OR 'QUIT') ");
             String menuOption = mainUserMenuScanner.nextLine().trim().toLowerCase();

             if(menuOption.equals("start") || menuOption.equals("game") || menuOption.equals("play")){

                Deck draw = new Deck();
                ArrayList<Player> playerList = new ArrayList<Player>();
            
                int numOfPlayers = 0;

                while(true){
                    System.out.println("Please enter the number of players this UNO Round (2-10): ");
                    String userInput = mainUserMenuScanner.nextLine().trim();

                    if(userInput.matches("\\d+")){
                        numOfPlayers = Integer.valueOf(userInput);
                    }

                    if(numOfPlayers >= 2 && numOfPlayers <= 10){
                        break;
                    }

                    System.out.println("Invalid number of players! Please try again with two (2) or ten (10) players: \n ");
                }

                System.out.println("\n****************************************");
                System.out.println("*             LET's BEGIN              *");
                System.out.println("**************************************** \n");

                for (int i = 0; i < numOfPlayers; i++) {
                    playerList.add(new Player("Player " + (i + 1), new ArrayList<Card>()));
                }

                ArrayList<Card> discard = new ArrayList<Card>();
                Game game = new Game(playerList, draw, discard, 0, false);
                game.startGame();

            } else if (menuOption.equals("rules") || menuOption.equals("help") || menuOption.equals("guide")){
                System.out.println("\nPlease visit https://www.unorules.com/ for all UNO Game rules");
            } else if(menuOption.equals("exit") || menuOption.equals("quit") || menuOption.equals("close")){
                System.out.println("\nGoodbye!");
                mainUserMenuScanner.close();
                break;
            } else{
                System.out.println("\nInvalid prompt input! Please try again by inputting a valid user choice!");
            }
        } 
    }  
}
