package physics;

import util.Constants;
import util.Vector2;
import world.Character;

/**
 * Handle all computations and processing regarding the Movement of characters.
 * Currently only processing the velocity of characters, all objects are stationary.
 * This can of course be changed simply later on if intentions change.
 */
public class Movement {

    /**
     * Process the movement of a character in a given timespan dt.
     * Character.movementUnits will be used to indicate intent of character movement.
     * Character.Velocity and Character.position will be updated accordingly.
     * @param character character to process movement for
     * @param dt delta time in seconds
     */
    public static void processMovement(Character character, float dt) {
        character.velocity = 
        Movement.calcMovement(character, dt);

        character.position = 
        character.position.add(
            character.velocity.multiply(dt)
        );

    }

    /**
     * Calculate resulting velocity after character movement over dt.
     * uses the constraints listed in Constants
     * @param character character to calculate new velocity for
     * @param dt delta time in seconds since last velocity update
     * @return vector describing new velocity of character.
     */
    public static Vector2 calcMovement(Character character, float dt) {

        Vector2 movementUnits = character.movementUnits;
        // * @param movementUnits vector describing intended movement of character, 
        // *        x = -1 for left, x = 1 for right, x = 0 for no sideways movement.
        // *        y = -1 for downwards, y = 0 for no upwards movement
        // *        y > 0 describing a jump was requested recently but couldnt been granted before
        // *        jumping is computed as an impulse instead of acceleration applied over time.
        // *        NOTE: IT FOLLOWS THAT y = 1 DOES NOT EXIST!!!

        // TODO: consider sanity checking on movementUnits?

        float xAcc = movementUnits.x * Constants.plrXAcc;
        float yAcc;

        if (character.movementUnits.y > 0) {
            character.movementUnits.y = Math.max(0,
                character.movementUnits.y - (1 / Constants.jumpGrace) *  dt
            );
        } 

        // if character is grounded or anchored do not apply gravitational acceleration
        if (character.grounded || character.anchored) {
            yAcc = 0;
            if (character.movementUnits.y > 0) {
                // satisfy jump request
                character.velocity = Movement.calcJump(character);
                character.movementUnits.y = 0;
            }
        } else {
            yAcc = Constants.gravityAcc;
        }

        float xTerminal;
        float yTerminal;

        // if current x velocity is not in direction of player movement
        // reduce xTerminal to 0 to add extra deceleration
        if (Math.signum(character.velocity.x) == Math.signum(movementUnits.x)) {
            xTerminal = Constants.plrXTerminal;
            
        } else {
            xTerminal = 0;
        }

        // if player moves downward on purpose y terminal is increased
        if (movementUnits.y >= 0) {
            yTerminal = Constants.plrYTerminal;
        } else {
            yTerminal = Constants.plrYBoost;
        }

        Vector2 acceleration = new Vector2(xAcc, yAcc);
        Vector2 terminal = new Vector2(xTerminal, yTerminal);

        return calcVelocity(character.velocity, acceleration, terminal, dt);
    }

    /**
     * Calculate new velocity given current velocity, acceleration and delta time.
     * drag is calculated based on old velocity, acceleration during dt does not influence this.
     * @param currentVelocity current velocity in studs per second
     * @param acceleration acceleration to add to velocity in studs per second^2
     * @param terminal terminal velocity as an absolute, if this is exceeded drag will be added
     * @param dt interval in seconds
     * @return new velocity after acceleration and drag applied after dt
     */
    public static Vector2 calcVelocity(
        Vector2 currentVelocity, Vector2 acceleration, Vector2 terminal, float dt
    ) {
        acceleration = new Vector2(acceleration.x, acceleration.y);
        terminal = new Vector2(Math.abs(terminal.x), Math.abs(terminal.y)); // sanity

        // apply any required drag based on original velocity, scale acceleration with dt
        // clamp acceleration between positive and negative accMax seeing direction is unknown
        acceleration = new Vector2(
            acceleration.x * dt + calcDrag(currentVelocity.x, terminal.x, dt), 
            acceleration.y * dt + calcDrag(currentVelocity.y, terminal.y, dt)
        );

        // restore sign
        acceleration = new Vector2(
            acceleration.x,
            acceleration.y
        );

        Vector2 velocity = currentVelocity.add(acceleration);

        return velocity;
    }

    /**
     * Calculate the deceleration due to drag on a given axis during timeframe dt.
     * drag only exists when passing terminal velocity
     * i.e. if velocity is less than terminal there is no drag
     * Uses Constants.drag to determine how much drag to apply
     * drag is always in the opposite direction and can only decelerate
     * @param velocity velocity along axis in studs
     * @param terminal terminal velocity along axis as an absolute in studs
     * @param dt delta time in seconds
     * @return deceleration due to drag along axis over timeframe dt
     */
    public static float calcDrag(float velocity, float terminal, float dt) {
        float sign = Math.signum(velocity);
        velocity = Math.abs(velocity);
        terminal = Math.abs(terminal); // terminal should already be an absolute.. but okay

        // drag is a decelerating force so will calculate with negative numbers
        // will orient drag in the correct direction after calculations

        // if velocity is less than terminal there is no drag
        float maxDrag = Math.min(terminal - velocity, 0);
        // minDrag is a constant

        // drag can only decelerate
        float drag = Math.min(
            (terminal - velocity) * (1.0f - (float) Math.pow(Constants.drag, dt)), 
            0
            );

        // direction of drag is opposite of velocity
        return sign * Math.max(maxDrag, Math.min(drag, Constants.minDrag * dt));
    }

    /**
     * Calculate resulting velocity after character jump action.
     * uses Constants.plrJumpVel for character jump power.
     * @param character character to compute jump for
     * @return velocity of character after jump action
     */
    public static Vector2 calcJump(Character character) {
        return addImpulse(character.velocity, new Vector2(0, Constants.plrJumpVel));
    }

    /**
     * Add an impulse to instantly increase velocity.
     * @param currentVelocity current velocity in studs per second
     * @param impulseVelocity added impulse in studs per second
     * @return sum of the two vectors
     */
    public static Vector2 addImpulse(Vector2 currentVelocity, Vector2 impulseVelocity) {
        return currentVelocity.add(impulseVelocity);
    }
}
