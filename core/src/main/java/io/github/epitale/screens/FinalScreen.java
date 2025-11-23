package io.github.epitale.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class FinalScreen implements Screen {

    private SpriteBatch batch;
    private Texture finalImage;

    public FinalScreen() {
        batch = new SpriteBatch();
        finalImage = new Texture("fin.png");  // Mets ton image dans assets/
    }

    @Override
    public void render(float delta) {
        batch.begin();
        batch.draw(finalImage, 0, 0, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        batch.end();
    }

    @Override public void show() {}
    @Override public void resize(int width, int height) {}
    @Override public void pause() {}
    @Override public void resume() {}
    @Override public void hide() {}
    @Override
    public void dispose() {
        batch.dispose();
        finalImage.dispose();
    }
}
