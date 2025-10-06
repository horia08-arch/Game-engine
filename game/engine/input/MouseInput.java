package input;

import events.EventHandler;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;

/**
 * Class for all mouse inputs.
 * Mouse input will probably be used for debug tooling?
 */
public class MouseInput implements MouseListener, MouseMotionListener {

    EventHandler eventHandler;

    /**
     * Lambda expression for the buttons idk what magic this is but it works.
     */
    public MouseInput(EventHandler eventHandler) {
        this.eventHandler = eventHandler; 
        eventHandler.gameFrame.menu.startButton.addActionListener(e -> eventHandler.startGame());
        eventHandler.gameFrame.menu.exitButton.addActionListener(e -> eventHandler.exitGame());
        eventHandler.gameFrame.menu.instructionButton.addActionListener(
            e -> eventHandler.toggleInstructions()
        );
    }

    @Override
    public void mouseClicked(MouseEvent e) {
    }

    @Override
    public void mousePressed(MouseEvent e) {
    }

    @Override
    public void mouseReleased(MouseEvent e) {
    }

    @Override
    public void mouseEntered(MouseEvent e) {
    }

    @Override
    public void mouseExited(MouseEvent e) {
    }

    @Override
    public void mouseDragged(MouseEvent e) {
    }

    @Override
    public void mouseMoved(MouseEvent e) {
    }    
}
