package io.github.epitale.adapters;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Matrix4;
import io.github.epitale.core.IRenderer;
import com.badlogic.gdx.math.Matrix4;

/**
 * Implémentation LibGDX de IRenderer
 * Permet de dessiner textures, texte et rectangles
 */
public class LibGDXRenderer implements IRenderer {

    private final SpriteBatch batch;
    private final ShapeRenderer shapeRenderer;

    /** Constructeur unique qui initialise batch et ShapeRenderer */
    public LibGDXRenderer() {
        this.batch = new SpriteBatch();
        this.shapeRenderer = new ShapeRenderer();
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
    public void draw(Texture texture, int x, int y) {
        batch.draw(texture, x, y);
    }

    @Override
    public void draw(Texture texture, float x, float y, float width, float height) {
        batch.draw(texture, x, y, width, height);
    }

    @Override
    public void draw(Texture texture, int x, int y) {}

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
    public void drawRect(float x, float y, float width, float height, float r, float g, float b, float a) {}

    @Override
    public void setProjectionMatrix(Matrix4 combined) {}

    @Override
    public void drawRect(float x, float y, float width, float height) {
        // implémentation simple par défaut
        drawRect(x, y, width, height, 1f, 1f, 1f, 1f); // blanc par défaut
    }

    @Override
    public void drawRect(float x, float y, float width, float height,
                         float r, float g, float b, float a) {
        // ton code LibGDX pour dessiner un rectangle coloré
    }


    @Override
    public void dispose() {
        batch.dispose();
        shapeRenderer.dispose();
    }

    @Override
    public void setProjectionMatrix(Matrix4 matrix) {
        batch.setProjectionMatrix(matrix);
        shapeRenderer.setProjectionMatrix(matrix);
    }

    /** Accesseur pour récupérer le SpriteBatch si nécessaire */
    public SpriteBatch getBatch() {
        return batch;
    }
}
