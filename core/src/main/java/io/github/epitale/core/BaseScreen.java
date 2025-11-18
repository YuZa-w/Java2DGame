package io.github.epitale.core;

/**
 * Classe de base pour tous les écrans
 * Contient la logique commune et le renderer
 */
public abstract class BaseScreen implements IScreen {

    protected boolean isActive;
    protected IRenderer renderer;

    /**
     * Constructeur avec le renderer
     * @param renderer le moteur de rendu à utiliser
     */
    public BaseScreen(IRenderer renderer) {
        this.isActive = false;
        this.renderer = renderer;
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
    }

    public boolean isActive() {
        return isActive;
    }
}
