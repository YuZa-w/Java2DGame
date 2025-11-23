package io.github.epitale.entity;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests unitaires pour les enums Direction et EntityType
 * Teste la logique des énumérations du jeu
 */
class DirectionAndEntityTypeTest {

    @Test
    @DisplayName("Direction enum doit contenir toutes les directions")
    void testDirectionEnum() {
        Direction[] directions = Direction.values();
        assertEquals(5, directions.length);

        assertTrue(java.util.Arrays.asList(directions).contains(Direction.UP));
        assertTrue(java.util.Arrays.asList(directions).contains(Direction.DOWN));
        assertTrue(java.util.Arrays.asList(directions).contains(Direction.LEFT));
        assertTrue(java.util.Arrays.asList(directions).contains(Direction.RIGHT));
        assertTrue(java.util.Arrays.asList(directions).contains(Direction.NONE));
    }

    @Test
    @DisplayName("Direction.valueOf doit retourner la bonne direction")
    void testDirectionValueOf() {
        assertEquals(Direction.UP, Direction.valueOf("UP"));
        assertEquals(Direction.DOWN, Direction.valueOf("DOWN"));
        assertEquals(Direction.LEFT, Direction.valueOf("LEFT"));
        assertEquals(Direction.RIGHT, Direction.valueOf("RIGHT"));
        assertEquals(Direction.NONE, Direction.valueOf("NONE"));
    }

    @Test
    @DisplayName("EntityType enum doit contenir tous les types")
    void testEntityTypeEnum() {
        EntityType[] types = EntityType.values();
        assertEquals(3, types.length);

        assertTrue(java.util.Arrays.asList(types).contains(EntityType.PLAYER));
        assertTrue(java.util.Arrays.asList(types).contains(EntityType.ENEMY));
        assertTrue(java.util.Arrays.asList(types).contains(EntityType.NPC));
    }

    @Test
    @DisplayName("EntityType.valueOf doit retourner le bon type")
    void testEntityTypeValueOf() {
        assertEquals(EntityType.PLAYER, EntityType.valueOf("PLAYER"));
        assertEquals(EntityType.ENEMY, EntityType.valueOf("ENEMY"));
        assertEquals(EntityType.NPC, EntityType.valueOf("NPC"));
    }

    @Test
    @DisplayName("Les enums doivent être immuables")
    void testEnumImmutability() {
        Direction direction = Direction.UP;
        EntityType type = EntityType.PLAYER;

        // Les enums sont toujours les mêmes instances
        assertSame(Direction.UP, direction);
        assertSame(EntityType.PLAYER, type);
    }

    @Test
    @DisplayName("Comparaison des enums doit fonctionner correctement")
    void testEnumComparison() {
        Direction dir1 = Direction.UP;
        Direction dir2 = Direction.UP;
        Direction dir3 = Direction.DOWN;

        assertEquals(dir1, dir2);
        assertNotEquals(dir1, dir3);

        assertTrue(dir1 == dir2);  // Même instance
        assertFalse(dir1 == dir3);  // Instances différentes
    }
}
