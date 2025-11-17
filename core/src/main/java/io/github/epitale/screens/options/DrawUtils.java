package io.github.epitale.screens.options;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class DrawUtils {

    public static void drawFullScreen(SpriteBatch batch, Texture texture) {
        float scaleX = (float) Gdx.graphics.getWidth() / texture.getWidth();
        float scaleY = (float) Gdx.graphics.getHeight() / texture.getHeight();
        float scale = Math.max(scaleX, scaleY);
        batch.draw(texture, 0, 0, texture.getWidth() * scale, texture.getHeight() * scale);
    }
}
