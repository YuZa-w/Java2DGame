package io.github.epitale.screens;

import io.github.epitale.Main;
import io.github.epitale.core.BaseScreen;
import io.github.epitale.core.IRenderer;

/**
 * Écran de combat
 */
public class FightScreen extends BaseScreen {

    private final Main game;

    public FightScreen(Main game, IRenderer renderer) {
        super(renderer);
        this.game = game;
    }

    @Override
    public void onEnter() {
        super.onEnter();
        System.out.println("=== COMBAT COMMENCE ===");

        initPauseMenu(game);
    }

    @Override
    protected void resumeInputProcessor() {
        // Pas de stage
    }

    @Override
    public void update(float deltaTime) {
        handlePauseInput();

        if (isPaused()) {
            pauseMenu.update(deltaTime);
            optionsOverlay.update(deltaTime);
            return;
        }
    }

    @Override
    public void render() {
        renderer.clear(0, 0, 0, 1);

        if (pauseMenu != null) {
            pauseMenu.render();
        }

        if (optionsOverlay != null) {
            optionsOverlay.render();
        }
    }

    @Override
    public void resize(int width, int height) {
        super.resize(width, height);
    }

    @Override
    public void cleanup() {
        if (pauseMenu != null) {
            pauseMenu.dispose();
        }
        if (optionsOverlay != null) {
            optionsOverlay.dispose();
        }
    }
}
