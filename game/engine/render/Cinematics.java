package render;

import util.Constants;
import util.Vector2;
import world.Instance;

/**
 * Handles the movement and animation of a camera.
 * The camera position follows a target (often the character) 
 * the camera is not fixed on the instance but smoothly follows it instead.
 * Whenever a level starts the level starts with a camera zoom animation
 * both features are handled by Cinematics.
 */
public class Cinematics {
    private Camera camera;

    public Cinematics(Camera camera) {
        this.camera = camera;
    }

    /**
     * Make the camera follow a target.
     * The camera follows a target, the speed at which this happens is
     * based on the distance between the camera and target
     * @param target target to follow with the camera.
     * @param dt delta time in seconds
     */
    public void followTarget(Instance target, float dt) {
        Vector2 cameraPosition = camera.getPosition();
        Vector2 cameraDelta = target.position.add(cameraPosition.multiply(-1));

        camera.setPosition(cameraPosition.add(
            cameraDelta.multiply(1 - (float) Math.pow(0.7, Math.sqrt(dt)))
        ));
    }

    /**
     * Animate the camera zoom for when a level starts.
     * @param animTime time that has passed during the animation
     */
    public void zoomAnimation(float animTime) {
        float t = Math.min(animTime / Constants.startAnimationTime, 1); // t scaled to [0, 1]
        float zoom = 0.2f + 0.8f * (float) Math.sin(0.5 * t * Math.PI);
        camera.setZoom(zoom);
    }
}
