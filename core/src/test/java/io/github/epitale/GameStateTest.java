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

    @Test
    @DisplayName("L'enum devrait contenir exactement 7 états")
    void testNumberOfStates() {
        GameState[] states = GameState.values();
        assertEquals(7, states.length);
    }

    @Test
    @DisplayName("valueOf() devrait retourner le bon état")
    void testValueOf() {
        assertEquals(GameState.MENU, GameState.valueOf("MENU"));
        assertEquals(GameState.TUTORIAL, GameState.valueOf("TUTORIAL"));
        assertEquals(GameState.OPTIONS, GameState.valueOf("OPTIONS"));
        assertEquals(GameState.NOUVELLE_PARTIE, GameState.valueOf("NOUVELLE_PARTIE"));
        assertEquals(GameState.EXPLORATION, GameState.valueOf("EXPLORATION"));
        assertEquals(GameState.DIALOGUE, GameState.valueOf("DIALOGUE"));
        assertEquals(GameState.COMBAT, GameState.valueOf("COMBAT"));
    }

    @Test
    @DisplayName("Les noms des états devraient être corrects")
    void testStateNames() {
        assertEquals("MENU", GameState.MENU.name());
        assertEquals("TUTORIAL", GameState.TUTORIAL.name());
        assertEquals("OPTIONS", GameState.OPTIONS.name());
        assertEquals("NOUVELLE_PARTIE", GameState.NOUVELLE_PARTIE.name());
        assertEquals("EXPLORATION", GameState.EXPLORATION.name());
        assertEquals("DIALOGUE", GameState.DIALOGUE.name());
        assertEquals("COMBAT", GameState.COMBAT.name());
    }
}
