package io.github.epitale.utils;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Preferences;

/**
 * Gestionnaire des paramètres de jeu
 * Sauvegarde et charge la résolution, le plein écran, le volume, etc
 * Les paramètres sont stockés dans un fichier sur le disque
 */
public class SettingsManager {

    private static SettingsManager instance;
    private final Preferences prefs;

    private static final String PREF_NAME = "epitale_settings";
    private static final String KEY_WIDTH = "screen_width";
    private static final String KEY_HEIGHT = "screen_height";
    private static final String KEY_FULLSCREEN = "fullscreen";
    private static final String KEY_VOLUME = "volume";

    private static final int DEFAULT_WIDTH = 1280;
    private static final int DEFAULT_HEIGHT = 720;
    private static final float DEFAULT_VOLUME = 0.8f;

    private SettingsManager() {
        prefs = Gdx.app.getPreferences(PREF_NAME);
    }

    /**
     * Récupère l'instance unique
     */
    public static SettingsManager getInstance() {
        if (instance == null) {
            instance = new SettingsManager();
        }
        return instance;
    }

    /**
     * Sauvegarde une résolution en mode fenêtré
     *
     * @param width Largeur de la fenêtre
     * @param height Hauteur de la fenêtre
     */
    public void saveWindowedResolution(int width, int height) {
        prefs.putInteger(KEY_WIDTH, width);
        prefs.putInteger(KEY_HEIGHT, height);
        prefs.putBoolean(KEY_FULLSCREEN, false);
        prefs.flush();
    }

    /**
     * Active le mode plein écran
     */
    public void saveFullscreen() {
        prefs.putBoolean(KEY_FULLSCREEN, true);
        prefs.flush();
    }

    /**
     * Applique la résolution sauvegardée
     * Appeler au démarrage du jeu
     */
    public void applyResolution() {
        boolean isFullscreen = prefs.getBoolean(KEY_FULLSCREEN, false);

        if (isFullscreen) {
            Gdx.graphics.setFullscreenMode(Gdx.graphics.getDisplayMode());
        } else {
            int width = prefs.getInteger(KEY_WIDTH, DEFAULT_WIDTH);
            int height = prefs.getInteger(KEY_HEIGHT, DEFAULT_HEIGHT);
            Gdx.graphics.setWindowedMode(width, height);
        }
    }

    /**
     * Sauvegarde le volume
     *
     * @param volume
     */
    public void saveVolume(float volume) {
        prefs.putFloat(KEY_VOLUME, volume);
        prefs.flush();
    }

    /**
     * @return Le volume sauvegardé
     */
    public float getVolume() {
        return prefs.getFloat(KEY_VOLUME, DEFAULT_VOLUME);
    }

    /**
     * Sauvegarde un nombre entier avec une clé donnée
     * Utiliser par InputManager pour sauvegarder les touches
     *
     * @param key
     * @param value
     */
    public void saveInt(String key, int value) {
        prefs.putInteger(key, value);
        prefs.flush();
    }

    /**
     * Récupère un nombre entier sauvegardé
     * Si la clé n'existe pas, retourne la valeur par défaut
     *
     * @param key
     * @param defaultValue
     * @return
     */
    public int getInt(String key, int defaultValue) {
        return prefs.getInteger(key, defaultValue);
    }
}
