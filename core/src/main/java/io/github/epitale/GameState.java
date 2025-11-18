package io.github.epitale;

/**
 * Différents états possible du jeu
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
     * État de nouvelle partie
     */
    NOUVELLE_PARTIE,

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
    COMBAT
}
