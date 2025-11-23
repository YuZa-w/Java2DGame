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
     * Charge une map et initialise collisions, portes et son
     */
    public void loadMap(MapEnum mapEnum) {
        // Dispose de l'ancienne map
        if (currentMap != null) {
            currentMap.stopSound();  // stop le son de l'ancienne map
        System.out.println("Chargement de la map : " + mapEnum);

        MapEnum previousMap = currentMapEnum;

            currentMap.dispose();
        }

        // Instancie la map correspondante
        switch (mapEnum) {
            case SPAWN -> currentMap = new Spawn();
            case VILLAGE -> currentMap = new Village();
            case UNDERGROUND -> currentMap = new Underground();
            case CONNEXION_PATH -> currentMap = new Connexion_path();
            case HOUSE1 -> currentMap = new House1();
            case HOUSE2 -> currentMap = new House2();
        }

        currentMapEnum = mapEnum;

        // Configure les portes
        setupDoorTargets();

        // Passe les collisions au Player
        player.setCollisions(currentMap.getCollisionRectangles());

        Vector2 spawn = currentMap.getSpawnPoint(previousMap);
        player.setPosition(spawn);

        // Lance le son de la nouvelle map en boucle
        currentMap.loopSound();
    }

    private void setupDoorTargets() {
        doorMapTargets.clear();

        if (currentMap.getMap().getLayers().get("Doors") == null) {
            return;
        }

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

    public void checkDoorTransitions() {
        if (currentMap == null) return;

        Rectangle playerRect = player.getHitbox();

        for (Rectangle rect : doorMapTargets.keys()) {
            if (rect.overlaps(playerRect)) {
                MapEnum targetMap = doorMapTargets.get(rect);
                pendingTransition = targetMap;
                break;
            }
        }
    }

    public void executePendingTransition() {
        if (pendingTransition != null) {
            MapEnum target = pendingTransition;
            pendingTransition = null;
            loadMap(target);
        }
    }

    public boolean hasTransition() {
        return pendingTransition != null;
    }

    public AbstractMap getCurrentMap() {
        return currentMap;
    }
}
