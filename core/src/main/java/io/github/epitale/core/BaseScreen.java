package io.github.epitale.core;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.Screen;
import io.github.epitale.Main;
import io.github.epitale.screens.OptionsOverlay;
import io.github.epitale.screens.PauseMenu;

/**
 * Classe de base pour tous les écrans
 */
public abstract class BaseScreen implements IScreen, Screen {

    protected boolean isActive;
    protected IRenderer renderer;
    protected PauseMenu pauseMenu;
    protected OptionsOverlay optionsOverlay;
    protected boolean pausable;

    public BaseScreen(IRenderer renderer) {
        this.isActive = false;
        this.renderer = renderer;
        this.pausable = true;
    }

    /**
     * Initialise le menu pause
     */
    protected void initPauseMenu(Main game) {
        if (pausable) {
            pauseMenu = new PauseMenu(game, this::resumeInputProcessor, this::openOptionsOverlay);
            optionsOverlay = new OptionsOverlay(this::onOptionsClose);
        }
    }

    /**
     * Appelé quand on ferme l'overlay options
     * ← AJOUTÉ
     */
    private void onOptionsClose() {
        if (pauseMenu != null) {
            pauseMenu.show();
        }
    }

    /**
     * Ouvre l'overlay des options depuis la pause
     * ← AJOUTÉ
     */
    public void openOptionsOverlay() {
        if (optionsOverlay != null) {
            // Cache le menu pause
            if (pauseMenu != null) {
                pauseMenu.hide();
            }
            // Affiche les options
            optionsOverlay.show();
        }
    }

    /**
     * Restaure l'input processor de l'écran
     */
    protected abstract void resumeInputProcessor();

    /**
     * Gère la touche ESC pour la pause
     */
    protected void handlePauseInput() {
        if (pausable && Gdx.input.isKeyJustPressed(Input.Keys.ESCAPE)) {
            if (optionsOverlay != null && optionsOverlay.isVisible()) {
                optionsOverlay.hide();
                return;
            }
            if (pauseMenu != null) {
                pauseMenu.toggle();
            }
        }
    }

    /**
     * Vérifie si le jeu est en pause ou si options ouvert
     */
    protected boolean isPaused() {
        return (pauseMenu != null && pauseMenu.isVisible()) ||
            (optionsOverlay != null && optionsOverlay.isVisible());
    }

    @Override
    public void onEnter() {
        this.isActive = true;
    }

    @Override
    public void onExit() {
        this.isActive = false;
    }

    @Override
    public void resize(int width, int height) {
        if (pauseMenu != null) {
            pauseMenu.resize(width, height);
        }
        if (optionsOverlay != null) { //
            optionsOverlay.resize(width, height);
        }
    }

    public boolean isActive() {
        return isActive;
    }

    protected void disablePause() {
        this.pausable = false;
    }

    @Override public void show() {}
    @Override public void render(float delta) {}
    @Override public void pause() {}
    @Override public void resume() {}
    @Override public void hide() {}
    @Override public void dispose() {
        if (pauseMenu != null) {
            pauseMenu.dispose();
        }
        if (optionsOverlay != null) {
            optionsOverlay.dispose();
        }
    }
}
