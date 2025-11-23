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
        COULOIR_1,
        SALLE_CLASSE,
        COULOIR_2,
        BOSS_1,
        BOSS_2
    }

    /**
     * Récupère le chemin du background pour une map
     */
    public static String getBackgroundPath(MapType map) {
        switch (map) {
            case SPAWN:
                return "images/dasel/Spawn.png";
            case COULOIR_1:
                return "images/maps/couloir1.png";
            case SALLE_CLASSE:
                return "images/maps/salle_classe.png";
            case COULOIR_2:
                return "images/maps/couloir2.png";
            case BOSS_1:
                return "images/maps/boss1.png";
            case BOSS_2:
                return "images/maps/boss2.png";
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
            case SPAWN:
                Texture texBoss1 = new Texture("images/dasel/dasel de devant qui bouge pas.png");
                enemies.add(new Enemy(300, 300, texBoss1, 50, "boss1"));

                Texture texBoss2 = new Texture("images/dasel/dasel de devant qui bouge pas.png");
                enemies.add(new Enemy(500, 300, texBoss2, 75, "boss2"));
                break;

            case BOSS_1:
                Texture tex1 = new Texture("images/dasel/dasel de devant qui bouge pas.png");
                enemies.add(new Enemy(500, 300, tex1, 50, "boss1"));
                break;

            case BOSS_2:
                Texture tex2 = new Texture("images/dasel/dasel de devant qui bouge pas.png");
                enemies.add(new Enemy(400, 250, tex2, 75, "boss2"));
                break;
        }

        return enemies;
    }

    /**
     * ✅ ANCIEN : Pour compatibilité (retourne le premier enemy)
     */
    public static Enemy createEnemy(MapType map) {
        List<Enemy> enemies = createEnemies(map);
        return enemies.isEmpty() ? null : enemies.get(0);
    }
}
