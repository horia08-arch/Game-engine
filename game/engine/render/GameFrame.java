package render;

import events.EventHandler;
import input.KeyboardInput;
import input.MouseInput;
import java.awt.Dimension;
import javax.swing.JFrame;
import util.Vector2;


/**
 * Parent and owner to all Swing components used in our game.
 */
public class GameFrame extends JFrame {
    private JFrame frame;
    public Canvas canvas;
    private HUD hud;
    public Menu menu;
    public EventHandler eventHandler;

    /**
     * GameFrame Constructor.
     */
    public GameFrame(Camera camera, Dimension screenSize) {
        frame = new JFrame("Jungle Javelin");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        //TODO: bind close to something we can control.

        frame.setLocation(0, 0);
        frame.setResizable(false);
        frame.setPreferredSize(screenSize);
        frame.setLayout(null); // disable layout manager seeing we're doing it ourselves.
        frame.setFocusable(true);

        //TODO: properly handle resizing of canvas and frame.
        canvas = new Canvas(camera, screenSize);
        hud = new HUD();
        menu = new Menu(eventHandler);

        menu.setBounds(0, 0, screenSize.width, screenSize.height);

        frame.add(menu);
        frame.add(hud);
        frame.add(canvas);

        frame.pack();
        frame.setVisible(true);
        frame.requestFocus();
    }

    /**
     * Update the information available to HUD.
     * containing relevant information for developers and reviewers.
     * updating only refreshes the information available, rendering of the HUD is done on a timer.
     * @param fps latest measured fps
     * @param cameraPosition latest measured camera position   
     * @param charPosition latest measured character position
     * @param charVelocity latest measured character velocity
     * @param movementUnits latested measured movement units
     */
    public void updateHUD(
        String levelName,
        float fps, 
        Vector2 cameraPosition,
        Vector2 charPosition, 
        Vector2 charVelocity, 
        Vector2 movementUnits
    ) {
        hud.setInfo(levelName, fps, cameraPosition, charPosition, charVelocity, movementUnits);
    }

    /**
     * bind KeyboardInput to GameFrame.
     */
    public void addKeyboardInput(KeyboardInput k) {
        frame.addKeyListener(k);
    }

    /**
     * bind MouseInput to GameFrame.
     */
    public void addMouseInput(MouseInput m) {
        frame.addMouseListener(m);
    }

    /**
     * Ensure that repainting GameFrame also repaints canvas.
     */
    public void repaint() {
        frame.repaint();
        canvas.repaint();
        hud.repaint();

        if (menu.active) {
            menu.setVisible(true);
            canvas.setVisible(false);
            hud.setVisible(false);
        } else {
            menu.setVisible(false);   // Hide the menu when not active
            canvas.setVisible(true);
            hud.setVisible(true);
        }
    }
}