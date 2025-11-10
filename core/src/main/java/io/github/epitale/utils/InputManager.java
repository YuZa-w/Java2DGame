package io.github.epitale.utils;

import com.badlogic.gdx.Input;

public class InputManager {

    private static InputManager instance;
    private final SettingsManager settings;

    private static final int DEFAULT_UP = Input.Keys.Z;
    private static final int DEFAULT_DOWN = Input.Keys.S;
    private static final int DEFAULT_LEFT = Input.Keys.Q;
    private static final int DEFAULT_RIGHT = Input.Keys.D;
    private static final int DEFAULT_ACTION = Input.Keys.E;

    private InputManager() {
        this.settings = SettingsManager.getInstance();
    }

    public static InputManager getInstance() {
        if (instance == null) {
            instance = new InputManager();
        }
        return instance;
    }

    public int getMoveUp() {
        return settings.getInt("key_up", DEFAULT_UP);
    }

    public int getMoveDown() {
        return settings.getInt("key_down", DEFAULT_DOWN);
    }

    public int getMoveLeft() {
        return settings.getInt("key_left", DEFAULT_LEFT);
    }

    public int getMoveRight() {
        return settings.getInt("key_right", DEFAULT_RIGHT);
    }

    public int getActionKey() {
        return settings.getInt("key_action", DEFAULT_ACTION);
    }

    public void setMoveUp(int keyCode) {
        settings.saveInt("key_up", keyCode);
    }

    public void setMoveDown(int keyCode) {
        settings.saveInt("key_down", keyCode);
    }

    public void setMoveLeft(int keyCode) {
        settings.saveInt("key_left", keyCode);
    }

    public void setMoveRight(int keyCode) {
        settings.saveInt("key_right", keyCode);
    }

    public void setActionKey(int keyCode) {
        settings.saveInt("key_action", keyCode);
    }

    public String getKeyName(int keyCode) {
        return Input.Keys.toString(keyCode);
    }
}
