# SAT collision (Separating Axis Theorem)

We used the __SAT algorithm__ instead of the classic __AABB__ collision algorithm for two reasons:

1. SAT makes collison between rotated object possible.
2. This algorithms allows us to implement collision between polygons with more or less edges than 4.

We will explain the idea behind this algorithm and why SAT collision __works__:

SAT states that: If two convex objects do not collide, there exists an axis for which the projection of the objects will not collide.  
![alt text](image-3.png)  
If we take the line that is perpendicular to the dotted line, and project the shapes, we see that the projections do not overlap.  
![alt text](image-4.png)   
And that tells our program that the two objects are not colliding.

The axis we need to check are the normals of each of the shapes' edges. This is also another perk of using SAT, we can easily get the normal 
of the object that we are colliding with and can push our instance in that direction. This way we made collisions more realistic.

On the other hand, if the two objects are colliding, it means that, for all axis, the shapes' projections collide.  
![alt text](image-5.png)

The cool thing about this algorithm is also that it can easily be modified to be more efficient for certain shapes, as we did for rectangles.
SAT can also be used to check whether an object is inside another.

We will provide some test cases for polygons:

1. Not colliding:  

+ First polygon (a triangle):  
A(8, 10), B(18, 8), C(16, 18)

+ Second polygon (a pentagon):  
D(8, 16), E(4, 24), F(-2, 20), G(-2, 10), H(2, 8)


![alt text](image-1.png)  

2. Not colliding:  

+ First polygon (a trapezoid - 4 sides):  
A(0, 4), B(4, 0), C(9, 4), D(8, 8)

+ Second polygon (a heptagon - 7 sides):  
E(2, 8), F(6, 16), G(4, 24), H(-2, 26), I(-6, 22), J(-6, 16), K(-2, 10)

![alt text](image.png)  

3. Colliding:  

+ First polygon (pentagon):  
A(-5, 10), B(-10, 5), C(-5, 0), D(0, 2), E(2, 8)  

+ Second polygon (triangle):  
F(-2, 10), G(2, 2), H(6, 12)

![alt text](image-2.png)  
It is not possible to draw a line that separates the two shapes.
