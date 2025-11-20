package io.github.epitale.core;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Matrix4;

/**
 * Interface pour le rendu graphique
 * Permet de dessiner sans dépendre directement de SpriteBatch
 */
public interface IRenderer {

    void begin();
    void end();

    void draw(Texture texture, float x, float y, float width, float height);

    void draw(Texture texture, int x, int y);

    void draw(TextureRegion region, float x, float y, float width, float height);

    void drawText(BitmapFont font, String text, float x, float y);

    void clear(float r, float g, float b, float a);

    void drawRect(float x, float y, float width, float height,
                  float r, float g, float b, float a);

    void setProjectionMatrix(Matrix4 combined);
    void dispose();

    void drawRect(float x, float y, float width, float height);
}
