package io.github.epitale.screens.menu;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import io.github.epitale.utils.SettingsManager;

/**
 * Gère toutes les ressources du menu (images, sons, animations)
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

    private Texture character1Sheet;
    private Texture character2Sheet;
    private Animation<TextureRegion> character1Animation;
    private Animation<TextureRegion> character2Animation;
    private float stateTime;

    /**
     * Constructeur
     * Récupère le SettingsManager pour gérer le volume
     */
    public MenuAssets() {
        this.settings = SettingsManager.getInstance();
    }

    /**
     * Charge toutes les ressources depuis les fichiers
     * Textures, musique et animations des personnages
     */
    public void load() {
        logoTexture = new Texture(Gdx.files.internal("images/logo_epitale.png"));
        buttonNewGameTexture = new Texture(Gdx.files.internal("images/button_newgame.png"));
        buttonLoadGameTexture = new Texture(Gdx.files.internal("images/button_continue.png"));
        buttonOptionsTexture = new Texture(Gdx.files.internal("images/button_options.png"));
        buttonQuitTexture = new Texture(Gdx.files.internal("images/button_quit.png"));
        cursorTexture = new Texture(Gdx.files.internal("images/curseur.png"));
        menuMusic = Gdx.audio.newMusic(Gdx.files.internal("sounds/menu_theme-V2.wav"));

        character1Sheet = new Texture(Gdx.files.internal("images/cochon_menuscreen.png"));
        character2Sheet = new Texture(Gdx.files.internal("images/cochon_menuscreen.png"));

        character1Sheet.setFilter(Texture.TextureFilter.Nearest, Texture.TextureFilter.Nearest);
        character2Sheet.setFilter(Texture.TextureFilter.Nearest, Texture.TextureFilter.Nearest);

        TextureRegion[][] tmp1 = TextureRegion.split(
            character1Sheet,
            character1Sheet.getWidth() / 4,
            character1Sheet.getHeight()
        );

        TextureRegion[][] tmp2 = TextureRegion.split(
            character2Sheet,
            character2Sheet.getWidth() / 4,
            character2Sheet.getHeight()
        );

        character1Animation = new Animation<>(0.25f, tmp1[0]);
        character2Animation = new Animation<>(0.25f, tmp2[0]);

        stateTime = 0f;
    }

    /**
     * Met à jour le temps des animations
     * @param delta le temps écoulé depuis la dernière frame
     */
    public void update(float delta) {
        stateTime += delta;
    }

    /**
     * Récupère la frame actuelle du premier personnage
     * @return la texture du personnage à afficher
     */
    public TextureRegion getCharacter1Frame() {
        return character1Animation.getKeyFrame(stateTime, true);
    }

    /**
     * Récupère la frame actuelle du deuxième personnage
     * @return la texture du personnage à afficher
     */
    public TextureRegion getCharacter2Frame() {
        return character2Animation.getKeyFrame(stateTime, true);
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
        character1Sheet.dispose();
        character2Sheet.dispose();
    }
}
