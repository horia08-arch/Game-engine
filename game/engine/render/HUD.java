package render;

import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Locale;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.Timer;
import util.Vector2;


/**
 * Heads Up Display to display relevant information for
 * the developer and any reviewers of the game.
 */
public class HUD extends JPanel {

    private JLabel label;
    private String levelName;
    private float fps;
    private Vector2 cameraPosition;
    private Vector2 charPosition;
    private Vector2 charVelocity;
    private Vector2 movementUnits;

    /** Construct a new HUD object which is updated once every 100ms. */
    HUD() {
        super();

        // never scaling this because it is minimum size to display text at given font size.
        this.setBounds(0, 0, 300, 120); 

        label = new JLabel();
        label.setFont(new Font("Monospaced", Font.PLAIN, 14));

        this.add(label);

        // Update HUD only once every 100ms 
        new Timer(100, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                SwingUtilities.invokeLater(() -> {
                    // Update the label's text with the latest information
                    label.setText(buildInfoText());
                    label.revalidate();  // Recalculate layout if needed
                    label.repaint();     // Force a repaint to show the changes
                });
            }
        }).start();
    }

    /**
     * Update information to be displayed.
     * does not actually display the new info
     */
    public void setInfo(
        String levelName,
        float fps, 
        Vector2 cameraPosition,
        Vector2 charPosition, 
        Vector2 charVelocity, 
        Vector2 movementUnits
    ) {

        // update internal state only
        this.levelName = levelName;
        this.fps = fps;
        this.cameraPosition = cameraPosition;
        this.charPosition = charPosition;
        this.charVelocity = charVelocity;
        this.movementUnits = movementUnits;
    }

    private String buildInfoText() {
        return String.format(
            Locale.US,
            "<html> Level:  %s<br>"
            + "%10.2f FPS<br>" 
            + "CamPos:  %s<br>" 
            + "CharPos: %s<br>" 
            + "CharVel: %s<br>" 
            + "CharMov: %s<br>",
            levelName, fps, cameraPosition, charPosition, charVelocity, movementUnits
        );
    }
}
