package io.github.epitale.core;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.Screen;
import io.github.epitale.Main;
import io.github.epitale.screens.PauseMenu;

/**
 * Classe de base pour tous les écrans
 * Contient la logique commune et le renderer
 */
public abstract class BaseScreen implements IScreen, Screen {

    protected boolean isActive;
    protected IRenderer renderer;
    protected PauseMenu pauseMenu;
    protected boolean pausable;

    public BaseScreen(IRenderer renderer) {
        this.isActive = false;
        this.renderer = renderer;
        this.pausable = true;
    }

    /**
     * Initialise le menu pause
     * @param game l'instance du jeu
     */
    protected void initPauseMenu(Main game) {
        if (pausable) {
            pauseMenu = new PauseMenu(game, this::resumeInputProcessor);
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
            if (pauseMenu != null) {
                pauseMenu.toggle();
            }
        }
    }

    /**
     * Vérifie si le jeu est en pause
     */
    protected boolean isPaused() {
        return pauseMenu != null && pauseMenu.isVisible();
    }

    /**
     * Appelé quand l'écran devient actif
     */
    @Override
    public void onEnter() {
        this.isActive = true;
    }

    /**
     * Appelé quand l'écran devient inactif
     */
    @Override
    public void onExit() {
        this.isActive = false;
    }

    /**
     * Appelé quand on redimensionne la fenêtre
     */
    @Override
    public void resize(int width, int height) {
        if (pauseMenu != null) {
            pauseMenu.resize(width, height);
        }
    }

    public boolean isActive() {
        return isActive;
    }

    /**
     * Désactive la pause pour cet écran
     */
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
    }
}
