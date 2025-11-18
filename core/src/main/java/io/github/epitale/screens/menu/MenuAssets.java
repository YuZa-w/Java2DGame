package io.github.epitale.screens.menu;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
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

    private Texture character1Sheet;
    private Texture character2Sheet;
    private Animation<TextureRegion> character1Animation;
    private Animation<TextureRegion> character2Animation;
    private float stateTime;

    private Texture cursorTexture;

    public Texture getCursor() {
        return cursorTexture;
    }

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
        menuMusic = Gdx.audio.newMusic(Gdx.files.internal("sounds/menu_theme-V2.wav"));
        cursorTexture = new Texture(Gdx.files.internal("images/curseur.png"));

        // Chargement des sprites des personnages
        character1Sheet = new Texture(Gdx.files.internal("images/cochon_menuscreen.png"));
        character2Sheet = new Texture(Gdx.files.internal("images/cochon_menuscreen.png"));

        character1Sheet.setFilter(Texture.TextureFilter.Nearest, Texture.TextureFilter.Nearest);
        character2Sheet.setFilter(Texture.TextureFilter.Nearest, Texture.TextureFilter.Nearest);

        // Suppose qu'il y a 4 frames horizontalement
        TextureRegion[][] tmp1 = TextureRegion.split(character1Sheet, character1Sheet.getWidth() / 4, character1Sheet.getHeight());
        TextureRegion[][] tmp2 = TextureRegion.split(character2Sheet, character2Sheet.getWidth() / 4, character2Sheet.getHeight());

        // Animation à 4 frames
        character1Animation = new Animation<>(0.25f, tmp1[0]);
        character2Animation = new Animation<>(0.25f, tmp2[0]);

        stateTime = 0f;
    }

    public void update(float delta) {
        stateTime += delta;
    }

    public TextureRegion getCharacter1Frame() {
        return character1Animation.getKeyFrame(stateTime, true);
    }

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
        cursorTexture.dispose();
        character1Sheet.dispose();
        character2Sheet.dispose();
    }
}
