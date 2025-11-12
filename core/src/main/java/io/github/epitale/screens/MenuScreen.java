package io.github.epitale.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import io.github.epitale.Main;
import io.github.epitale.screens.menu.MenuAssets;
import io.github.epitale.screens.menu.MenuUI;
import io.github.epitale.screens.options.NouvellePartieEcran;

public class MenuScreen implements Screen {

    private final Main game;
    private Stage stage;
    private MenuAssets assets;
    private MenuUI ui;

    public MenuScreen(Main game) {
        this.game = game;
    }

    @Override
    public void show() {
        stage = new Stage(new ScreenViewport());
        Gdx.input.setInputProcessor(stage);

        assets = new MenuAssets();
        assets.load();

        ui = new MenuUI(stage, assets);
        ui.build(this::startNewGame, this::loadGame, this::openOptions, this::quitGame);  // Modifié

        assets.playMusic();
    }

    private void startNewGame() {
        assets.stopMusic();
        game.setScreen(new NouvellePartieEcran(game));
        dispose();
    }

    private void loadGame() {
        System.out.println("💾 Chargement d'une partie");
    }

    private void openOptions() {
        assets.stopMusic();
        game.setScreen(new OptionsScreen(game));
        dispose();
    }

    private void quitGame() {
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
        stage.clear();
        ui.build(this::startNewGame, this::loadGame, this::openOptions, this::quitGame);  // Modifié
    }

    @Override
    public void pause() {}

    @Override
    public void resume() {}

    @Override
    public void hide() {
        assets.stopMusic();
    }

    @Override
    public void dispose() {
        stage.dispose();
        assets.dispose();
    }
}
