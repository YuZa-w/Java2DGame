package io.github.epitale.entity;

import com.badlogic.gdx.math.Rectangle;
import io.github.epitale.core.IRenderer;

/**
 * base commune pour toutes les entites du jeu
 */
public abstract class Entity {

    private float x;
    private float y;
    private float width;
    private float height;
    private Rectangle bounds;
    private int maxHp;
    private int currentHp;
    private EntityType type;

    /**
     * construit une entite generique
     * @param x position x
     * @param y position y
     * @param width largeur
     * @param height hauteur
     * @param hp points de vie
     * @param type type d entite
     */
    public Entity(float x, float y, float width, float height, int hp, EntityType type) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.maxHp = hp;
        this.currentHp = hp;
        this.type = type;
        this.bounds = new Rectangle(x, y, width, height);
    }

    /** met a jour l entite */
    public abstract void update(float delta);

    /** rend l entite */
    public abstract void render(IRenderer renderer);

    /**
     * change la position de l entite
     */
    public void setPosition(float x, float y) {
        this.x = x;
        this.y = y;
        bounds.setPosition(x, y);
    }

    protected void setX(float x) {
        this.x = x;
    }

    protected void setY(float y) {
        this.y = y;
    }

    /**
     * inflige des degats a l entite
     * @param damage degats a infliger
     */
    public void takeDamage(int damage) {
        currentHp = Math.max(0, currentHp - damage);
    }

    /**
     * verifie si l entite est morte
     * @return true si hp = 0
     */
    public boolean isDead() {
        return currentHp <= 0;
    }

    public int getCurrentHp() {
        return currentHp;
    }

    public int getMaxHp() {
        return maxHp;
    }

    public Rectangle getBounds() {
        return bounds;
    }

    public float getX() {
        return x;
    }

    public float getY() {
        return y;
    }

    public float getWidth() {
        return width;
    }

    public float getHeight() {
        return height;
    }

    public EntityType getType() {
        return type;
    }
}
