package util;

import java.awt.Color;
import world.Instance;

/**Quickly testing shape generation. */
public class ShapeTest {
    public static void main(String[] args) {
        Instance instance1 = new Instance(new Vector2(0, 4), new Vector2(2, 2), 0, (Color) null);
        Instance instance2 = new Instance(new Vector2(0.5f, 4), new Vector2(2, 2), 0, (Color) null);
        Instance instance3 = new Instance(new Vector2(5.5f, 4), new Vector2(2, 2), 0, (Color) null);
        Instance instance4 = new Instance(
            new Vector2(1, 6), new Vector2(2.2f, 2.2f), 0, (Color) null
        );
        Instance rotInstance = new Instance(
            new Vector2(3, 4), new Vector2(2.8284f, 2.8284f), 45, (Color) null
        );
        Instance rotInstance2 = new Instance(
            new Vector2(0, 0), new Vector2(1, 2), 60, (Color) null
        );

        System.out.println(new Shape(instance1));
        System.out.println(new Shape(instance2));
        System.out.println(new Shape(instance3));
        System.out.println(new Shape(instance4));
        System.out.println(new Shape(rotInstance));
        System.out.println(new Shape(rotInstance2));

        System.out.println(Collision.optimisedSAT(instance1, rotInstance));
        System.out.println(Collision.optimisedSAT(instance2, rotInstance));
        System.out.println(Collision.optimisedSAT(instance3, rotInstance));
        System.out.println(Collision.optimisedSAT(instance4, rotInstance));

        System.out.println(Collision.getMTV(instance2, rotInstance));
        System.out.println(Collision.getMTV(instance3, rotInstance));
        System.out.println(Collision.getMTV(instance4, rotInstance));
    }
}
