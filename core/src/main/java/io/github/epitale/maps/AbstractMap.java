package io.github.epitale.maps;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.maps.MapLayer;
import com.badlogic.gdx.maps.MapObject;
import com.badlogic.gdx.maps.objects.RectangleMapObject;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.maps.tiled.renderers.OrthogonalTiledMapRenderer;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Array;

import javax.sound.sampled.*;
import java.io.IOException;
import java.net.URL;

/**
 * Classe abstraite représentant une map
 * Gère collisions, portes, spawn et son
 */
public abstract class AbstractMap {

    protected TiledMap map;
    protected OrthogonalTiledMapRenderer renderer;

    protected Array<Rectangle> collisionRects = new Array<>();
    protected Array<Rectangle> doorRects = new Array<>();

    protected Vector2 spawnPoint = new Vector2(100, 100);

    // Son
    private Clip clip;
    private String soundPath;

    public AbstractMap(String mapPath, String soundPath) {
        map = new TmxMapLoader().load(mapPath);
        renderer = new OrthogonalTiledMapRenderer(map);
        this.soundPath = soundPath;

        loadCollisionObjects();
        loadDoorObjects();
        loadSound();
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

    // --- Son ---
    private void loadSound() {
        try {
            URL url = getClass().getResource("/" + soundPath);
            if (url == null) {
                Gdx.app.error("AbstractMap", "Fichier son non trouvé : " + soundPath);
                return;
            }
            AudioInputStream ais = AudioSystem.getAudioInputStream(url);
            clip = AudioSystem.getClip();
            clip.open(ais);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void playSound() {
        if (clip != null) {
            clip.setFramePosition(0);
            clip.start();
        }
    }

    public void loopSound() {
        if (clip != null) {
            clip.loop(Clip.LOOP_CONTINUOUSLY);
        }
    }

    public void stopSound() {
        if (clip != null) clip.stop();
    }

    public void dispose() {
        map.dispose();
        renderer.dispose();
        if (clip != null) clip.close();
    }

    /**
     * Gère la logique de la map : collisions, portes, etc.
     * À appeler dans GameScreen.update()
     * @param player le joueur
     */
    public void updateMapForPlayer(io.github.epitale.entity.Player player) {
        // Collisions
        Rectangle hitbox = player.getHitbox();
        float dx = player.getX() - hitbox.x;
        float dy = player.getY() - hitbox.y;

        // Vérification collisions X
        for (Rectangle rect : collisionRects) {
            if (hitbox.overlaps(rect)) {
                player.setPosition(new Vector2(player.getX() - dx, player.getY() - dy));
            }
        }

        // Vérification transitions portes
        for (Rectangle rect : doorRects) {
            if (hitbox.overlaps(rect)) {
                onDoorTriggered(player, rect);
            }
        }
    }

    /**
     * Méthode à implémenter par chaque map pour gérer la transition sur une porte
     */
    protected abstract void onDoorTriggered(io.github.epitale.entity.Player player, Rectangle doorRect);

    /**
     * Méthode abstraite update spécifique à chaque map
     */
    public abstract void update(float delta);
}
