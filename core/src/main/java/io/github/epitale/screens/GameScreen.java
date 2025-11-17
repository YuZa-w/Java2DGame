package io.github.epitale.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import io.github.epitale.Main;
import io.github.epitale.utils.GameStateManager;

/**
 * Écran de jeu principal
 */
public class GameScreen implements Screen {

    private final Main game;
    private BitmapFont font;

    public GameScreen(Main game) {
        this.game = game;
    }

    /**
     * Appeler quand on arrive sur cet écran
     */
    @Override
    public void show() {
        font = new BitmapFont();
        font.getData().setScale(2);
    }

    /**
     * Appeler à chaque frame
     * On vérifie si le joueur appuie sur ECHAP pour retourner au menu
     *
     * @param delta
     */
    @Override
    public void render(float delta) {
        if (Gdx.input.isKeyJustPressed(Input.Keys.ESCAPE)) {
            GameStateManager.getInstance(game).setState(io.github.epitale.GameState.MENU);
            this.dispose();
            return;
        }

        Gdx.gl.glClearColor(1, 1, 1, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        game.batch.begin();
        font.draw(game.batch, "Écran de jeu", 100, 300);
        font.draw(game.batch, "La map Tiled sera ajoutée ici", 100, 250);
        font.draw(game.batch, "Appuie sur ÉCHAP pour revenir au menu", 100, 200);
        game.batch.end();
    }

    @Override
    public void resize(int width, int height) {}

    @Override
    public void pause() {}

    @Override
    public void resume() {}

    @Override
    public void hide() {}

    @Override
    public void dispose() {
        font.dispose();
    }
}
