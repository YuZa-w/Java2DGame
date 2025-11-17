package io.github.epitale;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import io.github.epitale.screens.MenuScreen;
import io.github.epitale.utils.SettingsManager;

/**
 * Classe principale du jeu qui gère les différents écrans
 * Hérite de Game pour pouvoir changer facilement d'écran
 */
public class Main extends Game {
    public SpriteBatch batch;

    @Override
    public void create() {
        batch = new SpriteBatch();
        SettingsManager.getInstance().applyResolution();
        this.setScreen(new MenuScreen(this));
    }

    @Override
    public void dispose() {
        batch.dispose();
    }
}
