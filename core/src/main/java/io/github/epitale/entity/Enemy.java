package io.github.epitale.entity;

import com.badlogic.gdx.graphics.Texture;
import io.github.epitale.core.IRenderer;

public class Enemy extends Entity implements Interactable {

    private Texture texture;
    private float interactionRange;
    private String bossId; // utilisé comme dialogueId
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
        this.interactionRange = 80f;
        this.bossId = bossId; // ⚡ ici on initialise correctement
    }

    public String getDialogueId() {
        return bossId; // renvoie bossId comme identifiant de dialogue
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
        renderer.draw(texture, x, y, width, height);
    }

    @Override
    public void interact() {
        System.out.println("Combat lancé !");
    }

    @Override
    public boolean isInRange(float playerX, float playerY) {
        float dx = playerX - this.x;
        float dy = playerY - this.y;
        float distance = (float) Math.sqrt(dx * dx + dy * dy);
        return distance <= interactionRange;
    }
}
