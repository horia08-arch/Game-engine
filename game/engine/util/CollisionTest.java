package util;

/**
 * Accompanies test cases provided in sat_documentation.md.
 * Executes all the described test cases to help demonstrate functionality.
 */
public class CollisionTest {

    public static void main(String[] args) {
        test1();
        test2();
        test3();
    }

    /**
     * Test Case 1: Not Colliding: Triangle, Pentagon.
     * Shape1 : First polygon (a triangle): A(8, 10), B(18, 8), C(16, 18)
     * Shape2 : Second polygon (a pentagon): D(8, 16), E(4, 24), F(-2, 20), G(-2, 10), H(2, 8)
     */
    public static void test1() {
        Vector2 a = new Vector2(8, 10);
        Vector2 b = new Vector2(18, 8);
        Vector2 c = new Vector2(16, 18);

        Vector2 d = new Vector2(8, 16);
        Vector2 e = new Vector2(4, 24);
        Vector2 f = new Vector2(-2, 20);
        Vector2 g = new Vector2(-2, 10);
        Vector2 h = new Vector2(2, 8);

        Shape triangle = new Shape(
            a, 
            new Vector2[]{
                b.sub(a),
                c.sub(b),
                a.sub(c)
            }
        );

        Shape pentagon = new Shape(
            d, 
            new Vector2[]{
                e.sub(d),
                f.sub(e),
                g.sub(f),
                h.sub(g),
                d.sub(h)
            }
        );
        
        System.out.println("Test Case 1: Not Colliding: Triangle, Pentagon");
        System.out.println("First polygon (a triangle): " + triangle.toString());
        System.out.println("Second polygon (a pentagon): " + pentagon.toString());
        System.out.println("Collision: " + Collision.collideSAT(triangle, pentagon));
    }

    /**
     * Test Case 3: Not Colliding: Trapezoid, Heptagon.
     * Shape1 : First polygon (trapezoid): A(0, 4), B(4, 0), C(9, 4), D(8, 8)
     * Shape2 : Second polygon (heptagon): 
     * E(2, 8), F(6, 16), G(4, 24), H(-2, 26), I(-6, 22), J(-6, 16), K(-2, 10)
     */
    public static void test2() {
        Vector2 a = new Vector2(0, 4);
        Vector2 b = new Vector2(4, 0);
        Vector2 c = new Vector2(9, 4);
        Vector2 d = new Vector2(8, 8);

        Vector2 e = new Vector2(2, 8);
        Vector2 f = new Vector2(6, 16);
        Vector2 g = new Vector2(4, 24);
        Vector2 h = new Vector2(-2, 26);
        Vector2 i = new Vector2(-6, 22);
        Vector2 j = new Vector2(-6, 16);
        Vector2 k = new Vector2(-2, 10);

        Shape trapezoid = new Shape(
            a, 
            new Vector2[]{
                b.sub(a),
                c.sub(b),
                d.sub(c),
                a.sub(d),
            }
        );

        Shape heptagon = new Shape(
            f, 
            new Vector2[]{
                f.sub(e),
                g.sub(f),
                h.sub(g),
                i.sub(h),
                j.sub(i),
                k.sub(j),
                e.sub(k)
            }
        );
        
        System.out.println("Test Case 2: Not Colliding: Trapezoid, Heptagon");
        System.out.println("First polygon (a trapezoid): " + trapezoid.toString());
        System.out.println("Second polygon (an heptagon): " + heptagon.toString());
        System.out.println("Collision: " + Collision.collideSAT(trapezoid, heptagon));
    }

    /**
     * Test Case 3: Colliding: Pentagon, Triangle. 
     * Shape1 : First polygon (pentagon): A(-5, 10), B(-10, 5), C(-5, 0), D(0, 2), E(2, 8)
     * Shape2 : Second polygon (triangle): F(-2, 10), G(2, 2), H(6, 12)
     */
    public static void test3() {
        Vector2 a = new Vector2(-5, 10);
        Vector2 b = new Vector2(-10, 5);
        Vector2 c = new Vector2(-5, 0);
        Vector2 d = new Vector2(0, 2);
        Vector2 e = new Vector2(2, 8);

        Vector2 f = new Vector2(-2, 10);
        Vector2 g = new Vector2(2, 2);
        Vector2 h = new Vector2(6, 12);

        Shape pentagon = new Shape(
            a, 
            new Vector2[]{
                b.sub(a),
                c.sub(b),
                d.sub(c),
                e.sub(d),
                a.sub(e)
            }
        );

        Shape triangle = new Shape(
            f, 
            new Vector2[]{
                g.sub(f),
                h.sub(g),
                f.sub(h)
            }
        );
        
        System.out.println("Test Case 3: Colliding: Pentagon, Triangle.");
        System.out.println("First polygon (a pentagon): " + pentagon.toString());
        System.out.println("Second polygon (a triangle): " + triangle.toString());
        System.out.println("Collision: " + Collision.collideSAT(pentagon, triangle));
    }
}