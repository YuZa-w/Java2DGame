package io.github.epitale.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.utils.Align;
import io.github.epitale.GameState;
import io.github.epitale.Main;
import io.github.epitale.utils.GameStateManager;

public class BadEndScreen implements Screen {

    private final Main game;
    private SpriteBatch batch;
    private BitmapFont font;
    private GlyphLayout layout;

    private String text;

    public BadEndScreen(Main game, String text) {
        this.game = game;
        this.text = text;
    }

    @Override
    public void show() {
        batch = new SpriteBatch();

        font = new BitmapFont();
        font.getData().setScale(2f);

        layout = new GlyphLayout();
    }

    @Override
    public void render(float delta) {
        Gdx.gl.glClearColor(0, 0, 0, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        batch.begin();

        layout.setText(font, text + "\n\n[Appuie sur ESPACE pour continuer]",
            Color.WHITE,
            Gdx.graphics.getWidth() - 100,
            Align.center,
            true
        );

        font.draw(batch, layout,
            50,
            Gdx.graphics.getHeight() / 2f + layout.height / 2f
        );

        batch.end();

        if (Gdx.input.isKeyJustPressed(Input.Keys.SPACE)) {
            GameStateManager.getInstance(game).setState(GameState.MENU);
        }
    }

    public void setResponseText(String responseText) {
        this.text = responseText;
    }

    public String getResponseText() {
        return text;
    }

    @Override public void resize(int width, int height) {}
    @Override public void pause() {}
    @Override public void resume() {}
    @Override public void hide() {}

    @Override
    public void dispose() {
        batch.dispose();
        font.dispose();
    }
}
