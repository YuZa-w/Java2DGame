package io.github.epitale.entity;

import com.badlogic.gdx.graphics.Texture;
import io.github.epitale.core.IRenderer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests unitaires pour la classe Enemy
 * Teste la logique de portée d'interaction et l'identification du boss
 */
class EnemyTest {

    @Mock
    private Texture mockTexture;

    @Mock
    private IRenderer mockRenderer;

    private Enemy enemy;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        org.mockito.Mockito.when(mockTexture.getWidth()).thenReturn(100);
        org.mockito.Mockito.when(mockTexture.getHeight()).thenReturn(100);

        enemy = new Enemy(500f, 500f, mockTexture, 50, "boss1");
    }

    @Test
    @DisplayName("Enemy doit être créé avec le bon bossId")
    void testEnemyCreation() {
        assertEquals("boss1", enemy.getBossId());
        assertEquals("boss1", enemy.getDialogueId());
        assertEquals(50, enemy.getCurrentHp());
        assertEquals(EntityType.ENEMY, enemy.getType());
    }

    @Test
    @DisplayName("isInRange doit retourner true si le joueur est proche")
    void testIsInRange_PlayerClose() {
        assertTrue(enemy.isInRange(520f, 520f));
    }

    @Test
    @DisplayName("isInRange doit retourner false si le joueur est loin")
    void testIsInRange_PlayerFar() {
        assertFalse(enemy.isInRange(700f, 700f));
    }

    @Test
    @DisplayName("isInRange doit retourner true à la limite exacte")
    void testIsInRange_ExactLimit() {
        assertTrue(enemy.isInRange(580f, 500f));
    }

    @Test
    @DisplayName("isInRange doit retourner false juste au-delà de la limite")
    void testIsInRange_JustBeyondLimit() {
        assertFalse(enemy.isInRange(581f, 500f));
    }

    @Test
    @DisplayName("Enemy avec scale personnalisé doit avoir les bonnes dimensions")
    void testEnemyWithCustomScale() {
        Enemy scaledEnemy = new Enemy(100f, 100f, mockTexture, 75, "boss2", 0.5f);

        assertEquals(50f, scaledEnemy.getWidth());
        assertEquals(50f, scaledEnemy.getHeight());
        assertEquals("boss2", scaledEnemy.getBossId());
    }

    @Test
    @DisplayName("Enemy doit pouvoir prendre des dégâts")
    void testEnemyTakeDamage() {
        enemy.takeDamage(20);
        assertEquals(30, enemy.getCurrentHp());
        assertFalse(enemy.isDead());

        enemy.takeDamage(30);
        assertEquals(0, enemy.getCurrentHp());
        assertTrue(enemy.isDead());
    }
}
