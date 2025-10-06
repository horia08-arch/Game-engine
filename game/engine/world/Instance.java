package world;

import java.awt.Color;
import java.awt.image.BufferedImage;
import util.Collision;
import util.Vector2;

/**
 * Stores relevant data for an instance living in the World.
 * x, y position defined as 0,0 being bottom left corner of world.
 * x, y position refers to the center of instance, around which a rectangular hitbox is centered.
 * TODO: improve documentation for Instance seeings its very center to our game design.
 */
public class Instance {
    public String name;
    public Vector2 position;
    public Vector2 size;
    public float rotation;
    public Vector2 velocity;
    public boolean anchored;
    public boolean grounded;
    public Color color;
    public BufferedImage image;

    /**
     * Create an unnamed Instance.
     * @param position initial position for Instance.
     * @param size size of Instance's rectangular hitbox.
     */
    public Instance(Vector2 position, Vector2 size, Color color) {
        this("unnamed", position, size, 0, color, null);
    }

    /**
     * Create an unnamed Instance with rotation.
     * @param position initial position for Instance.
     * @param size size of Instance's rectangular hitbox.
     */
    public Instance(Vector2 position, Vector2 size, float rotation, Color color) {
        this("unnamed", position, size, rotation, color, null);
    }

    /**
     * Create an unnamed Instance.
     * @param position initial position for Instance.
     * @param size size of Instance's rectangular hitbox.
     */
    public Instance(Vector2 position, Vector2 size, BufferedImage image) {
        this("unnamed", position, size, 0, null, image);
    }

    /**
     * Create a Instance.
     * @param name name of worldObject.
     * @param position initial position for Instance.
     * @param size size of Instance's rectangular hitbox.
     */
    public Instance(
        String name, Vector2 position, 
        Vector2 size, float rotation, 
        Color color, BufferedImage image
    ) {
        this.name = name;
        this.position = position;
        this.size = size;
        this.rotation = rotation;
        this.velocity = new Vector2();
        this.anchored = false;
        this.grounded = true;
        this.color = color;
        this.image = image;
    }

    /**
     * Compute for collision between self and a given instance.
     * @param instance object to check collision with self
     * @return true if self and instance collide
     */
    public boolean collide(Instance instance) {
        //NOTE: self cannot be empty TODO: evaluate if we should test for this.
        return Collision.collideAABB(this.position, this.size, instance.position, instance.size);
    }

    /**
     * Compute for collision between self and a specified area.
     * @param position center of specified area
     * @param size size of specified area
     * @return true if self and area collide
     */
    public boolean collide(Vector2 position, Vector2 size) {
        return Collision.collideAABB(this.position, this.size, position, size);
    }

    /**
     * Create an exact copy of an Instance.
     */
    public Instance clone() {
        // TODO: improve clone functionality to copy over ALL data.
        return new Instance(position, size, (Color) null);
    }
}
