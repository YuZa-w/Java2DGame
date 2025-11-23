package io.github.epitale.maps;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.maps.MapObject;
import com.badlogic.gdx.maps.MapObjects;
import com.badlogic.gdx.maps.objects.RectangleMapObject;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.maps.tiled.renderers.OrthogonalTiledMapRenderer;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.ObjectMap;

/**
 * Classe de base pour toutes les maps
 */
public abstract class AbstractMap {

    protected TiledMap map;
    protected OrthogonalTiledMapRenderer renderer;
    protected Vector2 defaultSpawnPoint;
    protected ObjectMap<MapEnum, Vector2> spawnPoints;
    protected Array<Rectangle> collisionRectangles;

    /**
     * Constructeur
     */
    public AbstractMap(String mapPath) {
        map = new TmxMapLoader().load(mapPath);
        renderer = new OrthogonalTiledMapRenderer(map);
        collisionRectangles = new Array<>();
        spawnPoints = new ObjectMap<>();

        loadCollisions();

        // Spawn par défaut au centre
        int mapWidth = map.getProperties().get("width", Integer.class) * 32;
        int mapHeight = map.getProperties().get("height", Integer.class) * 32;
        defaultSpawnPoint = new Vector2(mapWidth / 2f, mapHeight / 2f);
    }

    /**
     * Charge les rectangles de collision
     */
    private void loadCollisions() {
        if (map.getLayers().get("Collisions") == null) {
            Gdx.app.error("AbstractMap", "Pas de layer Collisions !");
            return;
        }

        MapObjects objects = map.getLayers().get("Collisions").getObjects();
        for (MapObject obj : objects) {
            if (obj instanceof RectangleMapObject) {
                Rectangle rect = ((RectangleMapObject) obj).getRectangle();
                collisionRectangles.add(rect);
            }
        }
    }

    /**
     * Récupère le spawn point selon la map d'origine
     */
    public Vector2 getSpawnPoint(MapEnum fromMap) {
        if (fromMap != null && spawnPoints.containsKey(fromMap)) {
            return spawnPoints.get(fromMap);
        }
        return defaultSpawnPoint;
    }

    public TiledMap getMap() {
        return map;
    }

    public OrthogonalTiledMapRenderer getRenderer() {
        return renderer;
    }

    public Array<Rectangle> getCollisionRectangles() {
        return collisionRectangles;
    }

    public abstract void update(float delta);

    public void dispose() {
        map.dispose();
    }
}
