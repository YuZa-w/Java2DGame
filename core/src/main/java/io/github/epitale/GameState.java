package io.github.epitale;

/**
 * Différents états possibles du jeu
 * Permet de savoir dans quel écran on est
 */
public enum GameState {
    /**
     * État de menu principal
     */
    MENU,

    /**
     * État du tutoriel
     */
    TUTORIAL,

    /**
     * État des options (résolutions, volume, contrôles)
     */
    OPTIONS,

    /**
     * État d'exploration de la map
     */
    EXPLORATION,

    /**
     * État de dialogue avec un PNJ
     */
    DIALOGUE,

    /**
     * État de combat
     */
    COMBAT,

    /**
     * État de pause
     */
    PAUSE,
}
