package io.github.epitale.core;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.Screen;
import io.github.epitale.Main;
import io.github.epitale.screens.PauseMenu;

/**
 * Classe de base pour tous les écrans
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

    protected void initPauseMenu(Main game) {
        if (pausable) {
            pauseMenu = new PauseMenu(game, this::resumeInputProcessor);
        }
    }

    protected abstract void resumeInputProcessor();

    protected void handlePauseInput() {
        if (pausable && Gdx.input.isKeyJustPressed(Input.Keys.ESCAPE)) {
            if (pauseMenu != null) {
                pauseMenu.toggle();
            }
        }
    }

    protected boolean isPaused() {
        return pauseMenu != null && pauseMenu.isVisible();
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
    }
}
