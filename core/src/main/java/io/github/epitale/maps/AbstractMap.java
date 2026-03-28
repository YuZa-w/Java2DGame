package io.github.epitale.maps;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;
import io.github.epitale.utils.SettingsManager;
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
 * base class for all game maps
 * handles loading, collisions, spawn points and map music
 */
public abstract class AbstractMap {

    private static final String COLLISIONS_LAYER = "Collisions";

    private TiledMap map;
    private OrthogonalTiledMapRenderer renderer;
    private Vector2 defaultSpawnPoint;
    private ObjectMap<MapEnum, Vector2> spawnPoints;
    private Array<Rectangle> collisionRectangles;

    private Music mapMusic;

    /**
     * creates a map with an optional music track
     *
     * @param mapPath path to the tmx map file
     * @param soundPath path to the music file (can be null)
     */
    public AbstractMap(String mapPath, String soundPath) {
        map = new TmxMapLoader().load(mapPath);
        renderer = new OrthogonalTiledMapRenderer(map);
        collisionRectangles = new Array<>();
        spawnPoints = new ObjectMap<>();

        loadCollisions();

        if (soundPath != null) {
            try {
                mapMusic = Gdx.audio.newMusic(Gdx.files.internal(soundPath));
            } catch (Exception e) {
                Gdx.app.error("AbstractMap", "error loading sound: " + soundPath, e);
            }
        }

        // default spawn at map center
        Integer tileWidthProp = map.getProperties().get("tilewidth", Integer.class);
        Integer tileHeightProp = map.getProperties().get("tileheight", Integer.class);
        int tileWidth = (tileWidthProp != null) ? tileWidthProp : 32;
        int tileHeight = (tileHeightProp != null) ? tileHeightProp : 32;
        Integer widthProp  = map.getProperties().get("width",  Integer.class);
        Integer heightProp = map.getProperties().get("height", Integer.class);
        int mapWidth  = (widthProp  != null ? widthProp  : 0) * tileWidth;
        int mapHeight = (heightProp != null ? heightProp : 0) * tileHeight;
        defaultSpawnPoint = new Vector2(mapWidth / 2f, mapHeight / 2f);
    }

    /**
     * creates a map without music
     *
     * @param mapPath path to the tmx map file
     */
    public AbstractMap(String mapPath) {
        this(mapPath, null);
    }

    /**
     * loads all collision rectangles from the "Collisions" layer of the map
     */
    private void loadCollisions() {
        if (map.getLayers().get(COLLISIONS_LAYER) == null) {
            Gdx.app.error("AbstractMap", "no 'Collisions' layer found");
            return;
        }

        MapObjects objects = map.getLayers().get(COLLISIONS_LAYER).getObjects();
        for (MapObject obj : objects) {
            if (obj instanceof RectangleMapObject) {
                Rectangle rect = ((RectangleMapObject) obj).getRectangle();
                collisionRectangles.add(rect);
            }
        }
    }

    /**
     * returns the spawn point based on the previous map
     *
     * @param fromMap previous visited map
     * @return spawn point configured for that transition, or default spawn
     */
    public Vector2 getSpawnPoint(MapEnum fromMap) {
        if (fromMap != null && spawnPoints.containsKey(fromMap)) {
            return spawnPoints.get(fromMap);
        }
        return defaultSpawnPoint;
    }

    /**
     * returns the default spawn point
     *
     * @return map center spawn point
     */
    public Vector2 getSpawnPoint() {
        return defaultSpawnPoint;
    }

    protected void setDefaultSpawnPoint(Vector2 point) {
        this.defaultSpawnPoint = point;
    }

    protected void addSpawnPoint(MapEnum fromMap, Vector2 point) {
        spawnPoints.put(fromMap, point);
    }

    /** plays the map music looping */
    public void loopSound() {
        if (mapMusic != null) {
            mapMusic.setLooping(true);
            mapMusic.setVolume(SettingsManager.getInstance().getVolume());
            mapMusic.play();
        }
    }

    /** stops the map music */
    public void stopSound() {
        if (mapMusic != null && mapMusic.isPlaying()) {
            mapMusic.stop();
        }
    }

    /** applies the given volume to the current music */
    public void setMusicVolume(float volume) {
        if (mapMusic != null) {
            mapMusic.setVolume(volume);
        }
    }

    /** @return the tiled map instance */
    public TiledMap getMap() {
        return map;
    }

    /** @return the map renderer */
    public OrthogonalTiledMapRenderer getRenderer() {
        return renderer;
    }

    /** @return tile width in pixels (read from map properties, default 32) */
    public int getTileWidth() {
        Integer v = map.getProperties().get("tilewidth", Integer.class);
        return (v != null) ? v : 32;
    }

    /** @return tile height in pixels (read from map properties, default 32) */
    public int getTileHeight() {
        Integer v = map.getProperties().get("tileheight", Integer.class);
        return (v != null) ? v : 32;
    }

    /** @return collision rectangles of the map */
    public Array<Rectangle> getCollisionRectangles() {
        return collisionRectangles;
    }

    /**
     * updates the map
     * @param delta time elapsed
     */
    public abstract void update(float delta);

    /** disposes map resources and music */
    public void dispose() {
        stopSound();
        map.dispose();
        if (renderer != null) renderer.dispose();
        if (mapMusic != null) mapMusic.dispose();
    }
}
