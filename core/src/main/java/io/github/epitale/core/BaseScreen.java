package io.github.epitale.core;

import com.badlogic.gdx.Screen;

/**
 * Classe de base pour tous les écrans
 * Contient la logique commune et le renderer
 */
public abstract class BaseScreen implements IScreen, Screen {

    protected boolean isActive;
    protected IRenderer renderer;

    public BaseScreen(IRenderer renderer) {
        this.isActive = false;
        this.renderer = renderer;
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
     * @param width nouvelle largeur
     * @param height nouvelle hauteur
     */
    @Override
    public void resize(int width, int height) {}

    /**
     * Vérifie si l'écran est actif
     * @return true si actif, false sinon
     */
    public boolean isActive() {
        return isActive;
    }

    @Override public void show() {}
    @Override public void render(float delta) {}
    @Override public void pause() {}
    @Override public void resume() {}
    @Override public void hide() {}
    @Override public void dispose() {}
}
