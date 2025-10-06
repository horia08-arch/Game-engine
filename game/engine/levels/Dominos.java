package levels;

import java.awt.Color;
import util.Vector2;
import world.Instance;
import world.Level;

/**
 * Dominos level.
 * Intended to show off collision with rotated objects
 */
public class Dominos extends Level {
    static Instance start = new Instance(new Vector2(0, 1), new Vector2(1, 2), Color.CYAN);
    static Instance finish = new Instance(new Vector2(50, 4), new Vector2(1, 2), Color.GREEN);
    static Instance[] instances = new Instance[11];

    static {
        instances[0] = new Instance(new Vector2(25, -0.5f), new Vector2(60, 1), Color.GRAY);
        instances[0].name = "floor";
    
        // add dominos
        for (int i = 0; i < 10; i++) {
            float angle = (float) ((9 - i) * Math.PI / 18); 
            instances[1 + i] = new Instance(
                new Vector2(5 + i * 5, 1 - (float) (0.5 * Math.tan(angle) * Math.cos(angle))), 
                new Vector2(1.5f, 3), (9 - i) * 10, Color.red
            );
        }
    }

    public Dominos() {
        super("Dominos", instances, start, finish);
    }

}
