package io.github.epitale.screens.menu;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import io.github.epitale.utils.SettingsManager;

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

    public MenuAssets() {
        this.settings = SettingsManager.getInstance();
    }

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

    public void update(float delta) {
        stateTime += delta;
    }

    public TextureRegion getCharacter1Frame() {
        return character1Animation.getKeyFrame(stateTime, true);
    }

    public TextureRegion getCharacter2Frame() {
        return character2Animation.getKeyFrame(stateTime, true);
    }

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
    public Texture getCursor() { return cursorTexture; }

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
