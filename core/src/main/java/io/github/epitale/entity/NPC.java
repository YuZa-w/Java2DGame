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
     * Crée un PNJ
     * @param x position X
     * @param y position Y
     * @param texture la texture du PNJ
     * @param dialogueId l'ID du dialogue à déclencher
     */
    public NPC(float x, float y, Texture texture, String dialogueId) {
        super(x, y, texture.getWidth() * 2f,
            texture.getHeight() * 2f, 100, EntityType.NPC);
        this.texture = texture;
        this.dialogueId = dialogueId;
        this.interactionRange = 80f;
    }

    @Override
    public void update(float delta) {
        // Les NPCs ne bougent pas
    }

    @Override
    public void render(IRenderer renderer) {
        renderer.draw(texture, x, y, width, height);
    }

    @Override
    public void interact() {
        System.out.println("Dialogue : " + dialogueId);
        // TODO: Lancer le DialogueScreen via GameStateManager
    }

    @Override
    public boolean isInRange(float playerX, float playerY) {
        float dx = playerX - this.x;
        float dy = playerY - this.y;
        float distance = (float) Math.sqrt(dx * dx + dy * dy);
        return distance <= interactionRange;
    }

    public String getDialogueId() {
        return dialogueId;
    }
}
