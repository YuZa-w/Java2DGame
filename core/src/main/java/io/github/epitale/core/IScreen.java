package io.github.epitale.core;

/**
 * Interface pour un écran de jeu
 * Indépendante des frameworks
 */
public interface IScreen {

    /**
     * Appeler quand l'écran devient actif
     */
    void onEnter();

    /**
     * Appeler quand l'écran devient inactif
     */
    void onExit();

    /**
     * Met à jour la logique de l'écran
     * @param deltaTime
     */
    void update(float deltaTime);

    /**
     * Dessine l'écran
     */
    void render();

    /**
     * Redimensionne l'écran
     * @param width nouvelle largeur
     * @param height nouvelle hauteur
     */
    void resize(int width, int height);

    /**
     * Libère les ressources (textures, sons, etc.)
     */
    void cleanup();
}
