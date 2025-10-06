package world;

import java.awt.Color;
import util.Vector2;

/**
 * Character extends Instance with Animations, lives deaths and respawns.
 */
public class Character extends Instance {

    // Characters are Instances with Animations and lives
    // Characters have deaths and respawns

    public Vector2 movementUnits = new Vector2(0, 0);

    Character(Vector2 position, Vector2 size, Color color) {
        super(position, size, color);
    }
}
