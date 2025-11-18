package io.github.epitale;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests unitaires pour l'enum GameState
 * Vérifie que tous les états du jeu sont bien définis
 */
@DisplayName("Tests de GameState")
class GameStateTest {

    @Test
    @DisplayName("Tous les états devraient exister")
    void testAllStatesExist() {
        assertNotNull(GameState.MENU);
        assertNotNull(GameState.TUTORIAL);
        assertNotNull(GameState.OPTIONS);
        assertNotNull(GameState.NOUVELLE_PARTIE);
        assertNotNull(GameState.EXPLORATION);
        assertNotNull(GameState.DIALOGUE);
        assertNotNull(GameState.COMBAT);
    }
}
