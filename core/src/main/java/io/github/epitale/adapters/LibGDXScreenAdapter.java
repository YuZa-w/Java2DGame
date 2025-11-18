package io.github.epitale.adapters;

import com.badlogic.gdx.Screen;
import io.github.epitale.core.IScreen;

/**
 * Adaptateur qui permet d'utiliser nos IScreen avec LibGDX
 * C'est le seul fichier qui dépend directement de Screen (LibGDX)
 */
public class LibGDXScreenAdapter implements Screen {

    private final IScreen screen;

    public LibGDXScreenAdapter(IScreen screen) {
        this.screen = screen;
    }

    @Override
    public void show() {
        screen.onEnter();
    }

    @Override
    public void render(float delta) {
        screen.update(delta);
        screen.render();
    }

    @Override
    public void resize(int width, int height) {
        screen.resize(width, height);
    }

    @Override
    public void pause() {}

    @Override
    public void resume() {}

    @Override
    public void hide() {
        screen.onExit();
    }

    @Override
    public void dispose() {
        screen.cleanup();
    }
}
