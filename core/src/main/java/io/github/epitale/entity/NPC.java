package io.github.epitale.entity;

import com.badlogic.gdx.graphics.Texture;
import io.github.epitale.core.IRenderer;

/**
 * Représente un PNJ avec qui on peut parler
 */
public class NPC extends Entity implements Interactable {

    private Texture texture;
    private String dialogueId;
    private float interactionRange;

    /**
     * Crée un PNJ avec scale par défaut (x2)
     * @param x position X
     * @param y position Y
     * @param texture la texture du PNJ
     * @param dialogueId l'ID du dialogue à déclencher
     */
    public NPC(float x, float y, Texture texture, String dialogueId) {
        this(x, y, texture, dialogueId, 2f);
    }

    /**
     * Crée un PNJ avec scale personnalisé
     * @param x position X
     * @param y position Y
     * @param texture la texture du PNJ
     * @param dialogueId l'ID du dialogue à déclencher
     * @param scale facteur de scale (1f = taille normale, 2f = double, etc.)
     */
    public NPC(float x, float y, Texture texture, String dialogueId, float scale) {
        super(x, y, texture.getWidth() * scale,
            texture.getHeight() * scale, 100, EntityType.NPC);
        this.texture = texture;
        this.dialogueId = dialogueId;
        this.interactionRange = 120f;
    }

    @Override
    public void update(float delta) {

    }

    @Override
    public void render(IRenderer renderer) {
        renderer.draw(texture, x, y, width, height);
    }

    @Override
    public void interact() {
        System.out.println("Dialogue : " + dialogueId);
    }

    @Override
    public boolean isInRange(float playerX, float playerY) {
        float npcCenterX = this.x + width / 2f;
        float npcCenterY = this.y + height / 2f;

        float dx = playerX - npcCenterX;
        float dy = playerY - npcCenterY;
        float distance = (float) Math.sqrt(dx * dx + dy * dy);
        return distance <= interactionRange;
    }

    public String getDialogueId() {
        return dialogueId;
    }
}
