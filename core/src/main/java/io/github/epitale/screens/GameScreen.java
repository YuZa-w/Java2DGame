package io.github.epitale.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.maps.tiled.renderers.OrthogonalTiledMapRenderer;
import io.github.epitale.utils.GameStateManager;
import io.github.epitale.Main;

/**
 * Écran de jeu principal
 */
public class GameScreen implements Screen {

    private final Main game;
    private BitmapFont font;

    private OrthographicCamera camera;
    private TiledMap map;
    private OrthogonalTiledMapRenderer mapRenderer;

    public GameScreen(Main game) {
        this.game = game;
    }

    /**
     * Appeler quand on arrive sur cet écran
     */
    @Override
    public void show() {

        font = new BitmapFont();
        font.getData().setScale(2);

        camera = new OrthographicCamera();
        camera.setToOrtho(false, 800, 600);

        map = new TmxMapLoader().load("spawn.tmx");
        mapRenderer = new OrthogonalTiledMapRenderer(map);
    }

    /**
     * Appeler à chaque frame
     * On vérifie si le joueur appuie sur ECHAP pour retourner au menu
     *
     * @param delta
     */
    @Override
    public void render(float delta) {
        if (Gdx.input.isKeyJustPressed(Input.Keys.ESCAPE)) {
            GameStateManager.getInstance(game).setState(io.github.epitale.GameState.MENU);
            this.dispose();
            return;
        }

        Gdx.gl.glClearColor(1, 1, 1, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        camera.update();
        mapRenderer.setView(camera);

        mapRenderer.render();

        game.batch.begin();
        font.draw(game.batch, "Écran de jeu", 100, 300);
        font.draw(game.batch, "La map Tiled est affichée ici", 100, 250);
        font.draw(game.batch, "Appuie sur ÉCHAP pour revenir au menu", 100, 200);
        game.batch.end();
    }

    @Override
    public void resize(int width, int height) {
        camera.setToOrtho(false, width, height);
    }

    @Override
    public void pause() {}

    @Override
    public void resume() {}

    @Override
    public void hide() {}

    @Override
    public void dispose() {
        font.dispose();
        map.dispose();
        mapRenderer.dispose();
    }
}
