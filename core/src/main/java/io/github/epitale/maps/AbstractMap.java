package io.github.epitale.maps;

import com.badlogic.gdx.maps.MapLayer;
import com.badlogic.gdx.maps.MapObject;
import com.badlogic.gdx.maps.objects.RectangleMapObject;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.maps.tiled.renderers.OrthogonalTiledMapRenderer;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Array;


public abstract class AbstractMap {

    protected TiledMap map;
    protected OrthogonalTiledMapRenderer renderer;

    protected Array<Rectangle> collisionRects = new Array<>();
    protected Array<Rectangle> doorRects = new Array<>();

    protected Vector2 spawnPoint = new Vector2(100, 100); // valeur par défaut

    public AbstractMap(String path) {
        map = new TmxMapLoader().load(path);
        renderer = new OrthogonalTiledMapRenderer(map);

        loadCollisionObjects();
        loadDoorObjects();
    }

    private void loadCollisionObjects() {
        MapLayer layer = map.getLayers().get("Collisions");
        if (layer == null) return;

        for (MapObject obj : layer.getObjects()) {
            if (obj instanceof RectangleMapObject rectObj) {
                collisionRects.add(rectObj.getRectangle());
            }
        }
    }

    private void loadDoorObjects() {
        MapLayer layer = map.getLayers().get("Doors");
        if (layer == null) return;

        for (MapObject obj : layer.getObjects()) {
            if (obj instanceof RectangleMapObject rectObj) {
                doorRects.add(rectObj.getRectangle());
            }
        }
    }

    public Array<Rectangle> getCollisionRectangles() {
        return collisionRects;
    }

    public Array<Rectangle> getDoorRectangles() {
        return doorRects;
    }

    public TiledMap getMap() {
        return map;
    }

    public OrthogonalTiledMapRenderer getRenderer() {
        return renderer;
    }

    public Vector2 getSpawnPoint() {
        return spawnPoint;
    }

    public Vector2 getDoorSpawn(String doorName) {
        MapObject obj = map.getLayers().get("Spawns").getObjects().get(doorName);
        if (obj instanceof RectangleMapObject rectObj) {
            Rectangle rect = rectObj.getRectangle();
            return new Vector2(rect.x, rect.y);
        }
        return new Vector2(spawnPoint); // fallback
    }


    public abstract void update(float delta);

    public void dispose() {
        map.dispose();
        renderer.dispose();
    }
}
