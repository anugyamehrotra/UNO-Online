import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import javax.swing.JButton;

public class GameButtonGUI extends JButton {
    
    // Game Button Attributes
    private boolean isHovered = false;
    private Color defaultColor = new Color(40, 40, 40, 220);
    private Color hoverColor = new Color(80, 80, 80, 255);
    private Color textColor = Color.WHITE;

    /**
     * Constructor for GameButtonGUI in UNO Online Game
     * Initializes buttons by removing default styles & applying custom attributes (fonts, styling, focus, etc.) for hand cursor and hover event listeners
     * @param text String representation to be displayed on buttons (hidden via image unless null)
     */
    public GameButtonGUI(String text) {
        super(text);
        setContentAreaFilled(false);
        setFocusPainted(false);
        setBorderPainted(false);
        setOpaque(false);
        setForeground(textColor);
        setFont(new Font("SansSerif", Font.BOLD, 22));
        setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        addMouseListener(new MouseListener() {
            @Override
            public void mouseClicked(MouseEvent cardClickAction) {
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
                isHovered = true;
                repaint();
            }

            @Override
            // handle mouse exited event (click once upon single-press to deactivate current card selection)
            public void mouseExited(MouseEvent cardDeselectAction) {
                isHovered = false;
                repaint();
            }

            

        });
    }

    /**
     * Method to override default Swing painting to render a custom rounded rectangle background
     * Applies anti-aliasing for smooth edging and dynamically changes color based on hover state (hidden via image)
     * * @param graphics standard Graphics context for drawing component
     */
    @Override
    protected void paintComponent(Graphics graphics) {
        Graphics2D gameGraphics = (Graphics2D) graphics.create();
        gameGraphics.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        if (isHovered == true) {
            gameGraphics.setColor(hoverColor);
        } else {
            gameGraphics.setColor(defaultColor);
        }
        
        gameGraphics.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
        super.paintComponent(graphics);
        gameGraphics.dispose();
    }
}
