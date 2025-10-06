package util;

import java.util.Locale;

/**
 * Vector2 class used for storing a pair of x and y value.
 */
public class Vector2 {
    public float x;
    public float y;

    /**
     * Constructor for a null Vector2.
     */
    public Vector2() {
        this.x = 0.0f;
        this.y = 0.0f;
    }

    /**
     * Default constructor for a Vector2.
     * @param x x value for Vector2
     * @param y y value for Vector2
     */
    public Vector2(float x, float y) {
        this.x = x;
        this.y = y;
    }

    

    public Vector2 normal() {
        return new Vector2(-this.y, this.x);
    }

    //TODO: be bummed out by java not supporting operator overloading.
    // Beginning of Operators.

    /**
     * Multiplication operator for a Vector and Float.
     * @param scalar scalar to multiply vector with
     */
    public Vector2 multiply(float scalar) {
        return new Vector2(scalar * this.x, scalar * this.y);
    }

    /**
     * Multiplication operator for a Vector and Vector.
     * More commonly referred to as the dot product
     * @param vector vector to compute dot product with
     * @return dot product
     */
    public float multiply(Vector2 vector) {
        return this.x * vector.x + this.y * vector.y;
    }

    /**
     * Dot product between two vectors.
     * @param vector vector to compute dot product with
     * @return dot product
     */
    public float dot(Vector2 vector) {
        return this.x * vector.x + this.y * vector.y;
    }

    /**
     * Compute magnitude of vector.
     * @return magnitude of vector
     */
    public float magnitude() {
        return (float) Math.sqrt(this.x * this.x + this.y * this.y);
    }

    /**
     * Compute unit vector equivalent of vector.
     * @return unit vector equivalent
     */
    public Vector2 unit() {
        return this.multiply(1 / this.magnitude());
    }

    /**
     * Addition operator for a Vector and Vector.
     * @param vector vector to compute sum with
     * @return sum of two vectors
     */
    public Vector2 add(Vector2 vector) {
        return new Vector2(this.x + vector.x, this.y + vector.y);
    }

    /**
     * Subtraction operator for a Vector and Vector.
     * @param vector vector to be subtracted
     * @return difference of two vectors
     */
    public Vector2 sub(Vector2 vector) {
        return new Vector2(this.x - vector.x, this.y - vector.y);
    }

    // End of Operators.

    public String toString() {
        return String.format(Locale.US, "(%1.2f, %2.2f)", this.x, this.y);
    }
}
