package io.github.epitale.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.maps.MapLayer;
import com.badlogic.gdx.maps.MapObject;
import com.badlogic.gdx.maps.objects.RectangleMapObject;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.maps.tiled.renderers.OrthogonalTiledMapRenderer;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.utils.Array;

import io.github.epitale.GameState;
import io.github.epitale.Main;
import io.github.epitale.core.BaseScreen;
import io.github.epitale.core.IRenderer;
import io.github.epitale.entity.Player;
import io.github.epitale.entity.Monster;
import io.github.epitale.utils.GameStateManager;

public class GameScreen extends BaseScreen {

    private final Main game;
    private BitmapFont font;
    private OrthographicCamera camera;
    private TiledMap map;
    private OrthogonalTiledMapRenderer mapRenderer;

    private Player player;
    private Monster monster;

    private Array<Rectangle> collisionRects;
    private Array<RectangleMapObject> doors;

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

        loadMap("Spawn.tmx");

        // Créer les entités
        player = new Player(100, 100);   // position initiale
        monster = new Monster(300, 100); // position initiale
    }

    /** Charge la map et initialise collisions + portes */
    private void loadMap(String mapName) {
        if (map != null) map.dispose();
        if (mapRenderer != null) mapRenderer.dispose();

        map = new TmxMapLoader().load(mapName);
        mapRenderer = new OrthogonalTiledMapRenderer(map);

        loadCollisions();
        loadDoors();
    }

    private void loadCollisions() {
        collisionRects = new Array<>();
        MapLayer layer = map.getLayers().get("Collisions");
        if (layer == null) return;

        for (MapObject obj : layer.getObjects()) {
            if (obj instanceof RectangleMapObject rectObj) {
                collisionRects.add(rectObj.getRectangle());
            }
        }
    }

    private void loadDoors() {
        doors = new Array<>();
        MapLayer layer = map.getLayers().get("Doors");
        if (layer == null) return;

        for (MapObject obj : layer.getObjects()) {
            if (obj instanceof RectangleMapObject rectObj) {
                doors.add(rectObj);
            }
        }
    }

    @Override
    public void update(float deltaTime) {
        // touches de test
        if (Gdx.input.isKeyJustPressed(Input.Keys.D)) {
            GameStateManager.getInstance(game).setState(GameState.DIALOGUE);
            return;
        }

        if (Gdx.input.isKeyJustPressed(Input.Keys.ESCAPE)) {
            GameStateManager.getInstance(game).setState(GameState.MENU);
            return;
        }

        // Mise à jour des entités
        player.update(deltaTime);
        monster.update(deltaTime);

        // Collisions pour le joueur
        checkCollisions();

        // Portes
        checkDoors();

        // Caméra centrée sur le joueur
        camera.position.set(player.getX(), player.getY(), 0);
        camera.update();
    }

    /** Vérifie collisions du joueur avec le layer Collisions */
    private void checkCollisions() {
        Rectangle playerBounds = player.getBounds();
        for (Rectangle rect : collisionRects) {
            if (playerBounds.overlaps(rect)) {
                player.undoMovement();
            }
        }
    }

    /** Vérifie si le joueur touche une porte et change de map */
    private void checkDoors() {
        Rectangle playerBounds = player.getBounds();
        for (RectangleMapObject door : doors) {
            Rectangle rect = door.getRectangle();

            if (playerBounds.overlaps(rect)) {
                String target = (String) door.getProperties().get("targetMap");
                float newX = (float) door.getProperties().get("targetX");
                float newY = (float) door.getProperties().get("targetY");

                loadMap(target);
                player.setPosition(newX, newY);
                return;
            }
        }
    }

    @Override
    public void render() {
        renderer.clear(1, 1, 1, 1);

        mapRenderer.setView(camera);
        mapRenderer.render();

        renderer.begin();
        // Rendu des entités
        player.render(renderer);
        monster.render(renderer);

        // Texte debug
        renderer.drawText(font, "Écran de jeu", 100, 300);
        renderer.drawText(font, "Appuie sur ÉCHAP pour revenir au menu", 100, 250);
        renderer.drawText(font, "Appuie sur D pour tester le dialogue", 100, 200);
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
        if (player != null) player = null;
        if (monster != null) monster = null;
    }
}
