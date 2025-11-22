package io.github.epitale.screens.exploration;

import com.badlogic.gdx.graphics.Texture;
import io.github.epitale.entity.Enemy;
import java.util.ArrayList;
import java.util.List;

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
                return "maps/Spawn.tmx";
        }
    }

    /**
     * Crée une LISTE d'enemies pour la map
     */
    public static List<Enemy> createEnemies(MapType map) {
        List<Enemy> enemies = new ArrayList<>();

        switch (map) {
            case SPAWN:
                Texture texBoss1 = new Texture("entities/boss1_face.png");
                enemies.add(new Enemy(300, 300, texBoss1, 50, "boss1", 0.5f));

                Texture texBoss2 = new Texture("entities/boss2_face.png");
                enemies.add(new Enemy(500, 300, texBoss2, 75, "boss2", 0.6f));
                break;

            case BOSS_1:
                Texture tex1 = new Texture("entities/boss1_face.png");
                enemies.add(new Enemy(500, 300, tex1, 50, "boss1", 1.5f));
                break;

            case BOSS_2:
                Texture tex2 = new Texture("entities/boss2_face.png");
                enemies.add(new Enemy(400, 250, tex2, 75, "boss2", 1.5f));
                break;
            case HOUSE1:
                Texture tex1 = new Texture("images/dasel/dasel de devant qui bouge pas.png");
                return new Enemy(500, 300, tex1, 50);

            case HOUSE2:
                Texture tex2 = new Texture("images/dasel/dasel de devant qui bouge pas.png");
                return new Enemy(400, 250, tex2, 75);

            default:
                return null;
        }

        return enemies;
    }

    /**
     * Pour compatibilité (retourne le premier enemy)
     */
    public static Enemy createEnemy(MapType map) {
        List<Enemy> enemies = createEnemies(map);
        return enemies.isEmpty() ? null : enemies.get(0);
    }
}
