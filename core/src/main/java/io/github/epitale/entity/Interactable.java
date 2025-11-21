package io.github.epitale.entity;

/**
 * Interface pour les entités avec lesquelles on peut interagir
 */
public interface Interactable {

    /**
     * Déclenche l'interaction
     */
    void interact();

    /**
     * Vérifie si une position est assez proche pour interagir
     * @param x position X
     * @param y position Y
     * @return true si dans la portée, false sinon
     */
    boolean isInRange(float x, float y);
}
