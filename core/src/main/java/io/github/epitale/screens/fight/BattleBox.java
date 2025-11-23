package io.github.epitale.screens.fight;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Rectangle;

/**
 * box blanche ou le coeur se deplace pour esquiver
 * zone de combat undertale
 */
public class BattleBox {

    private Rectangle bounds;
    private float x, y;
    private float width, height;

    /**
     * cree la battle box
     * @param x position x
     * @param y position y
     * @param width largeur
     * @param height hauteur
     */
    public BattleBox(float x, float y, float width, float height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.bounds = new Rectangle(x, y, width, height);
    }

    /**
     * dessine la box blanche avec bordure
     * @param shapeRenderer renderer de formes
     */
    public void render(ShapeRenderer shapeRenderer) {
        // Fond noir
        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
        shapeRenderer.setColor(Color.BLACK);
        shapeRenderer.rect(x, y, width, height);
        shapeRenderer.end();

        // Bordure blanche
        shapeRenderer.begin(ShapeRenderer.ShapeType.Line);
        shapeRenderer.setColor(Color.WHITE);
        shapeRenderer.rect(x, y, width, height);
        shapeRenderer.end();
    }

    public Rectangle getBounds() {
        return bounds;
    }

    public float getX() { return x; }
    public float getY() { return y; }
    public float getWidth() { return width; }
    public float getHeight() { return height; }
}
