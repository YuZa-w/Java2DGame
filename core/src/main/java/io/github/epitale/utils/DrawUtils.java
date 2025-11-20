package io.github.epitale.utils;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

/**
 * Utilitaires pour dessiner
 * Contient des fonctions pratiques pour afficher des images
 */
public class DrawUtils {

    /**
     * Dessine une texture en plein écran
     * La texture sera étirée pour couvrir tout l'écran en gardant les proportions
     * @param batch le SpriteBatch pour dessiner
     * @param texture la texture à afficher
     */
    public static void drawFullScreen(SpriteBatch batch, Texture texture) {
        float scaleX = (float) Gdx.graphics.getWidth() / texture.getWidth();
        float scaleY = (float) Gdx.graphics.getHeight() / texture.getHeight();
        float scale = Math.max(scaleX, scaleY);
        batch.draw(texture, 0, 0, texture.getWidth() * scale, texture.getHeight() * scale);
    }
}
