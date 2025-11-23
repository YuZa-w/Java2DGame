package io.github.epitale.screens.fight;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Rectangle;

/**
 * projectile simple qui se deplace
 * le joueur doit l esquiver avec le coeur
 */
public class Projectile {

    private float x, y;
    private float radius;
    private float speedX, speedY;
    private Rectangle hitbox;
    private boolean active;

    /**
     * cree un projectile
     * @param x position x
     * @param y position y
     * @param radius rayon
     * @param speedX vitesse x
     * @param speedY vitesse y
     */
    public Projectile(float x, float y, float radius, float speedX, float speedY) {
        this.x = x;
        this.y = y;
        this.radius = radius;
        this.speedX = speedX;
        this.speedY = speedY;
        this.active = true;
        this.hitbox = new Rectangle(x - radius, y - radius, radius * 2, radius * 2);
    }

    /**
     * met a jour la position du projectile
     * @param delta temps ecoule
     */
    public void update(float delta) {
        x += speedX * delta;
        y += speedY * delta;
        hitbox.setPosition(x - radius, y - radius);
    }

    /**
     * dessine le projectile blanc
     * @param shapeRenderer renderer de formes
     */
    public void render(ShapeRenderer shapeRenderer) {
        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
        shapeRenderer.setColor(Color.WHITE);
        shapeRenderer.circle(x, y, radius);
        shapeRenderer.end();
    }

    /**
     * verifie si le projectile touche le coeur
     * @param heart coeur du joueur
     * @return true si collision
     */
    public boolean collidesWith(PlayerHeart heart) {
        return hitbox.overlaps(heart.getHitbox());
    }

    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
    public float getY() { return y; }
}
