package render;

import java.awt.Dimension;
import java.awt.Graphics;
import javax.swing.JPanel;

/**
 * Canvas to draw all instances on.
 * Uses camera for custom paint function
 */
public class Canvas extends JPanel {
    private Camera camera;

    /**
     * Create new Canvas opbject to draw world on.
     * @param camera camera to render with
     * @param screenSize size of screen is also size of canvas
     */
    Canvas(Camera camera, Dimension screenSize) {
        super();
        this.camera = camera;
        this.setPreferredSize(screenSize);
        this.setBounds(0, 0, screenSize.width, screenSize.height);

    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        camera.render(g);
    }

}
