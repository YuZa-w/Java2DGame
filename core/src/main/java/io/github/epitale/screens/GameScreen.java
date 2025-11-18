package io.github.epitale.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.maps.tiled.renderers.OrthogonalTiledMapRenderer;
import io.github.epitale.GameState;
import io.github.epitale.Main;
import io.github.epitale.core.BaseScreen;
import io.github.epitale.core.IRenderer;
import io.github.epitale.utils.GameStateManager;

/**
 * Écran de jeu principal (exploration)
 */
public class GameScreen extends BaseScreen {

    private final Main game;
    private BitmapFont font;
    private OrthographicCamera camera;
    private TiledMap map;
    private OrthogonalTiledMapRenderer mapRenderer;

    public GameScreen(Main game, IRenderer renderer) {
        super(renderer);
        this.game = game;
    }

    @Override
    public void onEnter() {
        super.onEnter();

        font = new BitmapFont();
        font.getData().setScale(2);

        camera = new OrthographicCamera();
        camera.setToOrtho(false, 800, 600);

        map = new TmxMapLoader().load("spawn.tmx");
        mapRenderer = new OrthogonalTiledMapRenderer(map);

        Gdx.input.setInputProcessor(null);
    }

    @Override
    public void update(float deltaTime) {
        if (Gdx.input.isKeyJustPressed(Input.Keys.D)) {
            GameStateManager.getInstance(game).setState(GameState.DIALOGUE);
            return;
        }

        if (Gdx.input.isKeyJustPressed(Input.Keys.ESCAPE)) {
            GameStateManager.getInstance(game).setState(GameState.MENU);
        }
    }

    @Override
    public void render() {
        renderer.clear(1, 1, 1, 1);

        camera.update();
        mapRenderer.setView(camera);
        mapRenderer.render();

        renderer.begin();
        renderer.drawText(font, "Écran de jeu", 100, 300);
        renderer.drawText(font, "La map Tiled est affichée ici", 100, 250);
        renderer.drawText(font, "Appuie sur ÉCHAP pour revenir au menu", 100, 200);
        renderer.drawText(font, "Appuie sur D pour tester le dialogue", 100, 150);
        renderer.end();
    }

    @Override
    public void resize(int width, int height) {
        camera.setToOrtho(false, width, height);
    }

    @Override
    public void cleanup() {
        if (font != null) font.dispose();
        if (map != null) map.dispose();
        if (mapRenderer != null) mapRenderer.dispose();
    }
}
