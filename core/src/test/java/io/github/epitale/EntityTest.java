package io.github.epitale.entity;

import com.badlogic.gdx.math.Rectangle;
import io.github.epitale.core.IRenderer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests unitaires pour la classe Entity
 * Teste la logique des points de vie, dégâts et mort
 */
class EntityTest {

    private ConcreteEntity entity;

    private static class ConcreteEntity extends Entity {
        public ConcreteEntity(float x, float y, float width, float height, int hp, EntityType type) {
            super(x, y, width, height, hp, type);
        }

        @Override
        public void update(float delta) {
            // Implémentation vide pour les tests
        }

        @Override
        public void render(IRenderer renderer) {
            // Implémentation vide pour les tests
        }
    }

    @BeforeEach
    void setUp() {
        entity = new ConcreteEntity(100f, 200f, 50f, 50f, 100, EntityType.ENEMY);
    }

    @Test
    @DisplayName("L'entité doit être créée avec les bonnes valeurs initiales")
    void testEntityCreation() {
        assertEquals(100f, entity.getX());
        assertEquals(200f, entity.getY());
        assertEquals(50f, entity.getWidth());
        assertEquals(50f, entity.getHeight());
        assertEquals(100, entity.getCurrentHp());
        assertEquals(100, entity.getMaxHp());
        assertEquals(EntityType.ENEMY, entity.getType());
        assertFalse(entity.isDead());
    }

    @Test
    @DisplayName("takeDamage doit réduire les HP correctement")
    void testTakeDamage() {
        entity.takeDamage(30);
        assertEquals(70, entity.getCurrentHp());
        assertFalse(entity.isDead());
    }

    @Test
    @DisplayName("takeDamage ne doit pas descendre les HP en dessous de 0")
    void testTakeDamageNegative() {
        entity.takeDamage(150);
        assertEquals(0, entity.getCurrentHp());
        assertTrue(entity.isDead());
    }

    @Test
    @DisplayName("isDead doit retourner true quand HP = 0")
    void testIsDead() {
        assertFalse(entity.isDead());
        entity.takeDamage(100);
        assertTrue(entity.isDead());
    }

    @Test
    @DisplayName("Plusieurs dégâts consécutifs doivent s'accumuler")
    void testMultipleDamage() {
        entity.takeDamage(20);
        entity.takeDamage(30);
        entity.takeDamage(40);
        assertEquals(10, entity.getCurrentHp());
        assertFalse(entity.isDead());
    }

    @Test
    @DisplayName("setPosition doit modifier x, y et bounds")
    void testSetPosition() {
        entity.setPosition(500f, 600f);
        assertEquals(500f, entity.getX());
        assertEquals(600f, entity.getY());

        Rectangle bounds = entity.getBounds();
        assertEquals(500f, bounds.x);
        assertEquals(600f, bounds.y);
    }
}
