package io.github.epitale.utils;

import com.badlogic.gdx.Input;

/**
 * Gestionnaire des touches du clavier
 * Permet de changer les touches (haut, bas, gauche, droite, action)
 * Les touches sont sauvegardées pour être conservées entre les sessions
 */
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

    /**
     * Récupère l'instance unique de InputManager
     * @return
     */
    public static InputManager getInstance() {
        if (instance == null) {
            instance = new InputManager();
        }
        return instance;
    }

    /**
     * @return la touche pour aller en haut
     */
    public int getMoveUp() {
        return settings.getInt("key_up", DEFAULT_UP);
    }

    /**
     * @return la touche pour aller en bas
     */
    public int getMoveDown() {
        return settings.getInt("key_down", DEFAULT_DOWN);
    }

    /**
     * @return la touche pour aller à gauche
     */
    public int getMoveLeft() {
        return settings.getInt("key_left", DEFAULT_LEFT);
    }

    /**
     * @return la touche pour aller à droite
     */
    public int getMoveRight() {
        return settings.getInt("key_right", DEFAULT_RIGHT);
    }

    /**
     * @return la touche pour une action
     */
    public int getActionKey() {
        return settings.getInt("key_action", DEFAULT_ACTION);
    }

    /**
     * Change la touche pour aller en haut
     * @param keyCode le code de la nouvelle touche
     */
    public void setMoveUp(int keyCode) {
        settings.saveInt("key_up", keyCode);
    }

    /**
     * Change la touche pour aller en bas
     * @param keyCode
     */
    public void setMoveDown(int keyCode) {
        settings.saveInt("key_down", keyCode);
    }

    /**
     * Change la touche pour aller à gauche
     * @param keyCode
     */
    public void setMoveLeft(int keyCode) {
        settings.saveInt("key_left", keyCode);
    }

    /**
     * Change la touche pour aller à droite
     * @param keyCode
     */
    public void setMoveRight(int keyCode) {
        settings.saveInt("key_right", keyCode);
    }

    /**
     * Change la touche d'action
     * @param keyCode
     */
    public void setActionKey(int keyCode) {
        settings.saveInt("key_action", keyCode);
    }

    /**
     * Converti un code de touche en son
     * @param keyCode Le code de la touche
     * @return Le nom de la touche
     */
    public String getKeyName(int keyCode) {
        return Input.Keys.toString(keyCode);
    }
}
