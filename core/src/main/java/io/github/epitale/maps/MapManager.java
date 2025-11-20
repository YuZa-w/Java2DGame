package io.github.epitale.maps;

public class MapManager {

    private AbstractMap currentMap;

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
    }

    public AbstractMap getCurrentMap() {
        return currentMap;
    }
}
