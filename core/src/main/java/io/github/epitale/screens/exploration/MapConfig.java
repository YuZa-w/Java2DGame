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
                return "maps/Spawn.tmx";
        }
    }

    /**
     * Crée un enemy pour la map (si elle en a un)
     * @param map le type de map
     * @return l'enemy ou null
     */
    public static Enemy createEnemy(MapType map) {
        switch (map) {
            case UNDERGROUND:
                Texture tex1 = new Texture("images/dasel/dasel de devant qui bouge pas.png");
                return new Enemy(500, 300, tex1, 50);
//TODO : changer HOUSE2 en salle du boss, map a faire
            case HOUSE2:
                Texture tex2 = new Texture("images/dasel/dasel de devant qui bouge pas.png");
                return new Enemy(400, 250, tex2, 75);

            default:
                return null;
        }
    }
}
