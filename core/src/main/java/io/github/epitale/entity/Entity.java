package io.github.epitale.entity;

import com.badlogic.gdx.math.Rectangle;
import io.github.epitale.core.IRenderer;

public abstract class Entity {

    protected float x, y;
    protected float width, height;
    protected Rectangle bounds;
    protected int maxHp;
    protected int currentHp;
    protected EntityType type;

    public Entity(float x, float y, float width, float height,
                  int hp, EntityType type) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.maxHp = hp;
        this.currentHp = hp;
        this.type = type;
        this.bounds = new Rectangle(x, y, width, height);
    }

    public abstract void update(float delta);
    public abstract void render(IRenderer renderer);

    public void setPosition(float x, float y) {
        this.x = x;
        this.y = y;
        bounds.setPosition(x, y);
    }

    public int getCurrentHp() {
        return currentHp;
    }

    public int getMaxHp() {
        return maxHp;
    }

    public Rectangle getBounds() { return bounds; }
    public float getX() { return x; }
    public float getY() { return y; }
    public float getWidth() { return width; }
    public float getHeight() { return height; }
    public EntityType getType() { return type; }
}
