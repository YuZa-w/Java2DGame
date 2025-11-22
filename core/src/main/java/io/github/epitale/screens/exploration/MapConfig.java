package io.github.epitale.screens.exploration;

import com.badlogic.gdx.graphics.Texture;
import io.github.epitale.entity.Enemy;
import io.github.epitale.entity.NPC;
import java.util.ArrayList;
import java.util.List;

/**
 * Configuration des maps du jeu
 */
public class MapConfig {

    public enum MapType {
        SPAWN,
        VILLAGE,
        HOUSE1,
        HOUSE2,
        UNDERGROUND,
        CONNEXION_PATH
    }

    /**
     * Récupère le chemin du background pour une map
     */
    public static String getBackgroundPath(MapType map) {
        switch (map) {
            case SPAWN:
                return "images/dasel/Spawn.png";
            case VILLAGE:
                return "images/maps/village.png";
            case HOUSE1:
                return "images/maps/house1.png";
            case HOUSE2:
                return "images/maps/house2.png";
            case UNDERGROUND:
                return "images/maps/underground.png";
            case CONNEXION_PATH:
                return "images/maps/connexion_path.png";
            default:
                return "images/dasel/Spawn.png";
        }
    }

    /**
     * Crée les NPCs pour une map
     */
    public static List<NPC> createNPCs(MapType map) {
        List<NPC> npcs = new ArrayList<>();

        switch (map) {
            case UNDERGROUND:
                Texture tex1 = new Texture("images/dasel/dasel de devant qui bouge pas.png");
                return new Enemy(500, 300, tex1, 50);
//TODO : changer HOUSE2 en salle du boss, map a faire
            case HOUSE2:
                Texture tex2 = new Texture("images/dasel/dasel de devant qui bouge pas.png");
                return new Enemy(400, 250, tex2, 75);

    /**
     * Crée les enemies pour une map
     */
    public static List<Enemy> createEnemies(MapType map) {
        List<Enemy> enemies = new ArrayList<>();

        switch (map) {
            case SPAWN:
                Texture texBoss1 = new Texture("entities/boss1_face.png");
                enemies.add(new Enemy(300, 300, texBoss1, 50, "boss1", 1.5f));

                Texture texBoss2 = new Texture("entities/boss2_face.png");
                enemies.add(new Enemy(500, 300, texBoss2, 75, "boss2", 1.5f));
                break;
        }

        return enemies;
    }

    public static Enemy createEnemy(MapType map) {
        List<Enemy> enemies = createEnemies(map);
        return enemies.isEmpty() ? null : enemies.get(0);
    }
}
