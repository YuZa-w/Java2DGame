package io.github.epitale.screens.menu;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.graphics.Texture;
import io.github.epitale.utils.SettingsManager;

/**
 * Charge toutes les ressources du menu (images, musique)
 */
public class MenuAssets {

    private Texture logoTexture;
    private Texture buttonNewGameTexture;
    private Texture buttonLoadGameTexture;
    private Texture buttonOptionsTexture;
    private Texture buttonQuitTexture;
    private Music menuMusic;
    private final SettingsManager settings;

    public MenuAssets() {
        this.settings = SettingsManager.getInstance();
    }

    /**
     * Charge toutes les ressources depuis le dossier assets
     */
    public void load() {
        logoTexture = new Texture(Gdx.files.internal("images/logo_epitale.png"));
        buttonNewGameTexture = new Texture(Gdx.files.internal("images/button_newgame.png"));
        buttonLoadGameTexture = new Texture(Gdx.files.internal("images/button_continue.png"));
        buttonOptionsTexture = new Texture(Gdx.files.internal("images/button_options.png"));
        buttonQuitTexture = new Texture(Gdx.files.internal("images/button_quit.png"));
        menuMusic = Gdx.audio.newMusic(Gdx.files.internal("sounds/menu_theme.ogg"));
    }

    /**
     * Lance la musique du menu en boucle
     */
    public void playMusic() {
        menuMusic.setLooping(true);
        menuMusic.setVolume(settings.getVolume());
        menuMusic.play();
    }
    
    public void stopMusic() {
        menuMusic.stop();
    }

    public Texture getLogo() { return logoTexture; }
    public Texture getButtonNewGame() { return buttonNewGameTexture; }
    public Texture getButtonLoadGame() { return buttonLoadGameTexture; }
    public Texture getButtonOptions() { return buttonOptionsTexture; }
    public Texture getButtonQuit() { return buttonQuitTexture; }

    public void dispose() {
        logoTexture.dispose();
        buttonNewGameTexture.dispose();
        buttonLoadGameTexture.dispose();
        buttonOptionsTexture.dispose();
        buttonQuitTexture.dispose();
        menuMusic.dispose();
    }
}
