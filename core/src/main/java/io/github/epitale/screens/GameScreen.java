package io.github.epitale.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import io.github.epitale.Main;

/**
 * Écran de jeu
 */
public class GameScreen implements Screen {

    private final Main game;
    private BitmapFont font;

    public GameScreen(Main game) {
        this.game = game;
    }

    @Override
    public void show() {
        font = new BitmapFont();
        font.getData().setScale(2);
    }

    @Override
    public void render(float delta) {
        Gdx.gl.glClearColor(1, 1, 1, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        game.batch.begin();
        font.draw(game.batch, "Écran de jeu (placeholder)", 100, 300);
        font.draw(game.batch, "La map Tiled sera ajoutée ici", 100, 250);
        font.draw(game.batch, "Appuie sur ÉCHAP pour revenir au menu (à implémenter)", 100, 200);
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
