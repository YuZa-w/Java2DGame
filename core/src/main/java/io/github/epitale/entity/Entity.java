package io.github.epitale.entity;

import com.badlogic.gdx.math.Rectangle;
import io.github.epitale.core.IRenderer;

/**
 * Classe mère abstraite pour toutes les entités du jeu
 */
public abstract class Entity {

    protected float x, y;
    protected float width, height;
    protected Rectangle bounds;

    public Entity(float x, float y, float width, float height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        bounds = new Rectangle(x, y, width, height);
    }

    /** Mise à jour de la logique de l'entité */
    public abstract void update(float delta);

    /** Affichage via ton moteur IRenderer */
    public abstract void render(IRenderer renderer);

    /** Récupère la hitbox */
    public Rectangle getBounds() {
        return bounds;
    }

    /** Pour annuler un déplacement (collision par ex.) */
    public void undoMovement(float lastX, float lastY) {
        this.x = lastX;
        this.y = lastY;
        bounds.setPosition(x, y);
    }

    /** Position et getters/setters */
    public void setPosition(float x, float y) {
        this.x = x;
        this.y = y;
        bounds.setPosition(x, y);
    }

    public float getX() { return x; }
    public float getY() { return y; }
}
