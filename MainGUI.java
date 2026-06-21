import javax.swing.JFrame;
import javax.swing.SwingUtilities;

public class MainGUI extends JFrame {

    // Main Frame UI -- UNO Online
    public MainGUI() {
        setTitle("UNO Online © 2026");
        setSize(1107, 708);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setLocationRelativeTo(null); 
        
        GamePanelGUI gamePanel = new GamePanelGUI();
        add(gamePanel);
    }


    // Uno Online -- HOW TO
    // TO RUN GUI BASED PROGRAM:
        // RUN MAINGUI.JAVA TO INTERACT WITH VISUAL-BASED UNO GAME.
        // AS MENU PROMPT OPENS, ENTER A VALID NUMBER OF PLAYERS & ENGAGE AS A GROUP
        // FOLLOW GAMES RULES PRESENTED IN MENU OPTION
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                MainGUI mainFrame = new MainGUI();
                mainFrame.setVisible(true);
            }
        });
    }
}
