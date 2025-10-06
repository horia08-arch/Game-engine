package util;

import java.awt.Dimension;

// TODO: consider renaming constants to settings.

/**
 * Container for some constants used all throughout game.
 * Chose to place these in util seeing util can be requested by everything.
 */
public class Constants {

    // ---- CAMERA AND RENDER RELATED SETTINGS ----
    // time in seconds for the camera start animation to take
    public static float startAnimationTime = 0.5f;

    // amount of pixels in fullHD resolution, this is the intended game resolution.
    public static Dimension fullHD = new Dimension(1920, 1080);

    // amount of pixels HD resolution has, this is the default game resolution.
    public static Dimension HD = new Dimension(1280, 720); 

    // maximum fps after which thread will halt
    public static int frameCap = 300;


    // ---- MOVEMENT AND PLAYER RELATED SETTINGS ----

    // amount of seconds after which jump key was pressed jump will still be granted
    public static float jumpGrace = 0.1f;

    // amount of studs objects accelerate due to gravity per second
    public static float gravityAcc = -20;
    // percentage of original speeding after 1 second of decelerating.
    // deceleration can be invoked by both exceeding terminal speed, or releasing keys
    public static float drag = 0.1f;

    // minimum drag exists because else velocity will only ever approach terminal velocity.
    // drag is deceleration and thus negative
    public static float minDrag = -0.1f;

    // maximum angle before character is no longer considered grounded
    // angle in radians
    public static float maxGrounded = (float) (5 * Math.PI / 12); // 75 degrees

    // note: when a player decelerates in the X axis drag is applied
    // amount of studs player can accelerate in the X axis per second
    public static float plrXAcc = 8;
    // player maximum movement induced velocity in X direction
    public static float plrXTerminal = 2;

    // velocity given to player when jumping
    public static float plrJumpVel = 15;
    // player maximum fall induced velocity in Y direction
    public static float plrYTerminal = 2;
    // player maximum fall when moving downwards
    public static float plrYBoost = 7;

}
