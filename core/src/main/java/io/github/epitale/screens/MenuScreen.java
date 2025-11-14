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

public class MenuScreen implements Screen {

    private final Main game;
    private Stage stage;
    private MenuAssets assets;
    private MenuUI ui;
    private SpriteBatch batch;

    public MenuScreen(Main game) {
        this.game = game;
    }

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

    @Override
    public void dispose() {
        stage.dispose();
        batch.dispose();
        assets.dispose();
    }
}
