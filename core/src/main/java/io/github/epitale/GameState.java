package io.github.epitale;

public enum GameState {
    /**
     * État de menu principal
     */
    MENU,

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
