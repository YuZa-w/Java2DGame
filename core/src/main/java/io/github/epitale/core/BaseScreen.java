package io.github.epitale.core;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.Screen;
import io.github.epitale.Main;
import io.github.epitale.screens.ui.PauseMenu;

/**
 * classe de base pour tous les ecrans du jeu
 * fournit la gestion du renderer, de l etat actif et du menu pause
 */
public abstract class BaseScreen implements IScreen, Screen {

    protected boolean isActive;
    protected IRenderer renderer;
    protected PauseMenu pauseMenu;
    protected boolean pausable;

    /**
     * constructeur de base pour un ecran
     *
     * @param renderer renderer utilise pour l affichage
     */
    public BaseScreen(IRenderer renderer) {
        this.isActive = false;
        this.renderer = renderer;
        this.pausable = true;
    }

    /**
     * initialise le menu pause si l ecran est pausible
     *
     * @param game instance du jeu principale
     */
    protected void initPauseMenu(Main game) {
        if (pausable) {
            pauseMenu = new PauseMenu(game, this::resumeInputProcessor);
        }
    }

    /**
     * doit reassigner l input processor une fois la pause fermee
     */
    protected abstract void resumeInputProcessor();

    /**
     * gere l input de pause via la touche echap
     */
    protected void handlePauseInput() {
        if (pausable && Gdx.input.isKeyJustPressed(Input.Keys.ESCAPE)) {
            if (pauseMenu != null) {
                pauseMenu.toggle();
            }
        }
    }

    /**
     * indique si l ecran est actuellement en pause
     *
     * @return true si la pause est active
     */
    protected boolean isPaused() {
        return pauseMenu != null && pauseMenu.isVisible();
    }

    /**
     * appele quand l ecran devient actif
     */
    @Override
    public void onEnter() {
        this.isActive = true;
    }

    /**
     * appele quand l ecran cesse d etre actif
     */
    @Override
    public void onExit() {
        this.isActive = false;
    }

    /**
     * notifie le changement de taille
     */
    @Override
    public void resize(int width, int height) {
        if (pauseMenu != null) {
            pauseMenu.resize(width, height);
        }
    }

    /**
     * @return true si l ecran est actif
     */
    public boolean isActive() {
        return isActive;
    }

    /**
     * desactive la fonctionnalite pause
     */
    protected void disablePause() {
        this.pausable = false;
    }

    @Override public void show() {}
    @Override public void render(float delta) {}
    @Override public void pause() {}
    @Override public void resume() {}
    @Override public void hide() {}

    /**
     * libere les ressources associees a l ecran
     */
    @Override
    public void dispose() {
        if (pauseMenu != null) {
            pauseMenu.dispose();
        }
    }
}
