import events.EventHandler;
import input.KeyboardInput;
import input.MouseInput;
import levels.Dominos;
import render.Camera;
import render.GameFrame;
import util.Constants;
import world.Level;
import world.World;
/**
 * Upper class for the game in its entirety.
 * Entrypoint for single script architecture (contains the main function).
 */

public class Game {
    private volatile boolean paused;
    public volatile Thread gameThread;
    
    public World world;
    public Camera camera;
    public GameFrame gameFrame;
    public EventHandler eventHandler;

    /**
     * Game constructor, creates necessary containers and swing components. 
     * Creates all services.
     */
    public Game() {
        // NOTE: leave loading of objects in world etc to init, just create the services.
        paused = true;
        
        world = new World();
        camera = new Camera(world, Constants.HD); // default game size is HD now instead of fullHD
        gameFrame = new GameFrame(camera, Constants.HD); 
        eventHandler = new EventHandler(world, gameFrame);

        KeyboardInput keyboardInput = new KeyboardInput(eventHandler);
        MouseInput mouseInput = new MouseInput(eventHandler);

        gameFrame.addKeyboardInput(keyboardInput);
        gameFrame.addMouseInput(mouseInput);
        
        // create the necessary swing components

        System.out.println("Succesfully created game instance.");
    }

    /**
     * Start the gameloop.
     */
    public void start() {
        paused = false;
        gameThread = new Thread(new GameRunnable(this));
        gameThread.start();
        System.out.println("Running game.");
    }

    /**
     * Pause the gameloop without fully killing the game.
     */
    public void pause() {
        paused = true;
        gameThread = null;
        // GameThread's loop ends by setting paused to false
        // this causes the thread to stop on its own without using the deprecated Thread.stop()
        System.out.println("Paused game.");
    }

    /**
     * Load a new level.
     * Pauses the game for the starting animation
     * Plays the starting animation
     */
    public void loadLevel(Level level) {
        world.loadLevel(level);
        System.out.println(world.startTime);
        float animTime = 0;
        long lastFrame = System.nanoTime(); // Time of last frame
        long thisFrame; // Time of this frame
        float frameTime = 1.0f / (float) Constants.frameCap;

        // animation loop
        while (animTime < Constants.startAnimationTime) {
            thisFrame = System.nanoTime();
            float dt = (thisFrame - lastFrame) * 1e-9f;
            if (dt >= frameTime) { // capping framerate
                camera.cinematics.zoomAnimation(animTime);
                camera.cinematics.followTarget(world.playerCharacter, dt);
                // render game (canvas)
                // asking gameFrame to repaint will have 
                // swing magically invoke camera to render scene.
                gameFrame.repaint();
                animTime = 
                    Constants.startAnimationTime 
                    - (world.startTime - (System.nanoTime() * 1e-9f))
                ;
            }         
        }
    }

    /**
     * Initial setup of variables such as loading levels, setting lives etc.
     */
    public void init() {
        //set variables to an initial state.
        //some examples:
        //load levels
        //set level to level 1
        //load level 1
        //load character
        //set lives to 3
        // etc etc etc

        Level dominos = new Dominos();
        loadLevel(dominos);

        System.out.println("Succesfully initialised game.");
    }
    
    /**
     * Paused is only used to check if the game is paused or not, 
     * the thread no longer uses this to determine if it should be active.
     */
    public boolean isPaused() {
        return paused;
    }

    /**
     * Method that is called after constructing a game object.
     */
    public void runtime() {
        init();
        start();
    }
}
