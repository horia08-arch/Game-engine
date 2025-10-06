package events;

import physics.Movement;
import render.GameFrame;
import util.Vector2;
import world.World;

/**
 * Custom handling for game events.
 * Mainly used for processing user input for now.
 */
public class EventHandler {

    private World world;
    public GameFrame gameFrame;
    public boolean gameStarted = false;

    /**
     * Constructor of the EventHandler class.
     * We need to pass the game frame in order for the menu to work.
     */
    public EventHandler(World world, GameFrame gameFrame) {
        this.world = world;
        this.gameFrame = gameFrame;

    }

    // key Presses/Releases consciously only add/remove 1.0f 
    // enabling the behaviour where pressing opposite direction
    // cancels movement until any of the two simultaneously pressed keys is released again,
    // after which movement continues as expected.

    // min and max functions are added to this to ensure no unexpected behaviour 
    // with unfocusing the screen before pressing/releasing (missing keyRelease event) 
    // causing extreme values

    /**
     * Event invoked when player jumps.
     */
    public void onJump() {
        if (world.playerCharacter.grounded) {
            world.playerCharacter.velocity = Movement.calcJump(world.playerCharacter);
            world.playerCharacter.grounded = false;
        } else {
            world.playerCharacter.movementUnits.y = 1;
        }
    }

    /**
     * Event invoked on keyPress down.
     */
    public void startDown() {
        world.playerCharacter.movementUnits = new Vector2(
            world.playerCharacter.movementUnits.x,
            -1.0f
        );
    }

    /**
     * Event invoked on keyRelease down.
     */
    public void endDown() {
        world.playerCharacter.movementUnits = new Vector2(
            world.playerCharacter.movementUnits.x,
            Math.max(0, world.playerCharacter.movementUnits.y)
        );
    }

    /**
     * Event invoked on keyPress left.
     */
    public void startLeft() {
        world.playerCharacter.movementUnits = new Vector2(
            Math.max(world.playerCharacter.movementUnits.x - 1.0f, -1.0f),
            world.playerCharacter.movementUnits.y
        );
    }

    /**
     * Event invoked on keyRelease left.
     */
    public void endLeft() {
        world.playerCharacter.movementUnits = new Vector2(
            Math.max(world.playerCharacter.movementUnits.x + 1.0f, 0.0f),
            world.playerCharacter.movementUnits.y
        );
    }

    /**
     * Event invoked on keyPress right.
     */
    public void startRight() {
        world.playerCharacter.movementUnits = new Vector2(
            Math.min(world.playerCharacter.movementUnits.x + 1.0f, 1.0f),
            world.playerCharacter.movementUnits.y
        );
    }

    /**
     * Event invoked on keyRelease right.
     */
    public void endRight() {
        world.playerCharacter.movementUnits = new Vector2(
            Math.min(world.playerCharacter.movementUnits.x - 1.0f, 0.0f),
            world.playerCharacter.movementUnits.y
        );
    }

    public void startGame() {
        gameFrame.menu.active = false;
        gameStarted = true;
        gameFrame.menu.instructionsPanel.setVisible(false);
    }

    public void exitGame() {
        System.exit(0);
    }

    public void stopGame() {
        gameFrame.menu.active = true;
    }

    public void toggleInstructions() {
        gameFrame.menu.instructionsPanel.setVisible(!gameFrame.menu.instructionsPanel.isVisible());
    }
}
