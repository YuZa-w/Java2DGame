package io.github.epitale.core;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.TextureRegion;

/**
 * Interface pour le rendu graphique
 * Permet de dessiner sans dépendre directement de SpriteBatch
 */
public interface IRenderer {

    /**
     * Commence une session de dessin
     */
    void begin();

    /**
     * Termine une session de dessin
     */
    void end();

    /**
     * Dessine une texture complète
     * @param texture la texture à dessiner
     * @param x position X
     * @param y position Y
     * @param width largeur d'affichage
     * @param height hauteur d'affichage
     */
    void draw(Texture texture, float x, float y, float width, float height);

    /**
     * Dessine une région de texture (pour les animations)
     * @param region la région à dessiner
     * @param x position X
     * @param y position Y
     * @param width largeur d'affichage
     * @param height hauteur d'affichage
     */
    void draw(TextureRegion region, float x, float y, float width, float height);

    /**
     * Dessine du texte
     * @param font la police
     * @param text le texte à afficher
     * @param x position X
     * @param y position Y
     */
    void drawText(BitmapFont font, String text, float x, float y);

    /**
     * Efface l'écran avec une couleur
     * @param r rouge (0-1)
     * @param g vert (0-1)
     * @param b bleu (0-1)
     * @param a alpha (0-1)
     */
    void clear(float r, float g, float b, float a);

    /**
     * Libère les ressources du renderer
     */
    void dispose();

    void drawRect(float x, float y, float width, float height);
}
