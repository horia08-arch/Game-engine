package physics;

import util.Collision;
import util.Constants;
import util.Vector2;
import world.Character;
import world.Instance;

/**
 * Compute all physics for the world.
 * Currently only computing physics for characters not objects,
 * this can simply be changed later on if intentions change.
 */
public class Physics {
    
    /**
     * Process physics for a single character.
     * @param character character to process physics for
     * @param instances instances to collide character with
     * @param dt timeframe to move character over
     */
    public static void processPhysics(Character character, Instance[] instances, float dt) {

        // move character
        Movement.processMovement(character, dt);

        // will be set to true again before player velocity is calculated if grounded (colliding).
        character.grounded = false;

        // check character collisions
        for (int i = 0; i < instances.length; i++) {
            Instance instance = instances[i];

            Vector2 mtv = Collision.getMTV(character, instance);

            if (mtv != null) {
                // mtv being null means there is a seperating axis

                // project velocity on mtv
                // get perpendicular (normal) unit vector to MTV
                Vector2 perp = (mtv.normal()).unit();
                
                character.velocity = perp.multiply(
                    character.velocity.dot(perp) 
                );
                
                // uncollide position aswell
                character.position = 
                character.position.add(mtv);

                // consider angle between MTV and x-axis to determine if character is grounded
                float angle = (float) Math.acos(new Vector2(1, 0).dot(perp));
                final float epsilon = 0.02f; // added epsilon after weird floatng point behaviour
                // angle must be between 0 and maxGrounded or between PI and PI - maxGrounded 
                character.grounded = 
                    character.grounded
                    || (angle >= -epsilon  && angle <= Constants.maxGrounded + epsilon)
                    || (angle >= Math.PI - Constants.maxGrounded - epsilon 
                    && angle <= Math.PI + epsilon);
            }
        }
    }
    
}
