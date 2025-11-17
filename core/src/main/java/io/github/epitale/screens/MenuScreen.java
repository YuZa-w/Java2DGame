package io.github.epitale.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import io.github.epitale.Main;
import io.github.epitale.screens.menu.MenuAssets;
import io.github.epitale.screens.menu.MenuUI;
import io.github.epitale.screens.options.NouvellePartieEcran;
import io.github.epitale.GameState;
import io.github.epitale.utils.GameStateManager;

/**
 * Écran du menu principal
 * Ici on a les boutons : Nouvelle partie, Continuer, Options, Quitter
 */
public class MenuScreen implements Screen {

    private final Main game;
    private Stage stage;
    private MenuAssets assets;
    private MenuUI ui;
    private SpriteBatch batch;

    /**
     * Créer l'écran du menu
     * @param game (pour pouvoir changer d'écran)
     */
    public MenuScreen(Main game) {
        this.game = game;
    }

    /**
     * Appeler quand on arrive sur cet écran
     * On charge les images, la musique, et on crée les boutons
     */
    @Override
    public void show() {
        stage = new Stage(new ScreenViewport());
        Gdx.input.setInputProcessor(stage);

        assets = new MenuAssets();
        assets.load();
        assets.playMusic();

        ui = new MenuUI(stage, assets);
        ui.build(this::startNewGame, this::loadGame, this::openOptions, this::quitGame);

        batch = new SpriteBatch();
    }

    private void startNewGame() {
        assets.stopMusic();
        GameStateManager.getInstance(game).setState(GameState.NOUVELLE_PARTIE);
        dispose();
    }

    private void loadGame() {
        // TODO : Sauvegarde à faire plus tard
        // TODO: chargement des sauvegardes
    }

    private void openOptions() {
        assets.stopMusic();
        GameStateManager.getInstance(game).setState(GameState.OPTIONS);
        dispose();
    }

    private void quitGame() {
        Gdx.app.exit();
    }

    /**
     * Appeler à chaque frame pour dessiner le menu
     * @param delta
     */
    @Override
    public void render(float delta) {
        Gdx.gl.glClearColor(0, 0, 0, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        assets.update(delta);

        TextureRegion frame1 = assets.getCharacter1Frame();
        TextureRegion frame2 = assets.getCharacter2Frame();

        batch.begin();
        batch.draw(frame1, 100, 80, 128, 128);  // gauche
        batch.draw(frame2, 600, 80, 128, 128);  // droite
        batch.end();

        stage.act(delta);
        stage.draw();
    }

    /**
     * Appeler quand on redimensionne la fenêtre
     * On recrée l'interface pour qu'elle s'adapte
     *
     * @param width
     * @param height
     */
    @Override
    public void resize(int width, int height) {
        stage.getViewport().update(width, height, true);
        stage.clear();
        ui.build(this::startNewGame, this::loadGame, this::openOptions, this::quitGame);
    }

    @Override public void pause() {}
    @Override public void resume() {}

    @Override
    public void hide() {
        assets.stopMusic();
    }

    /**
     * Libère la mémoire (tous les assets)
     */
    @Override
    public void dispose() {
        stage.dispose();
        batch.dispose();
        assets.dispose();
    }
}
