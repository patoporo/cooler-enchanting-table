package patoporo.patoporo.cet.client.config;

import java.awt.*;

import static patoporo.patoporo.cet.client.config.ItemRotationMode.*;

public class DefaultConfig {
    public static Color                   glowingEffectColor            = new Color(158, 164, 255); // it
    public static boolean                 enchantedGlow                 = true; // item model - glowing
    public static boolean                 glowHaveColor                 = true; // item model - glowing
    public static boolean                 isPlayerModelWorkerActive     = true; // player model
    public static boolean                 isItemWorkerActive            = true; // item model
    public static boolean                 renderBookByDefault           = false; // general
    public static boolean                 renderBookAsModel             = true; // general
    public static boolean                 renderCurrency                = false;
    public static ItemRotationMode        itemRotationOption            = FOLLOW_CAMERA; // item model
    public static ItemRotationMode        playerModelRotationOption     = FOLLOW_CAMERA; // player model
}
