package io.github.epitale.adapters;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Matrix4;
import io.github.epitale.core.IRenderer;

public class LibGDXRenderer implements IRenderer {

    private final SpriteBatch batch;

    public LibGDXRenderer(SpriteBatch batch) {
        this.batch = batch;
    }

    @Override
    public void begin() {
        batch.begin();
    }

    @Override
    public void end() {
        batch.end();
    }

    @Override
    public void draw(Texture texture, float x, float y, float width, float height) {
        batch.draw(texture, x, y, width, height);
    }

    @Override
    public void draw(Texture texture, int x, int y) {
        batch.draw(texture, x, y);
    }

    @Override
    public void draw(TextureRegion region, float x, float y, float width, float height) {
        batch.draw(region, x, y, width, height);
    }

    @Override
    public void drawText(BitmapFont font, String text, float x, float y) {
        font.draw(batch, text, x, y);
    }

    @Override
    public void clear(float r, float g, float b, float a) {
        Gdx.gl.glClearColor(r, g, b, a);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
    }

    @Override
    public void drawRect(float x, float y, float width, float height,
                         float r, float g, float b, float a) {
        // Optionnel : laisser vide si tu n'utilises pas encore
    }

    @Override
    public void setProjectionMatrix(Matrix4 combined) {
        batch.setProjectionMatrix(combined);
    }

    @Override
    public void dispose() {
        batch.dispose();
    }
}
