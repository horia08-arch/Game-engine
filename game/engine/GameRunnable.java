import levels.Dominos;
import physics.Physics;
import render.Camera;
import util.Constants;
import world.Character;

/**
 * GameRunnable.
 * Intended to offer a new game loop as a runnable.
 * At once there should be at most a single thread with a game loop running.
 * The game can be paused at will by not having any thread with the game loop running.
 * A gameloop thread will halt itself when game.paused = true
 * Game handles the creation and pausing of threads.
 */
public class GameRunnable implements Runnable {
    Game game;
    float fps;

    GameRunnable(Game game) {
        this.game = game;
    }

    private void gameLoop(float dt) {

        Character playerCharacter = game.world.playerCharacter;
        Camera camera = game.camera;

        // do physics
        // NOTE: currently only doing physics and collision on player character

        Physics.processPhysics(
            playerCharacter, 
            game.world.instances, 
            dt
        );

        // check win/loss condition
        // TODO: actually check win condition
        // reset character if they fell of the map or something.
        if (playerCharacter.collide(game.world.finish)) {
            // VERY TEMPORARY TEST !
            System.out.println("Level completed!");
            game.pause(); // will interrupt self after current gameLoop finishes
            game.loadLevel(new Dominos());
            game.start(); // start a new gamethread after the animation finishes in loadLevel
        }

        // track character with camera
        camera.cinematics.followTarget(playerCharacter, dt);

        // update information available to HUD
        game.gameFrame.updateHUD(
            game.world.levelName,
            fps, 
            camera.getPosition(), 
            playerCharacter.position,
            playerCharacter.velocity,
            playerCharacter.movementUnits
        );

        // render game (canvas)
        // asking gameFrame to repaint will have swing magically invoke camera to render scene.
        game.gameFrame.repaint(); 
    }

    /**
     * Whenever a GameThread is created we create a loop that will break once game is paused.
     * It follows that a new thread needs to be created after unpausing (starting)
     */
    @Override
    public void run() {
        long lastFrame = System.nanoTime(); // Time of last frame
        long thisFrame; // Time of this frame
        float frameTime = 1.0f / (float) Constants.frameCap;

        // contain gameLoop
        while (game.gameThread == Thread.currentThread()) {
            thisFrame = System.nanoTime();
            float dt = (thisFrame - lastFrame) * 1e-9f;
            if (dt >= frameTime) { // capping framerate
                fps = 1 / dt;
                gameLoop(dt);
                lastFrame = thisFrame;
            } else {
                // sleep until next frame
                try {
                    Thread.sleep((long) (frameTime - dt) * 1000);
                } catch (InterruptedException e) {
                    // Thread has been interrupted during sleep
                    // Restore interrupted status and handle interrupt
                    Thread.currentThread().interrupt();
                    
                }     
            }
        }

        System.out.println("end of thread");

        // game is paused, this thread ends here.
    }
}
