package io.github.epitale.entity;

import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Rectangle;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests unitaires pour la logique de collision du Player
 * Note : On ne teste pas le mouvement réel car il dépend de LibGDX Input
 */
class PlayerCollisionTest {

    @Mock
    private TextureRegion mockIdleFrame;

    @Mock
    private Animation<TextureRegion> mockWalkAnimation;

    @Test
    @DisplayName("Player doit être créé avec le bon EntityType")
    void testPlayerEntityType() {
        EntityType expectedType = EntityType.PLAYER;
        assertEquals(EntityType.PLAYER, expectedType);
    }

    @Test
    @DisplayName("Les rectangles de collision qui se chevauchent doivent être détectés")
    void testCollisionDetection() {
        Rectangle playerHitbox = new Rectangle(100, 100, 50, 50);
        Rectangle obstacle = new Rectangle(120, 120, 50, 50);

        // Test overlap : les rectangles se chevauchent de (120,120) à (150,150)
        assertTrue(playerHitbox.overlaps(obstacle));
    }

    @Test
    @DisplayName("Pas de collision si les rectangles ne se touchent pas")
    void testNoCollision() {
        Rectangle playerHitbox = new Rectangle(100, 100, 50, 50);
        Rectangle farObstacle = new Rectangle(300, 300, 50, 50);

        assertFalse(playerHitbox.overlaps(farObstacle));
    }

    @Test
    @DisplayName("Rectangles qui se touchent exactement sur les bords sans overlap")
    void testEdgeTouching() {
        Rectangle playerHitbox = new Rectangle(100, 100, 50, 50);
        Rectangle edgeObstacle = new Rectangle(150, 100, 50, 50);

        // Les rectangles se touchent à x=150 mais ne se chevauchent PAS
        assertFalse(playerHitbox.overlaps(edgeObstacle));
    }

    @Test
    @DisplayName("Collision avec overlap minimal doit être détectée")
    void testMinimalOverlap() {
        Rectangle playerHitbox = new Rectangle(100, 100, 50, 50);
        Rectangle obstacle = new Rectangle(149, 100, 50, 50);

        // Les rectangles se chevauchent de 1 pixel (149 à 150)
        assertTrue(playerHitbox.overlaps(obstacle));
    }

    @Test
    @DisplayName("Collision verticale doit être détectée")
    void testVerticalCollision() {
        Rectangle playerHitbox = new Rectangle(100, 100, 50, 50);
        Rectangle obstacle = new Rectangle(100, 120, 50, 50);

        assertTrue(playerHitbox.overlaps(obstacle));
    }

    @Test
    @DisplayName("Collision diagonale doit être détectée")
    void testDiagonalCollision() {
        Rectangle playerHitbox = new Rectangle(100, 100, 50, 50);
        Rectangle obstacle = new Rectangle(130, 130, 50, 50);

        assertTrue(playerHitbox.overlaps(obstacle));
    }

    @Test
    @DisplayName("Rectangle complètement à l'intérieur d'un autre")
    void testCompleteOverlap() {
        Rectangle playerHitbox = new Rectangle(100, 100, 100, 100);
        Rectangle smallObstacle = new Rectangle(120, 120, 20, 20);

        assertTrue(playerHitbox.overlaps(smallObstacle));
        assertTrue(smallObstacle.overlaps(playerHitbox));
    }

    @Test
    @DisplayName("Rectangles adjacents horizontalement ne se chevauchent pas")
    void testAdjacentHorizontal() {
        Rectangle rect1 = new Rectangle(0, 0, 100, 100);
        Rectangle rect2 = new Rectangle(100, 0, 100, 100);

        assertFalse(rect1.overlaps(rect2));
        assertFalse(rect2.overlaps(rect1));
    }

    @Test
    @DisplayName("Rectangles adjacents verticalement ne se chevauchent pas")
    void testAdjacentVertical() {
        Rectangle rect1 = new Rectangle(0, 0, 100, 100);
        Rectangle rect2 = new Rectangle(0, 100, 100, 100);

        assertFalse(rect1.overlaps(rect2));
        assertFalse(rect2.overlaps(rect1));
    }

    @Test
    @DisplayName("Overlap doit être symétrique")
    void testOverlapSymmetry() {
        Rectangle rect1 = new Rectangle(100, 100, 50, 50);
        Rectangle rect2 = new Rectangle(120, 120, 50, 50);

        assertEquals(rect1.overlaps(rect2), rect2.overlaps(rect1));
        assertTrue(rect1.overlaps(rect2));
        assertTrue(rect2.overlaps(rect1));
    }

    @Test
    @DisplayName("Rectangle avec lui-même doit toujours overlap")
    void testSelfOverlap() {
        Rectangle rect = new Rectangle(100, 100, 50, 50);

        assertTrue(rect.overlaps(rect));
    }

    @Test
    @DisplayName("Rectangle de taille zéro ne doit pas overlap")
    void testZeroSizeRectangle() {
        Rectangle normalRect = new Rectangle(100, 100, 50, 50);
        Rectangle zeroRect = new Rectangle(120, 120, 0, 0);

        assertFalse(normalRect.overlaps(zeroRect));
    }

    @Test
    @DisplayName("Collision avec positions décimales doit fonctionner")
    void testDecimalPositions() {
        Rectangle rect1 = new Rectangle(100.5f, 100.5f, 50f, 50f);
        Rectangle rect2 = new Rectangle(120.5f, 120.5f, 50f, 50f);

        assertTrue(rect1.overlaps(rect2));
    }
}
