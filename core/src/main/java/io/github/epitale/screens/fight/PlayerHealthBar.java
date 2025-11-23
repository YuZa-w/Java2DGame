package io.github.epitale.screens.fight;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;

/**
 * barre de vie du joueur
 * affichee en bas a gauche
 */
public class PlayerHealthBar {

    private float x, y;
    private float width, height;
    private int maxHp;
    private int currentHp;
    public float getX() { return x; }
    public float getY() { return y; }

    /**
     * cree la barre de vie du joueur
     * @param x position x
     * @param y position y
     * @param width largeur max
     * @param height hauteur
     * @param maxHp hp maximum du joueur
     */
    public PlayerHealthBar(float x, float y, float width, float height, int maxHp) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.maxHp = maxHp;
        this.currentHp = maxHp;

    }

    /**
     * met a jour les hp du joueur
     * @param currentHp hp actuels
     */
    public void setCurrentHp(int currentHp) {
        this.currentHp = Math.max(0, Math.min(currentHp, maxHp));
    }

    /**
     * reduit les hp du joueur
     * @param damage degats subis
     */
    public void takeDamage(int damage) {
        currentHp = Math.max(0, currentHp - damage);
    }

    /**
     * verifie si le joueur est mort
     * @return true si hp = 0
     */
    public boolean isDead() {
        return currentHp <= 0;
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

        // Barre verte (hp restants)
        shapeRenderer.setColor(Color.GREEN);
        shapeRenderer.rect(x, y, width * hpRatio, height);

        shapeRenderer.end();

        // Bordure blanche
        shapeRenderer.begin(ShapeRenderer.ShapeType.Line);
        shapeRenderer.setColor(Color.WHITE);
        shapeRenderer.rect(x, y, width, height);
        shapeRenderer.end();
    }

    public int getCurrentHp() { return currentHp; }
    public int getMaxHp() { return maxHp; }
}
