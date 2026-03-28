package io.github.epitale.screens.fight;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;

/**
 * barre de vie generique, utilisable pour le joueur ou le boss
 * la couleur de la barre (hp restants) est definie au constructeur
 */
public class HealthBar {

    private float x, y;
    private float width, height;
    private int maxHp;
    private int currentHp;
    private final Color barColor;

    public float getX() { return x; }
    public float getY() { return y; }

    /**
     * cree la barre de vie
     * @param x position x
     * @param y position y
     * @param width largeur max
     * @param height hauteur
     * @param maxHp hp maximum
     * @param barColor couleur de la barre de hp restants
     */
    public HealthBar(float x, float y, float width, float height, int maxHp, Color barColor) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.maxHp = maxHp;
        this.currentHp = maxHp;
        this.barColor = barColor;
    }

    /**
     * met a jour les hp courants
     * @param currentHp hp actuels
     */
    public void setCurrentHp(int currentHp) {
        this.currentHp = Math.max(0, Math.min(currentHp, maxHp));
    }

    /**
     * reduit les hp
     * @param damage degats subis
     */
    public void takeDamage(int damage) {
        setCurrentHp(currentHp - damage);
    }

    /**
     * verifie si les hp sont a zero
     * @return true si hp = 0
     */
    public boolean isDead() {
        return currentHp <= 0;
    }

    public int getCurrentHp() { return currentHp; }
    public int getMaxHp() { return maxHp; }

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

        // Barre coloree (hp restants)
        shapeRenderer.setColor(barColor);
        shapeRenderer.rect(x, y, width * hpRatio, height);

        shapeRenderer.end();

        // Bordure blanche
        shapeRenderer.begin(ShapeRenderer.ShapeType.Line);
        shapeRenderer.setColor(Color.WHITE);
        shapeRenderer.rect(x, y, width, height);
        shapeRenderer.end();
    }
}
