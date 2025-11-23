package io.github.epitale.maps;

public enum MapEnum {
    SPAWN("maps/Spawn.tmx"),
    VILLAGE("maps/Village.tmx"),
    UNDERGROUND("maps/Underground.tmx"),
    CONNEXION_PATH("maps/Connexion_path.tmx"),
    HOUSE1("maps/House1.tmx"),
    HOUSE2("maps/House2.tmx"),
    BOSS("maps/Boss.tmx");

    private final String path;

    MapEnum(String path) {
        this.path = path;
    }

    public String getPath() {
        return path;
    }
}
