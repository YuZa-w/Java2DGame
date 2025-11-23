package io.github.epitale.adapters;

import com.badlogic.gdx.Screen;
import io.github.epitale.core.IScreen;

/**
 * adaptateur qui permet d utiliser un iscreen avec libgdx
 */
public class LibGDXScreenAdapter implements Screen {

    private final IScreen screen;

    /**
     * constructeur qui recupere l ecran a adapter
     *
     * @param screen instance de iscreen a utiliser
     */
    public LibGDXScreenAdapter(IScreen screen) {
        this.screen = screen;
    }

    /**
     * appele quand l ecran devient actif
     */
    @Override
    public void show() {
        screen.onEnter();
    }

    /**
     * met a jour et dessine l ecran
     *
     * @param delta temps ecoule depuis la derniere frame
     */
    @Override
    public void render(float delta) {
        screen.update(delta);
        screen.render();
    }

    /**
     * notifie l ecran d un changement de taille
     */
    @Override
    public void resize(int width, int height) {
        screen.resize(width, height);
    }

    /**
     * pause non utilisee
     */
    @Override
    public void pause() {}

    /**
     * resume non utilise
     */
    @Override
    public void resume() {}

    /**
     * appele quand l ecran est masque
     */
    @Override
    public void hide() {
        screen.onExit();
        screen.cleanup();
    }

    /**
     * libere les ressources de l ecran
     */
    @Override
    public void dispose() {
        screen.cleanup();
    }
}
