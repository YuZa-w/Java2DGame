package io.github.epitale.maps;

import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.utils.ObjectMap;
import com.badlogic.gdx.maps.MapObject;
import com.badlogic.gdx.maps.objects.RectangleMapObject;
import com.badlogic.gdx.utils.Array;

public class MapManager {

    private AbstractMap currentMap;
    private ObjectMap<Rectangle, MapEnum> doorMapTargets = new ObjectMap<>();
    private Array<Rectangle> collisionRectangles = new Array<>();

    public void loadMap(MapEnum selected) {

        // décharge ancienne map
        if (currentMap != null)
            currentMap.dispose();

        // charge la nouvelle
        switch (selected) {
            case SPAWN -> currentMap = new Spawn();
            case VILLAGE -> currentMap = new Village();
            case UNDERGROUND -> currentMap = new Underground();
            case CONNEXION_PATH -> currentMap = new Connexion_path();
            case HOUSE1 -> currentMap = new House1();
            case HOUSE2 -> currentMap = new House2();
        }

        setupDoorTargets();
        setupCollisions();
    }

    private void setupDoorTargets() {
        doorMapTargets.clear();

        for (MapObject obj : currentMap.getMap().getLayers().get("Doors").getObjects()) {
            if (obj instanceof RectangleMapObject rectObj) {
                Rectangle rect = rectObj.getRectangle();
                String targetMapName = obj.getName(); // doit correspondre à MapEnum
                if (targetMapName != null) {
                    doorMapTargets.put(rect, MapEnum.valueOf(targetMapName));
                }
            }
        }
    }

    private void setupCollisions() {
        collisionRectangles.clear();

        // On suppose qu'il y a une layer "collision" dans Tiled
        for (MapObject obj : currentMap.getMap().getLayers().get("Collision").getObjects()) {
            if (obj instanceof RectangleMapObject rectObj) {
                collisionRectangles.add(rectObj.getRectangle());
            }
        }
    }

    // Vérifie si le joueur touche un mur
    public boolean isColliding(Rectangle playerRect) {
        for (Rectangle rect : collisionRectangles) {
            if (rect.overlaps(playerRect)) {
                return true;
            }
        }
        return false;
    }

    // Vérifie si le joueur touche une porte et retourne la map cible
    public MapEnum getDoorTarget(Rectangle playerRect) {
        for (Rectangle rect : doorMapTargets.keys()) {
            if (rect.overlaps(playerRect)) {
                return doorMapTargets.get(rect);
            }
        }
        return null;
    }

    public AbstractMap getCurrentMap() {
        return currentMap;
    }
}
