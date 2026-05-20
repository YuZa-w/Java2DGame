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
        assertNotNull(GameState.MENU, "MENU ne devrait pas être null");
        assertNotNull(GameState.TUTORIAL, "TUTORIAL ne devrait pas être null");
        assertNotNull(GameState.OPTIONS, "OPTIONS ne devrait pas être null");
        assertNotNull(GameState.EXPLORATION, "EXPLORATION ne devrait pas être null");
        assertNotNull(GameState.DIALOGUE, "DIALOGUE ne devrait pas être null");
        assertNotNull(GameState.COMBAT, "COMBAT ne devrait pas être null");
    }

    /**
     * Vérifie le nombre total d'états
     */
    @Test
    @DisplayName("L'enum doit contenir exactement 6 états")
    void testNumberOfStates() {
        GameState[] states = GameState.values();
        assertEquals(6, states.length,
            "GameState devrait avoir 6 états (MENU, TUTORIAL, OPTIONS, EXPLORATION, DIALOGUE, COMBAT)");
    }

    /**
     * Vérifie la conversion String -> GameState
     * Utile pour la sauvegarde/chargement d'état
     */
    @Test
    @DisplayName("valueOf() doit retourner le bon état")
    void testValueOf() {
        assertEquals(GameState.MENU, GameState.valueOf("MENU"));
        assertEquals(GameState.TUTORIAL, GameState.valueOf("TUTORIAL"));
        assertEquals(GameState.OPTIONS, GameState.valueOf("OPTIONS"));
        assertEquals(GameState.EXPLORATION, GameState.valueOf("EXPLORATION"));
        assertEquals(GameState.DIALOGUE, GameState.valueOf("DIALOGUE"));
        assertEquals(GameState.COMBAT, GameState.valueOf("COMBAT"));
    }

    /**
     * Vérifie les noms des états
     * S'assure que les noms sont en MAJUSCULES comme attendu
     */
    @Test
    @DisplayName("Les noms des états doivent être corrects")
    void testStateNames() {
        assertEquals("MENU", GameState.MENU.name());
        assertEquals("TUTORIAL", GameState.TUTORIAL.name());
        assertEquals("OPTIONS", GameState.OPTIONS.name());
        assertEquals("EXPLORATION", GameState.EXPLORATION.name());
        assertEquals("DIALOGUE", GameState.DIALOGUE.name());
        assertEquals("COMBAT", GameState.COMBAT.name());
    }
}
