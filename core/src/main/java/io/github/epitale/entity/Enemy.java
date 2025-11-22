package io.github.epitale.entity;

import com.badlogic.gdx.graphics.Texture;
import io.github.epitale.core.IRenderer;

/**
 * Représente un ennemi fixe
 * On peut interagir avec pour lancer un combat
 */
public class Enemy extends Entity implements Interactable {

    private Texture texture;
    private float interactionRange;
    private String bossId;

    /**
     * Crée un ennemi avec scale par défaut (x2)
     */
    public Enemy(float x, float y, Texture texture, int hp, String bossId) {
        this(x, y, texture, hp, bossId, 2f);
    }

    /**
     * Crée un ennemi avec scale personnalisé
     * @param x position X
     * @param y position Y
     * @param texture la texture de l'ennemi
     * @param hp points de vie
     * @param bossId identifiant du boss
     * @param scale facteur de scale (1f = taille normale, 0.5f = moitié, etc.)
     */
    public Enemy(float x, float y, Texture texture, int hp, String bossId, float scale) {
        super(x, y, texture.getWidth() * scale,
            texture.getHeight() * scale, hp, EntityType.ENEMY);
        this.texture = texture;
        this.interactionRange = 80f;
        this.bossId = bossId;
    }

    @Override
    public void update(float delta) {
        // Enemy fixe, ne bouge pas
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

    public String getBossId() {
        return bossId;
    }
}
