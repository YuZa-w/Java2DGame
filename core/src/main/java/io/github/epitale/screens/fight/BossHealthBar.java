package io.github.epitale.screens.fight;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;

/**
 * barre de vie du boss
 * affichee en haut au centre sous l image du boss
 */
public class BossHealthBar {

    private float x, y;
    private float width, height;
    private int maxHp;
    private int currentHp;
    public float getX() { return x; }
    public float getY() { return y; }

    /**
     * cree la barre de vie
     * @param x position x
     * @param y position y
     * @param width largeur max
     * @param height hauteur
     * @param maxHp hp maximum du boss
     */
    public BossHealthBar(float x, float y, float width, float height, int maxHp) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.maxHp = maxHp;
        this.currentHp = maxHp;
    }

    /**
     * met a jour les hp du boss
     * @param currentHp hp actuels
     */
    public void setCurrentHp(int currentHp) {
        this.currentHp = Math.max(0, Math.min(currentHp, maxHp));
    }

    /**
     * dessine la barre de vie
     * @param shapeRenderer renderer de formes
     */
    public void render(ShapeRenderer shapeRenderer) {
        float hpRatio = (float) currentHp / maxHp;

        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);

        // Fond rouge (hp perdus)
        shapeRenderer.setColor(Color.RED);
        shapeRenderer.rect(x, y, width, height);

        // Barre jaune (hp restants)
        shapeRenderer.setColor(Color.YELLOW);
        shapeRenderer.rect(x, y, width * hpRatio, height);

        shapeRenderer.end();

        // Bordure blanche
        shapeRenderer.begin(ShapeRenderer.ShapeType.Line);
        shapeRenderer.setColor(Color.WHITE);
        shapeRenderer.rect(x, y, width, height);
        shapeRenderer.end();
    }
}
