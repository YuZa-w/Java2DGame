package io.github.epitale.entity;

import com.badlogic.gdx.graphics.Texture;
import io.github.epitale.core.IRenderer;

/**
 * Représente un PNJ avec qui on peut parler
 */
public class NPC extends InteractableEntity {

    private Texture texture;
    private String dialogueId;

    /**
     * Crée un PNJ avec scale par défaut (x2)
     */
    public NPC(float x, float y, Texture texture, String dialogueId) {
        this(x, y, texture, dialogueId, 2f);
    }

    /**
     * Crée un PNJ avec scale personnalisé
     */
    public NPC(float x, float y, Texture texture, String dialogueId, float scale) {
        super(x, y, texture.getWidth() * scale,
            texture.getHeight() * scale, 100, EntityType.NPC);
        this.texture = texture;
        this.dialogueId = dialogueId;
    }

    @Override
    public void update(float delta) {
        // Les NPCs ne bougent pas
    }

    @Override
    public void render(IRenderer renderer) {
        renderer.draw(texture, getX(), getY(), getWidth(), getHeight());
    }

    @Override
    public void interact() {
        // L'interaction est gérée par ExplorationScreen
    }

    public String getDialogueId() {
        return dialogueId;
    }
}
