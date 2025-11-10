package io.github.epitale.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import io.github.epitale.Main;

/**
 * Écran du menu principal style Undertale
 * - Fond noir
 * - 3 boutons avec effet d'agrandissement au survol
 * - Musique de fond
 */
public class MenuScreen implements Screen {

    private final Main game;
    private Stage stage;
    private Music menuMusic;

    private Texture logoTexture;
    private Texture buttonNewGameTexture;
    private Texture buttonLoadGameTexture;
    private Texture buttonQuitTexture;

    public MenuScreen(Main game) {
        this.game = game;
    }

    @Override
    public void show() {
        stage = new Stage(new ScreenViewport());
        Gdx.input.setInputProcessor(stage);

        loadAssets();

        createUI();

        menuMusic.setLooping(true);
        menuMusic.setVolume(0.5f);
        menuMusic.play();
    }

    private void loadAssets() {
        logoTexture = new Texture(Gdx.files.internal("images/logo_epitale.png"));
        buttonNewGameTexture = new Texture(Gdx.files.internal("images/bouton_nouvelle_partie.png"));
        buttonLoadGameTexture = new Texture(Gdx.files.internal("images/bouton_continuer.png"));
        buttonQuitTexture = new Texture(Gdx.files.internal("images/bouton_quitter.png"));
        menuMusic = Gdx.audio.newMusic(Gdx.files.internal("sounds/menu_theme.mp3"));
    }

    /**
     * Crée tous les éléments du menu
     */
    private void createUI() {
        Table mainTable = new Table();
        mainTable.setFillParent(true);

        Image logo = new Image(logoTexture);
        mainTable.add(logo)
            .size(1224, 400)
            .padBottom(80);
        mainTable.row();

        Image newGameButton = createHoverButton(
            buttonNewGameTexture,
            () -> startNewGame()
        );
        mainTable.add(newGameButton)
            .size(380, 180)
            .padBottom(25);
        mainTable.row();

        Image loadGameButton = createHoverButton(
            buttonLoadGameTexture,
            () -> loadGame()
        );
        mainTable.add(loadGameButton)
            .size(380, 110)
            .padBottom(25);
        mainTable.row();

        Image quitButton = createHoverButton(
            buttonQuitTexture,
            () -> quitGame()
        );
        mainTable.add(quitButton)
            .size(380, 110);

        stage.addActor(mainTable);
    }

    /**
     * Bouton avec effet d'agrandissement au survol
     */
    private Image createHoverButton(Texture texture, Runnable onClick) {
        Image button = new Image(texture);

        button.addListener(new ClickListener() {
            @Override
            public void enter(InputEvent event, float x, float y, int pointer, Actor fromActor) {
                button.setScale(1.05f);
            }

            @Override
            public void exit(InputEvent event, float x, float y, int pointer, Actor toActor) {
                button.setScale(1.0f);
            }

            @Override
            public void clicked(InputEvent event, float x, float y) {
                onClick.run();
            }
        });

        return button;
    }

    private void startNewGame() {
        System.out.println("🎮 Nouvelle partie lancée !");
        menuMusic.stop();
        game.setScreen(new GameScreen(game));
        dispose();
    }

    private void loadGame() {
        System.out.println("💾 Chargement d'une partie (à implémenter)");
    }

    private void quitGame() {
        System.out.println("👋 Fermeture du jeu...");
        Gdx.app.exit();
    }

    @Override
    public void render(float delta) {
        Gdx.gl.glClearColor(0, 0, 0, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        stage.act(delta);
        stage.draw();
    }

    @Override
    public void resize(int width, int height) {
        stage.getViewport().update(width, height, true);
    }

    @Override
    public void pause() {}

    @Override
    public void resume() {}

    @Override
    public void hide() {}

    @Override
    public void dispose() {
        stage.dispose();
        menuMusic.dispose();
        logoTexture.dispose();
        buttonNewGameTexture.dispose();
        buttonLoadGameTexture.dispose();
        buttonQuitTexture.dispose();
    }
}
