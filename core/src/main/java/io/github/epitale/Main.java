package io.github.epitale;

import com.badlogic.gdx.Game;
import io.github.epitale.adapters.LibGDXRenderer;
import io.github.epitale.adapters.LibGDXScreenAdapter;
import io.github.epitale.core.IRenderer;
import io.github.epitale.screens.MenuScreen;
import io.github.epitale.utils.GameStateManager;
import io.github.epitale.utils.SettingsManager;

/**
 * Classe principale du jeu
 * C'est le point d'entrée, c'est elle qui démarre tout
 */
public class Main extends Game {

    private IRenderer renderer;

    /**
     * S'exécute au démarrage du jeu
     * Initialise le batch, le renderer et lance le menu principal
     */
    @Override
    public void create() {
        renderer = new LibGDXRenderer();

        // Initialiser le GameStateManager avec le renderer partagé
        GameStateManager.getInstance(this, renderer);

        SettingsManager.getInstance().applyResolution();

        MenuScreen menuScreen = new MenuScreen(this, renderer);
        LibGDXScreenAdapter adapter = new LibGDXScreenAdapter(menuScreen);

        setScreen(adapter);
    }

    /**
     * Appeler à la fermeture du jeu
     * Libère les ressources pour éviter les fuites mémoire
     */
    @Override
    public void dispose() {
        if (getScreen() != null) getScreen().dispose();
        renderer.dispose();
    }
}
