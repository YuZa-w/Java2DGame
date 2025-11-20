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
        COULOIR_1,
        SALLE_CLASSE,
        COULOIR_2,
        BOSS_1,
        BOSS_2
    }

    /**
     * Récupère le chemin du background pour une map
     * @param map le type de map
     * @return le chemin vers la texture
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
     * Crée un enemy pour la map (si elle en a un)
     * @param map le type de map
     * @return l'enemy ou null
     */
    public static Enemy createEnemy(MapType map) {
        switch (map) {
            case BOSS_1:
                Texture tex1 = new Texture("images/dasel/dasel de devant qui bouge pas.png");
                return new Enemy(500, 300, tex1, 50);

            case BOSS_2:
                Texture tex2 = new Texture("images/dasel/dasel de devant qui bouge pas.png");
                return new Enemy(400, 250, tex2, 75);

            default:
                return null;
        }
    }
}
