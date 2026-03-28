package io.github.epitale.utils;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Preferences;
import java.util.ArrayList;
import java.util.List;

/**
 * Gestionnaire des paramètres de jeu
 * Sauvegarde et charge la résolution, le plein écran, le volume, etc
 * Les paramètres sont stockés dans un fichier sur le disque
 */
public class SettingsManager {

    private static SettingsManager instance;
    private final Preferences prefs;
    private final List<Runnable> volumeListeners = new ArrayList<>();

    private static final String PREF_NAME = "epitale_settings";
    private static final String KEY_WIDTH = "screen_width";
    private static final String KEY_HEIGHT = "screen_height";
    private static final String KEY_FULLSCREEN = "fullscreen";
    private static final String KEY_VOLUME = "volume";

    private static final int DEFAULT_WIDTH  = DisplayConstants.DEFAULT_WIDTH;
    private static final int DEFAULT_HEIGHT = DisplayConstants.DEFAULT_HEIGHT;
    private static final float DEFAULT_VOLUME = 0.8f;

    /**
     * Constructeur privé
     * Charge les préférences depuis le fichier
     */
    private SettingsManager() {
        prefs = Gdx.app.getPreferences(PREF_NAME);
    }

    /**
     * Récupère l'instance unique
     * Crée l'instance si elle n'existe pas
     * @return l'instance du manager
     */
    public static SettingsManager getInstance() {
        if (instance == null) {
            instance = new SettingsManager();
        }
        return instance;
    }

    /**
     * Sauvegarde une résolution en mode fenêtré
     * @param width largeur de la fenêtre
     * @param height hauteur de la fenêtre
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
     * Applique la résolution sauvegardée au démarrage
     * Soit en plein écran, soit en fenêtré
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
     * Sauvegarde le volume audio et notifie les listeners
     * @param volume le volume entre 0 et 1
     */
    public void saveVolume(float volume) {
        prefs.putFloat(KEY_VOLUME, volume);
        prefs.flush();
        for (Runnable listener : volumeListeners) {
            listener.run();
        }
    }

    /**
     * Ajoute un listener appelé quand le volume change
     * @param listener le callback à appeler
     */
    public void addVolumeListener(Runnable listener) {
        volumeListeners.add(listener);
    }

    /**
     * Supprime un listener de changement de volume
     * @param listener le callback à supprimer
     */
    public void removeVolumeListener(Runnable listener) {
        volumeListeners.remove(listener);
    }

    /**
     * Récupère le volume sauvegardé
     * @return le volume entre 0 et 1
     */
    public float getVolume() {
        return prefs.getFloat(KEY_VOLUME, DEFAULT_VOLUME);
    }

    /**
     * Sauvegarde un nombre entier avec une clé donnée
     * Utilisé par InputManager pour sauvegarder les touches
     * @param key le nom de la clé
     * @param value la valeur à sauvegarder
     */
    public void saveInt(String key, int value) {
        prefs.putInteger(key, value);
        prefs.flush();
    }

    /**
     * Récupère un nombre entier sauvegardé
     * Si la clé n'existe pas, retourne la valeur par défaut
     * @param key le nom de la clé
     * @param defaultValue la valeur par défaut
     * @return la valeur sauvegardée ou la valeur par défaut
     */
    public int getInt(String key, int defaultValue) {
        return prefs.getInteger(key, defaultValue);
    }
}
