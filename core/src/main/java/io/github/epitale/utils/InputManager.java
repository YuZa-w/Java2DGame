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

    /**
     * Constructeur privé
     */
    private InputManager() {
        this.settings = SettingsManager.getInstance();
    }

    /**
     * Récupère l'instance unique de InputManager
     * @return l'instance unique
     */
    public static InputManager getInstance() {
        if (instance == null) {
            instance = new InputManager();
        }
        return instance;
    }

    /**
     * Récupère la touche pour aller en haut
     * @return le code de la touche
     */
    public int getMoveUp() {
        return settings.getInt("key_up", DEFAULT_UP);
    }

    /**
     * Récupère la touche pour aller en bas
     * @return le code de la touche
     */
    public int getMoveDown() {
        return settings.getInt("key_down", DEFAULT_DOWN);
    }

    /**
     * Récupère la touche pour aller à gauche
     * @return le code de la touche
     */
    public int getMoveLeft() {
        return settings.getInt("key_left", DEFAULT_LEFT);
    }

    /**
     * Récupère la touche pour aller à droite
     * @return le code de la touche
     */
    public int getMoveRight() {
        return settings.getInt("key_right", DEFAULT_RIGHT);
    }

    /**
     * Récupère la touche pour faire une action
     * @return le code de la touche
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
     * @param keyCode le code de la nouvelle touche
     */
    public void setMoveDown(int keyCode) {
        settings.saveInt("key_down", keyCode);
    }

    /**
     * Change la touche pour aller à gauche
     * @param keyCode le code de la nouvelle touche
     */
    public void setMoveLeft(int keyCode) {
        settings.saveInt("key_left", keyCode);
    }

    /**
     * Change la touche pour aller à droite
     * @param keyCode le code de la nouvelle touche
     */
    public void setMoveRight(int keyCode) {
        settings.saveInt("key_right", keyCode);
    }

    /**
     * Change la touche d'action
     * @param keyCode le code de la nouvelle touche
     */
    public void setActionKey(int keyCode) {
        settings.saveInt("key_action", keyCode);
    }

    /**
     * Convertit un code de touche en son nom lisible
     * Gère la conversion AZERTY/QWERTY pour l'affichage
     * @param keyCode le code de la touche
     * @return le nom de la touche en texte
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
