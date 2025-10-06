package util;

import world.Instance;

/**
 * Collision class using the SAT algorithm for collision. 
 * (Separating Axis Theorem).
 */

public class Collision {
    // A method to find the perpendicular vector to an edge.
    // TODO: MM: uhh idk why im not using normal whoops?
    public static Vector2 getNormal(Vector2 edge) {
        return new Vector2(-edge.y, edge.x);
    }

    /** 
     * Project the vertices of a rectangle onto an axis.
    */
    private static float[] projectShape(Shape shape, Vector2 axis) {
        Vector2 pos = shape.position;
        float min = axis.dot(pos);  // Dot product
        float max = min;

        // dont have to compute where last vertice ends seeing it will end in original pos again
        for (int i = 0; i < shape.vertices.length - 1; i++) {
            pos = pos.add(shape.vertices[i]);
            float projection = axis.dot(pos);  // Dot product
            if (projection < min) {
                min = projection;
            } else if (projection > max) {
                max = projection;
            }
        }

        return new float[]{min, max};
    }

    // Check if two projections overlap.
    private static boolean overlap(float[] proj1, float[] proj2) {
        return !(proj1[1] < proj2[0] || proj2[1] < proj1[0]);
    }

    private static float calculateOverlap(float[] proj1, float[] proj2) {
        return Math.min(proj1[1], proj2[1]) - Math.max(proj1[0], proj2[0]);
    }

    /**
     * AABB Collision for two defined areas.
     * Position is defined as the center of the area.
     * 2 objects do not collide if they only share single line.
     * i.e. [(0, 0), (1, 2)] and [(1, 0), (1, 2)] do not collide.
     * @param posA Position of area a
     * @param sizeA Size of area a
     * @param posB Position of area b
     * @param sizeB Size of area b
     * @return true if areas collide.
     */
    public static boolean collideAABB(Vector2 posA, Vector2 sizeA, Vector2 posB, Vector2 sizeB) {
        Vector2 halfsizeA = sizeA.multiply(0.5f);
        Vector2 halfsizeB = sizeB.multiply(0.5f);
        return (
            posA.x + halfsizeA.x > posB.x - halfsizeB.x // xMax A > xMin B
            && posA.x - halfsizeA.x < posB.x + halfsizeB.x // xMin A < xMax B
            && posA.y + halfsizeA.y > posB.y - halfsizeB.y // yMax A > yMin B
            && posA.y - halfsizeA.y < posB.y + halfsizeB.y // yMin A < yMax B
            );
    }

    /**
     * Get minimum translation vector for two instances.
     * Makes assumptions making this only applicable for two rectangles
     */
    public static Vector2 getMTV(Instance instanceA, Instance instanceB) {
        return getMTV(new Shape(instanceA), new Shape(instanceB));
    }

    /**
     * Get minimum translation vector for two shapes.
     * Makes assumptions making this only applicable for two rectangles
     */
    public static Vector2 getMTV(
        Shape shapeA,
        Shape shapeB
    ) {
        // making the assumption we only collide two rectangles
        // there are only two relevant axes for each rectangle
        Vector2 mtv = null;
        float minOverlap = 99999999;

        Vector2[] axes = new Vector2[] {
            shapeA.vertices[0].unit(),
            shapeA.vertices[1].unit(),
            shapeB.vertices[0].unit(),
            shapeB.vertices[1].unit()
        };

        for (int i = 0; i < axes.length; i++) {
            Vector2 axis = axes[i];
            float[] projection1 = projectShape(shapeA, axis);
            float[] projection2 = projectShape(shapeB, axis);

            float overlap = calculateOverlap(projection1, projection2);

            if (overlap <= 0) {
                return null;  // No overlap means there's a separating axis.
            }

            if (overlap < minOverlap) {
                // calc mimimum translation vector
                mtv = axis.multiply(calculateOverlap(projection1, projection2));

                // mtv needs to be the face normal of the face it is colliding with
                // again, assuming we only collide two rectangles
                if (
                    (shapeA.position.add(mtv)).sub(shapeB.position).magnitude() 
                    < shapeA.position.sub(shapeB.position).magnitude()
                ) {
                    mtv = mtv.multiply(-1);
                }

                minOverlap = overlap;
            }
        }

        // No separating axis found, so the rectangles are coliding.
        return mtv;
    }

    /**
     * SAT Collision for two instances.
     * Makes assumptions making this only applicable for two rectangles!
     */
    public static boolean optimisedSAT(Instance instanceA, Instance instanceB) {
        return optimisedSAT(new Shape(instanceA), new Shape(instanceB));
    }

    /**
     * SAT Collision for two shapes.
     * MAKING THE ASSUMPTION THAT WE WILL ONLY BE COLLIDING RECTANGLES!!
     * 2 shapes do not collide if they only share single line.
     * i.e. [(0, 0), ((1, 0), (0, 2), (-1, 0), (0, -2))] and 
     * [(1, 0), ((1, 0), (0, 2), (-1, 0), (0, -2))] do not collide.
     * @param shapeA shape object corresponding to first shape to collide
     * @param shapeB shape object corresponding to second shape to collide
     * @return true if the two shapes collide
     */
    public static boolean optimisedSAT(
        Shape shapeA,
        Shape shapeB
    ) {
        // making the assumption we only collide two rectangles
        // there are only two relevant axes for each rectangle
        Vector2[] axes = new Vector2[] {
            shapeA.vertices[0].unit(),
            shapeA.vertices[1].unit(),
            shapeB.vertices[0].unit(),
            shapeB.vertices[1].unit()
        };

        for (int i = 0; i < axes.length; i++) {
            Vector2 axis = axes[i];
            float[] projection1 = projectShape(shapeA, axis);
            float[] projection2 = projectShape(shapeB, axis);

            if (!overlap(projection1, projection2)) {
                return false;  // No overlap means there's a separating axis.
            }
        }

        // No separating axis found, so the rectangles are coliding.
        return true;
    }

    /**
     * Proper SAT Collision for two shapes, works for all convex polygons.
     * 2 shapes do not collide if they only share a single line.
     * i.e. [(0, 0), ((1, 0), (0, 2), (-1, 0), (0, -2))] and 
     * [(1, 0), ((1, 0), (0, 2), (-1, 0), (0, -2))] do not collide.
     * @param shapeA shape object corresponding to first shape to collide
     * @param shapeB shape object corresponding to second shape to collide
     * @return true if the two shapes collide
     */
    public static boolean collideSAT(
        Shape shapeA,
        Shape shapeB
    ) {

        Vector2[] axes = new Vector2[shapeA.vertices.length + shapeB.vertices.length];

        // add all vectors of A to axes to check
        for (int i = 0; i < shapeA.vertices.length; i++) {
            axes[i] = shapeA.vertices[i];
        }

        // add all vectors of B to axes to check
        for (int i = 0; i < shapeB.vertices.length; i++) {
            axes[shapeA.vertices.length + i] = shapeB.vertices[i];
        }

        for (int i = 0; i < axes.length; i++) {
            Vector2 axis = axes[i];
            float[] projection1 = projectShape(shapeA, axis);
            float[] projection2 = projectShape(shapeB, axis);

            if (!overlap(projection1, projection2)) {
                return false;  // No overlap means there's a separating axis.
            }
        }

        // No separating axis found, so the rectangles are coliding.
        return true;
    }
}
