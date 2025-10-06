package world;

import java.awt.Color;
import util.Constants;
import util.Vector2;

/**
 * World class containing all elements to be rendered.
 */
public class World {
    public String levelName;
    public Instance[] instances;
    public Character playerCharacter;
    public Instance start;
    public Instance finish;
    public float startTime;
    
    /**
     * Create a new world.
     * creation includes a new playerCharacter
     */
    public World() {
        instances = new Instance[0];
        playerCharacter = new Character(new Vector2(0, 1), new Vector2(1, 2), Color.darkGray);
    }

    /**
     * Load a level from a level file, will unload current level.
     */
    public void loadLevel(Level level) {
        levelName = level.name;
        instances = level.instances;
        finish = level.finish;
        start = level.start;

        playerCharacter.position = start.position;
        playerCharacter.velocity = new Vector2(0, 0);

        startTime = (System.nanoTime() * 1e-9f) + Constants.startAnimationTime;
        System.out.println("Succesfully loaded level: " + levelName + ".");
    }

    /**
     * Add an instance to the world.
     * @param instance instance to be added.
     */
    public void addInstance(Instance instance) {
        // copy old instances array, but make it 1 longer
        Instance[] oldInstances = instances;
        instances = new Instance[oldInstances.length + 1];
        
        for (int i = 0; i < oldInstances.length; i++) {
            instances[i] = oldInstances[i];
        }

        // add new instance to new copy of instances
        instances[oldInstances.length] = instance;
    }
}
