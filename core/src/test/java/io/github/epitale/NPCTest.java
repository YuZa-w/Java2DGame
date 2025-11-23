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
 * Tests unitaires pour la classe NPC
 * Teste la logique d'interaction et de portée des PNJ
 */
class NPCTest {

    @Mock
    private Texture mockTexture;

    @Mock
    private IRenderer mockRenderer;

    private NPC npc;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        org.mockito.Mockito.when(mockTexture.getWidth()).thenReturn(32);
        org.mockito.Mockito.when(mockTexture.getHeight()).thenReturn(32);

        npc = new NPC(300f, 400f, mockTexture, "npc_greeting");
    }

    @Test
    @DisplayName("NPC doit être créé avec le bon dialogueId")
    void testNPCCreation() {
        assertEquals("npc_greeting", npc.getDialogueId());
        assertEquals(100, npc.getCurrentHp());
        assertEquals(EntityType.NPC, npc.getType());
    }

    @Test
    @DisplayName("NPC avec scale par défaut doit avoir dimensions x2")
    void testNPCDefaultScale() {
        assertEquals(64f, npc.getWidth());
        assertEquals(64f, npc.getHeight());
    }

    @Test
    @DisplayName("NPC avec scale personnalisé doit avoir les bonnes dimensions")
    void testNPCCustomScale() {
        NPC scaledNpc = new NPC(100f, 100f, mockTexture, "test", 3f);

        assertEquals(96f, scaledNpc.getWidth());
        assertEquals(96f, scaledNpc.getHeight());
    }

    @Test
    @DisplayName("isInRange doit retourner true quand le joueur est proche")
    void testIsInRange_Close() {
        assertTrue(npc.isInRange(320f, 420f));
    }

    @Test
    @DisplayName("isInRange doit retourner false quand le joueur est loin")
    void testIsInRange_Far() {
        assertFalse(npc.isInRange(500f, 600f));
    }

    @Test
    @DisplayName("isInRange doit fonctionner à la limite exacte")
    void testIsInRange_ExactBoundary() {
        assertTrue(npc.isInRange(380f, 400f));
    }

    @Test
    @DisplayName("isInRange doit retourner false juste au-delà de la limite")
    void testIsInRange_BeyondBoundary() {
        assertFalse(npc.isInRange(381f, 400f));
    }

    @Test
    @DisplayName("NPC doit implémenter Interactable")
    void testNPCImplementsInteractable() {
        assertTrue(npc instanceof Interactable);
    }

    @Test
    @DisplayName("NPC doit avoir une portée d'interaction de 80")
    void testNPCInteractionRange() {
        assertTrue(npc.isInRange(300f, 479f));   // 79 pixels
        assertTrue(npc.isInRange(300f, 480f));   // 80 pixels
        assertFalse(npc.isInRange(300f, 481f));  // 81 pixels
    }

    @Test
    @DisplayName("Plusieurs NPCs peuvent avoir le même dialogueId")
    void testMultipleNPCsSameDialogue() {
        NPC npc1 = new NPC(100f, 100f, mockTexture, "common_dialogue");
        NPC npc2 = new NPC(200f, 200f, mockTexture, "common_dialogue");

        assertEquals(npc1.getDialogueId(), npc2.getDialogueId());
        assertNotSame(npc1, npc2);
    }

    @Test
    @DisplayName("NPC ne doit pas bouger (statique)")
    void testNPCIsStatic() {
        float initialX = npc.getX();
        float initialY = npc.getY();

        npc.update(1.0f);

        assertEquals(initialX, npc.getX());
        assertEquals(initialY, npc.getY());
    }
}
