package io.github.epitale.core;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.math.Matrix4;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests unitaires pour BaseScreen
 */
@DisplayName("Test de BaseScreen")
class BaseScreenTest {

    private TestScreen screen;
    private MockRenderer mockRenderer;

    private static class TestScreen extends BaseScreen {
        boolean updateCalled = false;
        boolean renderCalled = false;
        boolean cleanupCalled = false;

        public TestScreen(IRenderer renderer) {
            super(renderer);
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

    private static class MockRenderer implements IRenderer {
        @Override
        public void begin() {}

        @Override
        public void end() {}

        @Override
        public void draw(com.badlogic.gdx.graphics.Texture texture, float x, float y, float width, float height) {}

        @Override
        public void draw(Texture texture, int x, int y) {}

        @Override
        public void draw(com.badlogic.gdx.graphics.g2d.TextureRegion region, float x, float y, float width, float height) {}

        @Override
        public void drawText(com.badlogic.gdx.graphics.g2d.BitmapFont font, String text, float x, float y) {}

        @Override
        public void clear(float r, float g, float b, float a) {}

        @Override
        public void drawRect(float x, float y, float width, float height, float r, float g, float b, float a) {

        }

        @Override
        public void setProjectionMatrix(Matrix4 combined) {}

        @Override
        public void dispose() {}

        @Override
        public void drawRect(float x, float y, float width, float height) {}
    }

    @BeforeEach
    void setUp() {
        mockRenderer = new MockRenderer();
        screen = new TestScreen(mockRenderer);
    }

    @Test
    @DisplayName("L'écran devrait être inactif au démarrage")
    void testScreenStartsInactive() {
        assertFalse(screen.isActive());
    }

    @Test
    @DisplayName("onEnter() devrait activer l'écran")
    void testOnEnterActivatesScreen() {
        screen.onEnter();
        assertTrue(screen.isActive());
    }

    @Test
    @DisplayName("onExit() devrait désactiver l'écran")
    void testOnExitDeactivatesScreen() {
        screen.onEnter();
        screen.onExit();
        assertFalse(screen.isActive());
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
