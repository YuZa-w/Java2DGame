package io.github.epitale;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import io.github.epitale.adapters.LibGDXRenderer;
import io.github.epitale.adapters.LibGDXScreenAdapter;
import io.github.epitale.core.IRenderer;
import io.github.epitale.screens.MenuScreen;
import io.github.epitale.utils.SettingsManager;

public class Main extends Game {

    public SpriteBatch batch;
    private IRenderer renderer;

    @Override
    public void create() {
        batch = new SpriteBatch();
        renderer = new LibGDXRenderer(batch);

        SettingsManager.getInstance().applyResolution();

        MenuScreen menuScreen = new MenuScreen(this, renderer);
        LibGDXScreenAdapter adapter = new LibGDXScreenAdapter(menuScreen);

        setScreen(adapter);
    }

    @Override
    public void dispose() {
        renderer.dispose();
    }
}
