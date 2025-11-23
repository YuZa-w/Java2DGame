package io.github.epitale.screens.menu;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.graphics.Texture;
import io.github.epitale.utils.SettingsManager;

/**
 * Gère toutes les ressources du menu (images, sons)
 */
public class MenuAssets {

    private Texture logoTexture;
    private Texture buttonNewGameTexture;
    private Texture buttonLoadGameTexture;
    private Texture buttonOptionsTexture;
    private Texture buttonQuitTexture;
    private Texture cursorTexture;
    private Music menuMusic;
    private final SettingsManager settings;

    /**
     * Constructeur
     * Récupère le SettingsManager pour gérer le volume
     */
    public MenuAssets() {
        this.settings = SettingsManager.getInstance();
    }

    /**
     * Charge toutes les ressources depuis les fichiers
     */
    public void load() {
        logoTexture = new Texture(Gdx.files.internal("images/logo_epitale.png"));
        buttonNewGameTexture = new Texture(Gdx.files.internal("images/button_newgame.png"));
        buttonLoadGameTexture = new Texture(Gdx.files.internal("images/button_continue.png"));
        buttonOptionsTexture = new Texture(Gdx.files.internal("images/button_options.png"));
        buttonQuitTexture = new Texture(Gdx.files.internal("images/button_quit.png"));
        cursorTexture = new Texture(Gdx.files.internal("images/cursor.png"));
        menuMusic = Gdx.audio.newMusic(Gdx.files.internal("sounds/menu_theme-V2.wav"));
    }

    /**
     * Lance la musique du menu en boucle
     */
    public void playMusic() {
        menuMusic.setLooping(true);
        menuMusic.setVolume(settings.getVolume());
        menuMusic.play();
    }

    /**
     * Arrête la musique du menu
     */
    public void stopMusic() {
        menuMusic.stop();
    }

    /** Retourne la texture du logo */
    public Texture getLogo() { return logoTexture; }

    /** Retourne la texture du bouton nouvelle partie */
    public Texture getButtonNewGame() { return buttonNewGameTexture; }

    /** Retourne la texture du bouton charger */
    public Texture getButtonLoadGame() { return buttonLoadGameTexture; }

    /** Retourne la texture du bouton options */
    public Texture getButtonOptions() { return buttonOptionsTexture; }

    /** Retourne la texture du bouton quitter */
    public Texture getButtonQuit() { return buttonQuitTexture; }

    /** Retourne la texture du curseur */
    public Texture getCursor() { return cursorTexture; }

    /**
     * Libère toutes les ressources de la mémoire
     */
    public void dispose() {
        logoTexture.dispose();
        buttonNewGameTexture.dispose();
        buttonLoadGameTexture.dispose();
        buttonOptionsTexture.dispose();
        buttonQuitTexture.dispose();
        cursorTexture.dispose();
        menuMusic.dispose();
    }
}
