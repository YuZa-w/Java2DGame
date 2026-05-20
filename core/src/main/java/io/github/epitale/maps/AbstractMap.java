package io.github.epitale.maps;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;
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

    protected TiledMap map;
    protected OrthogonalTiledMapRenderer renderer;
    protected Vector2 defaultSpawnPoint;
    protected ObjectMap<MapEnum, Vector2> spawnPoints;
    protected Array<Rectangle> collisionRectangles;

    private static Music activeMapMusic;
    private static String activeMapSoundPath;
    private Music mapMusic;
    private String soundPath;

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

        this.soundPath = soundPath;

        if (soundPath != null) {
            try {
                mapMusic = Gdx.audio.newMusic(Gdx.files.internal(soundPath));
                System.out.println("sound loaded: " + soundPath);
            } catch (Exception e) {
                System.err.println("error loading sound: " + soundPath);
                e.printStackTrace();
            }
        }

        int mapWidth = map.getProperties().get("width", Integer.class) * 32;
        int mapHeight = map.getProperties().get("height", Integer.class) * 32;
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
        if (map.getLayers().get("Collisions") == null) {
            Gdx.app.error("AbstractMap", "no 'Collisions' layer found");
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

    /** plays the map music once */
    public void playSound() {
        if (mapMusic != null) {
            activateMapMusic(false);
        }
    }

    /** plays the map music looping */
    public void loopSound() {
        if (mapMusic != null) {
            activateMapMusic(true);
        }
    }

    private void activateMapMusic(boolean looping) {
        if (activeMapMusic != null && soundPath != null && soundPath.equals(activeMapSoundPath)) {
            if (mapMusic != activeMapMusic) {
                mapMusic.dispose();
                mapMusic = activeMapMusic;
            }
            mapMusic.setLooping(looping);
            return;
        }

        if (activeMapMusic != null && activeMapMusic != mapMusic) {
            activeMapMusic.stop();
        }

        activeMapMusic = mapMusic;
        activeMapSoundPath = soundPath;
        mapMusic.setLooping(looping);
        if (!mapMusic.isPlaying()) {
            mapMusic.play();
        }
    }

    public static void restartActiveMapMusic() {
        if (activeMapMusic != null) {
            activeMapMusic.stop();
            activeMapMusic.play();
        }
    }

    /** stops the map music */
    public void stopSound() {
        if (mapMusic != null && mapMusic.isPlaying()) {
            mapMusic.stop();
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
        if (activeMapMusic == mapMusic) {
            activeMapMusic = null;
            activeMapSoundPath = null;
        }
        map.dispose();
        if (mapMusic != null) {
            mapMusic.dispose();
            mapMusic = null;
        }
    }
}
