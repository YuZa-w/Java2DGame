package io.github.epitale;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import io.github.epitale.screens.MenuScreen;
import io.github.epitale.utils.SettingsManager;

public class Main extends Game {

    public SpriteBatch batch;

    @Override
    public void create() {
        batch = new SpriteBatch();
        SettingsManager.getInstance().applyResolution();
        // On lance directement le menu au démarrage
        setScreen(new MenuScreen(this));
    }

    @Override
    public void dispose() {
        batch.dispose();
    }
}

