package io.github.epitale.core;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.math.Matrix4;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests unitaires pour BaseScreen
 * Vérifie le cycle de vie d'un écran de jeu
 */
@DisplayName("Test de BaseScreen")
class BaseScreenTest {

    private TestScreen screen;
    private MockRenderer mockRenderer;

    /**
     * Écran de test qui étend BaseScreen
     */
    private static class TestScreen extends BaseScreen {
        boolean updateCalled = false;
        boolean renderCalled = false;
        boolean cleanupCalled = false;
        boolean resumeInputCalled = false;

        public TestScreen(IRenderer renderer) {
            super(renderer);
        }

        @Override
        protected void resumeInputProcessor() {
            resumeInputCalled = true;
        }

        @Override
        public void update(float deltaTime) {
            updateCalled = true;
        }

        @Override
        public void render() {
            renderCalled = true;
        }

        @Override
        public void cleanup() {
            cleanupCalled = true;
        }
    }

    /**
     * Mock Renderer qui ne fait rien
     */
    private static class MockRenderer implements IRenderer {
        boolean disposed = false;

        @Override
        public void begin() {}

        @Override
        public void end() {}

        @Override
        public void draw(Texture texture, float x, float y, float width, float height) {}

        @Override
        public void draw(Texture texture, int x, int y) {}

        @Override
        public void draw(TextureRegion region, float x, float y, float width, float height) {}

        @Override
        public void drawText(BitmapFont font, String text, float x, float y) {}

        @Override
        public void clear(float r, float g, float b, float a) {}

        @Override
        public void drawRect(float x, float y, float width, float height, float r, float g, float b, float a) {}

        @Override
        public void drawRect(float x, float y, float width, float height) {}

        @Override
        public Batch getSpriteBatch() {
            return null;
        }

        @Override
        public void setProjectionMatrix(Matrix4 combined) {}

        @Override
        public void dispose() {
            disposed = true;
        }
    }

    @BeforeEach
    void setUp() {
        mockRenderer = new MockRenderer();
        screen = new TestScreen(mockRenderer);
    }

    @AfterEach
    void tearDown() {
        if (screen != null) {
            screen.dispose();
            screen = null;
        }
        mockRenderer = null;
    }

    @Test
    @DisplayName("Un écran devrait être inactif au démarrage")
    void testScreenStartsInactive() {
        assertFalse(screen.isActive(),
            "Un écran nouvellement créé devrait être inactif");
    }

    @Test
    @DisplayName("onEnter() devrait activer l'écran")
    void testOnEnterActivatesScreen() {
        screen.onEnter();
        assertTrue(screen.isActive(),
            "L'écran devrait être actif après onEnter()");
    }

    @Test
    @DisplayName("onExit() devrait désactiver l'écran")
    void testOnExitDeactivatesScreen() {
        screen.onEnter();
        screen.onExit();
        assertFalse(screen.isActive(),
            "L'écran devrait être inactif après onExit()");
    }

    @Test
    @DisplayName("update() devrait être exécutée")
    void testUpdateIsCalled() {
        screen.update(0.016f);
        assertTrue(screen.updateCalled,
            "update() devrait être appelée");
    }

    @Test
    @DisplayName("render() devrait être exécutée")
    void testRenderIsCalled() {
        screen.render();
        assertTrue(screen.renderCalled,
            "render() devrait être appelée");
    }

    @Test
    @DisplayName("cleanup() devrait être exécutée")
    void testCleanupIsCalled() {
        screen.cleanup();
        assertTrue(screen.cleanupCalled,
            "cleanup() devrait être appelée");
    }

    @Test
    @DisplayName("Le cycle de vie complet devrait fonctionner")
    void testFullLifecycle() {
        assertFalse(screen.isActive());

        screen.onEnter();
        assertTrue(screen.isActive());

        screen.update(0.016f);
        assertTrue(screen.updateCalled);

        screen.render();
        assertTrue(screen.renderCalled);

        screen.onExit();
        assertFalse(screen.isActive());

        screen.cleanup();
        assertTrue(screen.cleanupCalled);
    }
}
