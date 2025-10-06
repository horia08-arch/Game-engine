package input;

import events.EventHandler;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

/**
 * Input is divided into clicky and sticky types.
 * clicky: keyPressed event is leading
 * sticky: keyPressed event until keyReleased event is leading
 */

public class KeyboardInput implements KeyListener {
    boolean downPressed = false;
    boolean leftPressed = false;
    boolean rightPressed = false;

    EventHandler eventHandler;

    public KeyboardInput(EventHandler eventHandler) {
        this.eventHandler = eventHandler;
    }

    public void keyTyped(KeyEvent e) {

    }

    /**
     * For now we expect only four commands from the user.
     * W - moving upwards
     * S - moving downwards
     * A - moving left
     * D - moving right
     */
    public void keyPressed(KeyEvent e) {
        int keyCode = e.getKeyCode();
        // for whatever reason keyPressed gives multiple events, even with a single keypress,
        // fixing this with a bounce/debounce solution

        if (!eventHandler.gameFrame.menu.isActive()) {
            if (keyCode == KeyEvent.VK_SPACE || keyCode == KeyEvent.VK_W 
                || keyCode == KeyEvent.VK_UP) {
                //clicky
                // jump event
                eventHandler.onJump();
                return;
            }
            
            if (!downPressed && (keyCode == KeyEvent.VK_S || keyCode == KeyEvent.VK_DOWN)) {
                //sticky
                // start down event
                downPressed = true;
                eventHandler.startDown();
                return;
            }

            if (!leftPressed && (keyCode == KeyEvent.VK_A || keyCode == KeyEvent.VK_LEFT)) {
                //sticky
                // start left event
                leftPressed = true;
                eventHandler.startLeft();
                return;
            }

            if (!rightPressed && (keyCode == KeyEvent.VK_D || keyCode == KeyEvent.VK_RIGHT)) {
                //sticky
                // start right event;
                rightPressed = true;
                eventHandler.startRight();
                return;
            }

            if (keyCode == KeyEvent.VK_M) {
                eventHandler.stopGame();
            }
        }

    }

    /**
     * Detect when left/right is unpressed for sticky behaviour.
     */
    public void keyReleased(KeyEvent e) {
        int keyCode = e.getKeyCode();

        if (!eventHandler.gameFrame.menu.isActive()) {
            if (keyCode == KeyEvent.VK_S || keyCode == KeyEvent.VK_DOWN) {
                //sticky
                // end down event
                downPressed = false;
                eventHandler.endDown();
                return;
            }

            if (keyCode == KeyEvent.VK_A || keyCode == KeyEvent.VK_LEFT) {
                //sticky
                // end left event
                leftPressed = false;
                eventHandler.endLeft();
                return;
            }

            if (keyCode == KeyEvent.VK_D || keyCode == KeyEvent.VK_RIGHT) {
                //sticky
                // end right event
                rightPressed = false;
                eventHandler.endRight();
                return;
            }
        }

    }
}
