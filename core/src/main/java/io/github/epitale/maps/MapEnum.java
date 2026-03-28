package io.github.epitale.maps;

/**
 * enum listing all the available maps in the game
 * each enum value stores the path to its tmx map file
 */
public enum MapEnum {
    SPAWN("maps/Spawn.tmx"),
    VILLAGE("maps/Village.tmx"),
    UNDERGROUND("maps/Underground.tmx"),
    CONNEXION_PATH("maps/Connexion_path.tmx"),
    HOUSE1("maps/House1.tmx"),
    HOUSE2("maps/House2.tmx"),
    BOSS("maps/Boss.tmx"),
    BOSS_FIGHT("maps/Boss_fight.tmx"),
    END("");

    private final String path;

    /**
     * constructor to store the map path
     *
     * @param path path to the tmx file
     */
    MapEnum(String path) {
        this.path = path;
    }

    /**
     * returns the path to the map file
     *
     * @return path as string
     */
    public String getPath() {
        return path;
    }
}
