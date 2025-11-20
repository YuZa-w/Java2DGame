package io.github.epitale.adapters;

import com.badlogic.gdx.Screen;
import io.github.epitale.core.IScreen;

/**
 * Adaptateur qui permet d'utiliser nos IScreen avec LibGDX
 * C'est le seul fichier qui dépend directement de Screen (LibGDX)
 */
public class LibGDXScreenAdapter implements Screen {

    private final IScreen screen;

    /**
     * Constructeur
     * @param screen notre écran custom à adapter
     */
    public LibGDXScreenAdapter(IScreen screen) {
        this.screen = screen;
    }

    /**
     * Appelé quand l'écran devient visible
     */
    @Override
    public void show() {
        screen.onEnter();
    }

    /**
     * Appelé à chaque frame pour mettre à jour et dessiner
     * @param delta temps écoulé depuis la dernière frame
     */
    @Override
    public void render(float delta) {
        screen.update(delta);
        screen.render();
    }

    /**
     * Appelé quand on redimensionne la fenêtre
     * @param width nouvelle largeur
     * @param height nouvelle hauteur
     */
    @Override
    public void resize(int width, int height) {
        screen.resize(width, height);
    }

    /**
     * Appelé quand le jeu est mis en pause
     */
    @Override
    public void pause() {}

    /**
     * Appelé quand le jeu reprend
     */
    @Override
    public void resume() {}

    /**
     * Appelé quand l'écran n'est plus visible
     */
    @Override
    public void hide() {
        screen.onExit();
    }

    /**
     * Libère les ressources de l'écran
     */
    @Override
    public void dispose() {
        screen.cleanup();
    }
}
