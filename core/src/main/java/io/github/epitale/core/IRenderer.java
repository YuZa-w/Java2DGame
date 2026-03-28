package io.github.epitale.core;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Matrix4;

/**
 * interface de rendu generique
 * permet de dessiner textures, texte et formes
 * sans dependance directe a libgdx
 */
public interface IRenderer {

    /**
     * demarre une sequence de dessin
     */
    void begin();

    /**
     * termine une sequence de dessin
     */
    void end();

    /**
     * dessine une texture avec taille specifique
     *
     * @param texture texture source
     * @param x position x
     * @param y position y
     * @param width largeur
     * @param height hauteur
     */
    void draw(Texture texture, float x, float y, float width, float height);

    /**
     * dessine une texture a sa taille native
     */
    void draw(Texture texture, int x, int y);

    /**
     * dessine une region de texture
     */
    void draw(TextureRegion region, float x, float y, float width, float height);

    /**
     * dessine du texte
     */
    void drawText(BitmapFont font, String text, float x, float y);

    /**
     * nettoie l ecran avec une couleur
     */
    void clear(float r, float g, float b, float a);

    /**
     * dessine un rectangle rempli avec couleur
     */
    void drawRect(float x, float y, float width, float height,
                  float r, float g, float b, float a);

    /**
     * definit la matrice de projection
     */
    void setProjectionMatrix(Matrix4 combined);

    /**
     * libere les ressources
     */
    void dispose();

    /**
     * dessine un rectangle blanc par defaut
     */
    void drawRect(float x, float y, float width, float height);

    // Note: exposes LibGDX Batch directly, breaking framework abstraction. Required by BitmapFont rendering.
    Batch getSpriteBatch();
}
