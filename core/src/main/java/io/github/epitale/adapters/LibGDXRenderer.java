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

    /**
     * Constructeur
     * @param batch le SpriteBatch de LibGDX à utiliser
     */
    public LibGDXRenderer(SpriteBatch batch) {
        this.batch = batch;
    }

    /**
     * Commence une session de dessin
     */
    @Override
    public void begin() {
        batch.begin();
    }

    /**
     * Termine une session de dessin
     */
    @Override
    public void end() {
        batch.end();
    }

    /**
     * Dessine une texture complète
     * @param texture la texture à dessiner
     * @param x position X
     * @param y position Y
     * @param width largeur d'affichage
     * @param height hauteur d'affichage
     */
    @Override
    public void draw(Texture texture, float x, float y, float width, float height) {
        batch.draw(texture, x, y, width, height);
    }

    /**
     * Dessine une région de texture
     * Utile pour les animations
     * @param region la région à dessiner
     * @param x position X
     * @param y position Y
     * @param width largeur d'affichage
     * @param height hauteur d'affichage
     */
    @Override
    public void draw(Texture texture, int x, int y) {
        batch.draw(texture, x, y);
    }

    @Override
    public void draw(TextureRegion region, float x, float y, float width, float height) {
        batch.draw(region, x, y, width, height);
    }

    /**
     * Dessine du texte à l'écran
     * @param font la police
     * @param text le texte à afficher
     * @param x position X
     * @param y position Y
     */
    @Override
    public void drawText(BitmapFont font, String text, float x, float y) {
        font.draw(batch, text, x, y);
    }

    /**
     * Efface l'écran avec une couleur
     * @param r rouge (0 à 1)
     * @param g vert (0 à 1)
     * @param b bleu (0 à 1)
     * @param a transparence (0 à 1)
     */
    @Override
    public void clear(float r, float g, float b, float a) {
        Gdx.gl.glClearColor(r, g, b, a);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
    }

    /**
     * Libère les ressources du batch
     */
    @Override
    public void drawRect(float x, float y, float width, float height,
                         float r, float g, float b, float a) {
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
