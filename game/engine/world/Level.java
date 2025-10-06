package world;

/**
 * Container describing everything a level has. 
 */
public class Level {
    public String name;
    public Instance[] instances;
    public Instance start;
    public Instance finish;

    /**
     * Construct a level from its components.
     */
    public Level(String name, Instance[] instances, Instance start, Instance finish) {
        this.name = name;
        this.instances = instances;
        this.start = start;
        this.finish = finish;
    }

    /**
     * Parse a file to construct a level object.
     */
    public Level(String fileName) {
        // parse a file to actually load a level
        // TODO: GET THIS TO WORK!!

        // do lots and lots of sanity checks!!!
    }
}
