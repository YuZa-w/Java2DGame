package io.github.epitale.entity;

import com.badlogic.gdx.graphics.Texture;
import io.github.epitale.core.IRenderer;

public class Enemy extends InteractableEntity {

    private Texture texture;
    private String bossId;
    private boolean isDefeated = false;

    public boolean isDefeated() {
        return isDefeated;
    }

    public void setDefeated(boolean defeated) {
        this.isDefeated = defeated;
    }

    public Enemy(float x, float y, Texture texture, int hp, String bossId) {
        this(x, y, texture, hp, bossId, 2f);
    }

    public Enemy(float x, float y, Texture texture, int hp, String bossId, float scale) {
        super(x, y, texture.getWidth() * scale,
            texture.getHeight() * scale, hp, EntityType.ENEMY);
        this.texture = texture;
        this.bossId = bossId;
    }

    public String getBossId() {
        return bossId;
    }

    @Override
    public void update(float delta) {
        // Ennemi fixe, ne bouge pas
    }

    @Override
    public void render(IRenderer renderer) {
        renderer.draw(texture, getX(), getY(), getWidth(), getHeight());
    }

    @Override
    public void interact() {
        // L'interaction est gérée par ExplorationScreen
    }
}
