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
    public void resize(int width, int height) {
    }

    /**
     * Vérifie si l'écran est actif
     * @return true si actif, false sinon
     */
    public boolean isActive() {
        return isActive;
    }
}
