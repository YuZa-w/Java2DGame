package io.github.epitale.utils;

import com.badlogic.gdx.Input;
import java.util.EnumMap;

/**
 * gestionnaire des touches clavier
 * utilise un EnumMap pour centraliser les 5 actions du joueur
 */
public class InputManager {

    private static InputManager instance;
    private final SettingsManager settings;

    private static final EnumMap<PlayerAction, String> SETTING_KEYS  = new EnumMap<>(PlayerAction.class);
    private static final EnumMap<PlayerAction, Integer> DEFAULT_KEYS = new EnumMap<>(PlayerAction.class);

    static {
        SETTING_KEYS.put(PlayerAction.MOVE_UP,    "key_up");
        SETTING_KEYS.put(PlayerAction.MOVE_DOWN,  "key_down");
        SETTING_KEYS.put(PlayerAction.MOVE_LEFT,  "key_left");
        SETTING_KEYS.put(PlayerAction.MOVE_RIGHT, "key_right");
        SETTING_KEYS.put(PlayerAction.ACTION,     "key_action");

        DEFAULT_KEYS.put(PlayerAction.MOVE_UP,    Input.Keys.Z);
        DEFAULT_KEYS.put(PlayerAction.MOVE_DOWN,  Input.Keys.S);
        DEFAULT_KEYS.put(PlayerAction.MOVE_LEFT,  Input.Keys.Q);
        DEFAULT_KEYS.put(PlayerAction.MOVE_RIGHT, Input.Keys.D);
        DEFAULT_KEYS.put(PlayerAction.ACTION,     Input.Keys.E);
    }

    private InputManager() {
        this.settings = SettingsManager.getInstance();
    }

    public static InputManager getInstance() {
        if (instance == null) {
            instance = new InputManager();
        }
        return instance;
    }

    /**
     * retourne le code de touche associe a l action
     */
    public int getKey(PlayerAction action) {
        return settings.getInt(SETTING_KEYS.get(action), DEFAULT_KEYS.get(action));
    }

    /**
     * sauvegarde une nouvelle touche pour l action
     */
    public void setKey(PlayerAction action, int keyCode) {
        settings.saveInt(SETTING_KEYS.get(action), keyCode);
    }

    /**
     * convertit un code de touche en son nom lisible (gere AZERTY/QWERTY)
     */
    public String getKeyName(int keyCode) {
        switch (keyCode) {
            case Input.Keys.W: return "Z";
            case Input.Keys.A: return "Q";
            case Input.Keys.Z: return "W";
            case Input.Keys.Q: return "A";
            default: return Input.Keys.toString(keyCode);
        }
    }
}
