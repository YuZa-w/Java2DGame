package io.github.epitale.screens.exploration;

import com.badlogic.gdx.graphics.Texture;
import io.github.epitale.entity.Enemy;

/**
 * Configuration des maps du jeu
 * Définit quel background et quels enemies pour chaque map
 */
public class MapConfig {

    public enum MapType {
        SPAWN,
        UNDERGROUND,
        CONNEXION_PATH,
        VILLAGE,
        HOUSE1,
        HOUSE2,
    }

    /**
     * Récupère le chemin du background pour une map
     * @param map le type de map
     * @return le chemin vers la texture
     */
    public static String getBackgroundPath(MapType map) {
        switch (map) {
            case SPAWN:
                return "maps/Spawn.tmx";
            case UNDERGROUND:
                return "maps/Underground.tmx";
            case CONNEXION_PATH:
                return "maps/Connexion_path.tmx";
            case VILLAGE:
                return "maps/Village.tmx";
            case HOUSE1:
                return "maps/House1.tmx";
            case HOUSE2:
                return "maps/House2.tmx";
            default:
                return "images/dasel/Spawn.png";
        }
    }

    /**
     * Crée une liste d'enemies pour la map
     */
    public static List<Enemy> createEnemies(MapType map) {
        List<Enemy> enemies = new ArrayList<>();

        switch (map) {
            case SPAWN: {
                Texture texBoss1 = new Texture("entities/boss1_face.png");
                enemies.add(new Enemy(400, 400, texBoss1, 50, "boss1", 0.5f));

                Texture texBoss2 = new Texture("entities/boss2_face.png");
                enemies.add(new Enemy(500, 300, texBoss2, 75, "boss2", 0.6f));
                break;
            }

            case BOSS_1: {
                Texture texBoss1 = new Texture("entities/boss1_face.png");
                enemies.add(new Enemy(500, 300, texBoss1, 50, "boss1, 0.5f"));
                break;
            }

            case BOSS_2: {
                Texture texBoss2 = new Texture("entities/boss2_face.png");
                enemies.add(new Enemy(500, 300, texBoss2, 75, "boss2", 0.6f));
                break;
            }
        }
        return enemies;
    }

    /**
     * Crée une liste de NPCs pour la map
     */
    public static List<NPC> createNPCs(MapType map) {
        List<NPC> npcs = new ArrayList<>();

        switch (map) {
            case SPAWN: {
                Texture daselTex = new Texture("images/dasel/dasel de devant qui bouge pas.png");
                npcs.add(new NPC(300, 250, daselTex, "intro"));
                break;
            }

            case COULOIR_1: {
                break;
            }

            case SALLE_CLASSE: {
                break;
            }
        }

        return npcs;
    }
}
