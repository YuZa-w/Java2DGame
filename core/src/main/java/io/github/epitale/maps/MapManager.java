package io.github.epitale.maps;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.utils.ObjectMap;
import com.badlogic.gdx.maps.MapObject;
import com.badlogic.gdx.maps.objects.RectangleMapObject;



public class MapManager {

    private AbstractMap currentMap;
    private ObjectMap<Rectangle, MapEnum> doorMapTargets = new ObjectMap<>();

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
    }

    private void setupDoorTargets() {
        doorMapTargets.clear();

        for (MapObject obj : currentMap.getMap().getLayers().get("doors").getObjects()) {
            if (obj instanceof RectangleMapObject rectObj) {
                Rectangle rect = rectObj.getRectangle();
                String targetMapName = obj.getName(); // doit correspondre à MapEnum
                if (targetMapName != null) {
                    doorMapTargets.put(rect, MapEnum.valueOf(targetMapName));
                }
            }
        }
    }


    public AbstractMap getCurrentMap() {
        return currentMap;
    }
}
