package io.github.epitale;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests unitaires pour l'enum GameState
 * Vérifie que tous les états du jeu sont correctement définis
 */
@DisplayName("Test de GameState")
class GameStateTest {

    /**
     * Vérifie que tous les états essentiels existent
     */
    @Test
    @DisplayName("Tous les états du jeu doivent exister")
    void testAllStatesExist() {
        assertNotNull(GameState.MENU,        "MENU ne devrait pas être null");
        assertNotNull(GameState.OPTIONS,     "OPTIONS ne devrait pas être null");
        assertNotNull(GameState.EXPLORATION, "EXPLORATION ne devrait pas être null");
        assertNotNull(GameState.COMBAT,      "COMBAT ne devrait pas être null");
        assertNotNull(GameState.END,         "END ne devrait pas être null");
    }

    /**
     * Vérifie le nombre total d'états
     */
    @Test
    @DisplayName("L'enum doit contenir exactement 5 états")
    void testNumberOfStates() {
        GameState[] states = GameState.values();
        assertEquals(5, states.length,
            "GameState devrait avoir 5 états (MENU, OPTIONS, EXPLORATION, COMBAT, END)");
    }

    /**
     * Vérifie la conversion String -> GameState
     */
    @Test
    @DisplayName("valueOf() doit retourner le bon état")
    void testValueOf() {
        assertEquals(GameState.MENU,        GameState.valueOf("MENU"));
        assertEquals(GameState.OPTIONS,     GameState.valueOf("OPTIONS"));
        assertEquals(GameState.EXPLORATION, GameState.valueOf("EXPLORATION"));
        assertEquals(GameState.COMBAT,      GameState.valueOf("COMBAT"));
        assertEquals(GameState.END,         GameState.valueOf("END"));
    }

    /**
     * Vérifie les noms des états
     */
    @Test
    @DisplayName("Les noms des états doivent être corrects")
    void testStateNames() {
        assertEquals("MENU",        GameState.MENU.name());
        assertEquals("OPTIONS",     GameState.OPTIONS.name());
        assertEquals("EXPLORATION", GameState.EXPLORATION.name());
        assertEquals("COMBAT",      GameState.COMBAT.name());
        assertEquals("END",         GameState.END.name());
    }
}
