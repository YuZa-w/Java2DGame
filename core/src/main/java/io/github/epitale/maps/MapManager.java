package io.github.epitale.maps;

import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.maps.MapObject;
import com.badlogic.gdx.maps.objects.RectangleMapObject;
import com.badlogic.gdx.utils.ObjectMap;
import io.github.epitale.entity.Player;

/**
 * Gère le chargement des maps, les collisions et les transitions via portes
 */
public class MapManager {

    private AbstractMap currentMap;
    private MapEnum currentMapEnum;
    private ObjectMap<Rectangle, MapEnum> doorMapTargets = new ObjectMap<>();
    private Player player;

    private MapEnum pendingTransition = null;

    public MapManager(Player player) {
        this.player = player;
    }

    /**
     * Charge une map et initialise collisions et portes
     */
    public void loadMap(MapEnum mapEnum) {
        System.out.println("Chargement de la map : " + mapEnum);

        MapEnum previousMap = currentMapEnum;

        if (currentMap != null) {
            currentMap.stopSound();
            currentMap.dispose();
        }

        switch (mapEnum) {
            case SPAWN -> currentMap = new Spawn();
            case VILLAGE -> currentMap = new Village();
            case UNDERGROUND -> currentMap = new Underground();
            case CONNEXION_PATH -> currentMap = new Connexion_path();
            case HOUSE1 -> currentMap = new House1();
            case HOUSE2 -> currentMap = new House2();
            case BOSS -> currentMap = new Boss();
            case BOSS_FIGHT -> currentMap = new Boss_fight();
        }

        currentMapEnum = mapEnum;

        setupDoorTargets();

        player.setCollisions(currentMap.getCollisionRectangles());

        Vector2 spawn = currentMap.getSpawnPoint(previousMap);
        player.setPosition(spawn);

        currentMap.loopSound();
    }

    /**
     * Stoppe la musique de la map actuelle
     */
    public void stopCurrentMapMusic() {
        if (currentMap != null) {
            currentMap.stopSound();
        }
    }

    /**
     * Libere la map actuelle et sa musique.
     */
    public void disposeCurrentMap() {
        if (currentMap != null) {
            currentMap.dispose();
            currentMap = null;
            currentMapEnum = null;
            doorMapTargets.clear();
            pendingTransition = null;
        }
    }

    /**
     * Récupère les rectangles des portes et les associe au MapEnum cible
     */
    private void setupDoorTargets() {
        doorMapTargets.clear();

        if (currentMap.getMap().getLayers().get("Doors") == null) return;

        for (MapObject obj : currentMap.getMap().getLayers().get("Doors").getObjects()) {
            if (obj instanceof RectangleMapObject rectObj) {
                Rectangle rect = rectObj.getRectangle();
                String targetName = obj.getName();
                if (targetName != null) {
                    try {
                        doorMapTargets.put(rect, MapEnum.valueOf(targetName));
                    } catch (IllegalArgumentException e) {
                        System.err.println("Map cible invalide : " + targetName);
                    }
                }
            }
        }
    }

    /**
     * Vérifie si le joueur touche une porte et marque la transition
     */
    public void checkDoorTransitions() {
        Rectangle playerRect = player.getHitbox();

        for (Rectangle rect : doorMapTargets.keys()) {
            if (rect.overlaps(playerRect)) {
                MapEnum targetMap = doorMapTargets.get(rect);
                pendingTransition = targetMap;
                break;
            }
        }
    }

    /**
     * Exécute la transition en attente
     */
    public void executePendingTransition() {
        if (pendingTransition != null) {
            MapEnum target = pendingTransition;
            pendingTransition = null;
            loadMap(target);
        }
    }

    /**
     * Récupère la transition en attente sans l'effacer
     */
    public MapEnum getPendingTransition() {
        return pendingTransition;
    }

    public void cancelPendingTransition() {
        pendingTransition = null;
    }

    public boolean hasTransition() {
        return pendingTransition != null;
    }

    public AbstractMap getCurrentMap() {
        return currentMap;
    }
}
