package util;

import world.Instance;

/**
 * Shape class to help with SAT collision.
 * The position of a shape is the position of its first vertex.
 * vertices is an array of all vectors starting in the first vertex, 
 * going along all vertices in a given shape in the counter clockwise direction
 * assumed use with only rectangles
 */
public class Shape {

    static float halfPi = (float) Math.PI * 0.5f;
    static float treeHalfPi = (float) Math.PI * 1.5f;

    public Vector2 position;
    public Vector2[] vertices;

    /**Define a shape using a position and array of vertices. */
    Shape(Vector2 position, Vector2[] vertices) {
        this.position = position;
        this.vertices = vertices;
    }

    /**Derive a shape from an instance. */
    Shape(Instance instance) {
        // position is bottom left corner, so its center - rotated half size
        float rot = (float) Math.toRadians(instance.rotation);

        this.position = instance.position.sub(new Vector2(
            (float) Math.cos(rot) * instance.size.x / 2
            - (float) Math.sin(rot) * instance.size.y / 2,
            (float) Math.sin(rot) * instance.size.x / 2
             + (float) Math.cos(rot) * instance.size.y / 2
        ));

        this.vertices = new Vector2[] {
            new Vector2(
                (float) Math.cos(rot) * instance.size.x, 
                (float) Math.sin(rot) * instance.size.x
            ),
            new Vector2(
                (float) Math.cos(rot + halfPi) * instance.size.y,
                (float) Math.sin(rot + halfPi) * instance.size.y
            ),
            new Vector2(
                (float) Math.cos(rot + Math.PI) * instance.size.x,
                (float) Math.sin(rot + Math.PI) * instance.size.x
            ),
            new Vector2(
                (float) Math.cos(rot + treeHalfPi) * instance.size.y,
                (float) Math.sin(rot + treeHalfPi) * instance.size.y
            )
        };
    }
    
    /**
     * Convert a Shape into string representation for debugging purposes.
     */
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(position.toString()).append(" (");
        
        for (int i = 0; i < vertices.length; i++) {
            sb.append(vertices[i].toString());
            if (i < vertices.length - 1) {
                sb.append(", "); // add a comma if it's not the last vertex
            }
        }
        
        sb.append(")");
        return sb.toString(); // convert StringBuilder to String and return
    }
}