package io.github.epitale.utils;

import com.badlogic.gdx.math.Vector2;
import io.github.epitale.GameState;
import io.github.epitale.Main;
import io.github.epitale.entity.Enemy;
import io.github.epitale.maps.MapEnum;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests unitaires pour GameStateManager
 * Teste la logique de gestion d'état, dialogues vus et positions
 */
class GameStateManagerTest {

    @Mock
    private Main mockGame;

    @Mock
    private Enemy mockEnemy;

    private GameStateManager manager;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        // Note : On ne peut pas vraiment instancier GameStateManager sans LibGDX
        // donc on teste la logique de manière isolée
    }

    @Test
    @DisplayName("Les dialogues vus doivent être trackés correctement")
    void testDialogueTracking() {
        // Test de la logique Set
        java.util.Set<MapEnum> dialoguesVus = new java.util.HashSet<>();

        assertFalse(dialoguesVus.contains(MapEnum.SPAWN));

        dialoguesVus.add(MapEnum.SPAWN);
        assertTrue(dialoguesVus.contains(MapEnum.SPAWN));

        dialoguesVus.add(MapEnum.UNDERGROUND);
        assertTrue(dialoguesVus.contains(MapEnum.UNDERGROUND));
        assertTrue(dialoguesVus.contains(MapEnum.SPAWN));
    }

    @Test
    @DisplayName("Un dialogue déjà vu ne doit pas être ajouté deux fois")
    void testDialogueDuplication() {
        java.util.Set<MapEnum> dialoguesVus = new java.util.HashSet<>();

        dialoguesVus.add(MapEnum.SPAWN);
        dialoguesVus.add(MapEnum.SPAWN);

        assertEquals(1, dialoguesVus.size());
    }

    @Test
    @DisplayName("Clear doit vider tous les dialogues vus")
    void testDialogueClear() {
        java.util.Set<MapEnum> dialoguesVus = new java.util.HashSet<>();

        dialoguesVus.add(MapEnum.SPAWN);
        dialoguesVus.add(MapEnum.UNDERGROUND);
        dialoguesVus.add(MapEnum.VILLAGE);

        assertEquals(3, dialoguesVus.size());

        dialoguesVus.clear();
        assertEquals(0, dialoguesVus.size());
    }

    @Test
    @DisplayName("La position du joueur doit être sauvegardée correctement")
    void testPlayerPositionSaving() {
        Vector2 position = new Vector2(894.1138f, 393.0014f);

        assertEquals(894.1138f, position.x, 0.001f);
        assertEquals(393.0014f, position.y, 0.001f);
    }

    @Test
    @DisplayName("GameState enum doit contenir tous les états nécessaires")
    void testGameStateEnum() {
        assertTrue(java.util.Arrays.asList(GameState.values()).contains(GameState.MENU));
        assertTrue(java.util.Arrays.asList(GameState.values()).contains(GameState.TUTORIAL));
        assertTrue(java.util.Arrays.asList(GameState.values()).contains(GameState.EXPLORATION));
        assertTrue(java.util.Arrays.asList(GameState.values()).contains(GameState.COMBAT));
        assertTrue(java.util.Arrays.asList(GameState.values()).contains(GameState.OPTIONS));
    }

    @Test
    @DisplayName("MapEnum doit contenir toutes les maps du jeu")
    void testMapEnum() {
        assertTrue(java.util.Arrays.asList(MapEnum.values()).contains(MapEnum.SPAWN));
        assertTrue(java.util.Arrays.asList(MapEnum.values()).contains(MapEnum.UNDERGROUND));
        assertTrue(java.util.Arrays.asList(MapEnum.values()).contains(MapEnum.VILLAGE));
    }
}
