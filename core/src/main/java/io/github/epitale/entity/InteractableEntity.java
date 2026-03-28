package io.github.epitale.entity;

import io.github.epitale.utils.GameMathUtils;

/**
 * classe de base pour les entites interactables (NPC, ennemis)
 * factorise la portee d interaction et la methode isInRange commune a Enemy et NPC
 */
public abstract class InteractableEntity extends Entity implements Interactable {

    private static final float DEFAULT_INTERACTION_RANGE = 80f;

    /**
     * construit une entite interactable
     */
    protected InteractableEntity(float x, float y, float width, float height, int hp, EntityType type) {
        super(x, y, width, height, hp, type);
    }

    /**
     * verifie si le joueur est a portee d interaction
     */
    @Override
    public boolean isInRange(float playerX, float playerY) {
        return GameMathUtils.distance(playerX, playerY, getX(), getY()) <= DEFAULT_INTERACTION_RANGE;
    }
}
