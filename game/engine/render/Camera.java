package render;

import java.awt.Color;
import java.awt.Dimension; // TODO: consider deprecating Dimension in favor of Vector2
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.Rectangle;
import util.Constants;
import util.Vector2;
import world.Instance;
import world.World;

/**Camera class, handles translation from position to pixels on screen. */
public class Camera {
    private World world;
    public Cinematics cinematics;

    private Vector2 cameraPosition; //position of the camera
    private Dimension screenSize; // screenSize in pixels
    private Dimension halfScreenSize; // cached value for half screen size
    private float zoom;

    private Vector2 screenStuds; // screenSize in studs
    private float xTransform; // cached value transforming studs to pixels for the x axis
    private float yTransform; // cached value transforming studs to pixels for the y axis
    
    // computed pixelsPerStud to be 100
    // did so using the assumption that 1920 x 1080 can fit 19.2 x 10.8 studs
    final float pixelsPerStud = 100; // used for conversion from position to pixels.

    /**
     * Camera Constructor, sets some initial variables based on screenSize.
     * @param world objects to display on canvas
     * @param screenSize size of screen used for calculation of x and y scale
     */
    public Camera(World world, Dimension screenSize) {
        this.world = world;
        this.cinematics = new Cinematics(this);
        this.cameraPosition = new Vector2(0, 0);
        this.zoom = 1.0f;
        setSize(screenSize);

        System.out.println("Created Camera.");
    }

    /**
     * Handle the drawing of a single instance.
     * also considers if the instance should be drawn at all
     * @param graphics graphics component to draw on/with
     * @param instance instance to be drawn
     */
    public void drawInstance(Graphics graphics, Instance instance) {
        // if instance isnt on screen skip render
        if (!instance.collide(cameraPosition, screenStuds)) {
            return;
        }

        // size of rect in pixels
        Dimension size = new Dimension(
            Math.round(instance.size.x * xTransform), 
            Math.round(instance.size.y * yTransform)
        );

        draw(
            graphics, localLocation(instance.position, size, instance.rotation), 
            size, instance.rotation, instance.color
        );
    }

    /**
     * Render gamescene by placing objects as they are in the world.
     * Intended to be implemented by the paint method of a JFrame acting as canvas
     * this implementation then passes its graphics object allowing to draw on it as we wish
     */
    public void render(Graphics graphics) {

        // draw all instances
        Instance[] instances = world.instances;
        for (int i = 0; i < instances.length; i++) {
            drawInstance(graphics, instances[i]);
        }

        // draw character
        drawInstance(graphics, world.playerCharacter);

        // note: not drawing start because it doesnt add value
        // draw finish
        drawInstance(graphics, world.finish);
    }

    /**
     * Draw a Oriented Bounding-Box on the graphics component.
     * @param graphics graphics component to draw on/with
     * @param localLocation location on screen in pixels, topleft is 0,0
     * @param size size of OBB
     * @param rotation rotation of OBB relative to positive x-axis CCW
     * @param color color of OBB
     */
    private void draw(
        Graphics graphics, Point localLocation, 
        Dimension size, float rotation, Color color
    ) {
        Graphics2D g2d = (Graphics2D) graphics;
        Rectangle rect2 = new Rectangle(0, 0, size.width, size.height);
        float rot = (float) Math.toRadians(rotation);

        // set correct color
        g2d.setColor(color);

        // transpose to local location and rotation
        g2d.translate(localLocation.x, localLocation.y);
        g2d.rotate(-rot);

        // render at location
        g2d.draw(rect2);
        g2d.fill(rect2);

        // transpose back to world location seeing graphics is re-used
        g2d.rotate(rot);
        g2d.translate(-localLocation.x, -localLocation.y);
    }

    /**
     * Convert world position in studs to local location in pixels relative to camera.
     * @param position world position in studs
     */
    private Point localLocation(Vector2 position, Dimension size, float rotation) {

        // Position has 0, 0 in bottom left corner, with y increasing as we go up
        // Position is referring to the center of an instance, whereas location is
        // the top left of an instance
        float rot = (float) Math.toRadians(rotation);
        float cos = (float) Math.cos(-rot);
        float sin = (float) Math.sin(-rot);

        Vector2 localPosition = position.sub(cameraPosition);
        return new Point(
            Math.round(
                localPosition.x * xTransform
                + halfScreenSize.width
                - cos * size.width / 2
                + sin * size.height / 2
            ),
            Math.round(
                - localPosition.y * yTransform 
                + halfScreenSize.height 
                - cos * size.height / 2
                - sin * size.width / 2
            )
        );
    }

    // Start custom getter/setters

    /**
     * Set position of camera in world.
     * @param cameraPosition position describing the center of the camera
     */
    public void setPosition(Vector2 cameraPosition) {
        this.cameraPosition = cameraPosition;
    }

    /**
     * Get position of camera in world.
     * @return position describing the center of the camera
     */
    public Vector2 getPosition() {
        return this.cameraPosition;
    }

    /**
     * Set new screenSize, compute x-y Scale and x-y transform values.
     * @param screenSize size of new screen
     */
    public void setSize(Dimension screenSize) {
        this.screenSize = screenSize;
        halfScreenSize = new Dimension(
            screenSize.width / 2, screenSize.height / 2
        );
        // TODO: change gameframe size based on this aswell

        reCache();
    }   

    /**
     * Set new camera zoom.
     * @param zoom scalar to zoom with, X < 1 zooming out, X > 1 zooming in.
     */
    public void setZoom(float zoom) {
        this.zoom = zoom;

        reCache();
    }

    /**
     * Compute cached values after changing screenSize or Zoom.
     */
    private void reCache() {
        // xScale and yScale seperate to account for other aspect ratios than 16:9
        // scale is based on whatever axis is the smallest relative to 16:9

        // TODO: consider what happens when recaching during render on different thread.

        float xScale; // inverted scale of x screenSize relative to fullHD 
        float yScale; // inverted scale of y screenSize relative to fullHD

        xScale =  ((float) screenSize.width / Constants.fullHD.width);
        yScale =  ((float) screenSize.height / Constants.fullHD.height);

        xScale = Math.min(xScale, yScale);
        yScale = Math.min(xScale, yScale);

        xTransform = pixelsPerStud * xScale * zoom;
        yTransform = pixelsPerStud * yScale * zoom;

        screenStuds = new Vector2(
            (float) (screenSize.width / xTransform), 
            (float) (screenSize.height / yTransform)
        );
    }

    // end of custom getter/setters

}
