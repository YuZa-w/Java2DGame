package io.github.epitale;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import io.github.epitale.utils.GameStateManager;
import io.github.epitale.utils.SettingsManager;

/**
 * Classe principale du jeu
 * Ici que tout commence quand on lance le jeu
 */
public class Main extends Game {

    /**
     * SpriteBatch sert à dessiner les images/textures
     * On le rend public pour que les autres classes puissent l'utiliser
     */
    public SpriteBatch batch;

    /**
     * Appeler une seule fois au démarrage du jeu
     * On initialise tout ici
     */
    @Override
    public void create() {
        batch = new SpriteBatch();
        SettingsManager.getInstance().applyResolution();
        GameStateManager.getInstance(this).setState(GameState.MENU);
    }

    /**
     * Appeler quand on ferme le jeu
     * On libère la mémoire
     */
    @Override
    public void dispose() {
        batch.dispose();
    }
}
