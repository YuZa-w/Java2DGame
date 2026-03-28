package io.github.epitale.adapters;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Matrix4;
import io.github.epitale.core.IRenderer;

/**
 * implementation de irenderer pour libgdx
 * permet de dessiner des textures, du texte et des rectangles
 */
public class LibGDXRenderer implements IRenderer {

    private final SpriteBatch batch;
    private final ShapeRenderer shapeRenderer;

    /**
     * constructeur qui initialise le sprite batch et le shape renderer
     */
    public LibGDXRenderer() {
        this.batch = new SpriteBatch();
        this.shapeRenderer = new ShapeRenderer();
    }

    /**
     * commence le batch pour dessiner
     */
    @Override
    public void begin() {
        batch.begin();
    }

    /**
     * termine le batch
     */
    @Override
    public void end() {
        batch.end();
    }

    /**
     * dessine une texture aux coordonnees x y
     */
    @Override
    public void draw(Texture texture, int x, int y) {
        batch.draw(texture, x, y);
    }

    /**
     * dessine une texture aux coordonnees x y avec largeur et hauteur
     */
    @Override
    public void draw(Texture texture, float x, float y, float width, float height) {
        batch.draw(texture, x, y, width, height);
    }

    /**
     * dessine une texture region aux coordonnees x y avec largeur et hauteur
     */
    @Override
    public void draw(TextureRegion region, float x, float y, float width, float height) {
        batch.draw(region, x, y, width, height);
    }

    /**
     * dessine du texte avec la font donnee aux coordonnees x y
     */
    @Override
    public void drawText(BitmapFont font, String text, float x, float y) {
        font.draw(batch, text, x, y);
    }

    /**
     * efface l ecran avec la couleur rgba donnee
     */
    @Override
    public void clear(float r, float g, float b, float a) {
        Gdx.gl.glClearColor(r, g, b, a);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
    }

    /**
     * dessine un rectangle blanc aux coordonnees x y avec largeur et hauteur
     */
    @Override
    public void drawRect(float x, float y, float width, float height) {
        drawRect(x, y, width, height, 1f, 1f, 1f, 1f);
    }

    /**
     * dessine un rectangle colore aux coordonnees x y avec largeur, hauteur et couleur rgba
     */
    @Override
    public void drawRect(float x, float y, float width, float height,
                         float r, float g, float b, float a) {

        boolean wasBatchDrawing = batch.isDrawing();
        if (wasBatchDrawing) {
            batch.end(); // arrete le batch avant d utiliser le shape renderer
        }

        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
        shapeRenderer.setColor(r, g, b, a);
        shapeRenderer.rect(x, y, width, height);
        shapeRenderer.end();

        if (wasBatchDrawing) {
            batch.begin(); // relance le batch apres dessin seulement s il etait actif
        }
    }

    /**
     * definit la matrice de projection pour le batch et le shape renderer
     */
    @Override
    public void setProjectionMatrix(Matrix4 matrix) {
        batch.setProjectionMatrix(matrix);
        shapeRenderer.setProjectionMatrix(matrix);
    }

    /**
     * libere les ressources utilisees
     */
    @Override
    public void dispose() {
        batch.dispose();
        shapeRenderer.dispose();
    }

    /**
     * retourne le sprite batch
     */
    public SpriteBatch getSpriteBatch() {
        return batch;
    }
}
