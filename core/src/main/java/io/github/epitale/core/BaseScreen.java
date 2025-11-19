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

    @Override
    public void onEnter() {
        this.isActive = true;
    }

    @Override
    public void onExit() {
        this.isActive = false;
    }

    @Override
    public void resize(int width, int height) {}

    public boolean isActive() {
        return isActive;
    }

    // Méthodes obligatoires de Screen (par défaut vides)
    @Override public void show() {}
    @Override public void render(float delta) {}
    @Override public void pause() {}
    @Override public void resume() {}
    @Override public void hide() {}
    @Override public void dispose() {}
}
