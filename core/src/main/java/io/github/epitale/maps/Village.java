package io.github.epitale.maps;

import com.badlogic.gdx.math.Vector2;

/**
 * Représente la map Village du jeu
 * charge la carte, le son associé et définit les points de spawn
 */
public class Village extends AbstractMap {

    /**
     * Constructeur qui initialise la map Village
     * définit le point de spawn par défaut et les points de spawn vers les maisons
     */
    public Village() {
        super(MapEnum.VILLAGE.getPath(), "assets/sounds/village.wav");

        defaultSpawnPoint = new Vector2(100, 435);

        spawnPoints.put(MapEnum.HOUSE1, new Vector2(1132, 37));
        spawnPoints.put(MapEnum.HOUSE2, new Vector2(263, 697));
        // spawnPoints.put(MapEnum.BOSS, new Vector2(70, 850));
    }

    /**
     * Met à jour la map (ici rien à mettre à jour)
     * @param delta temps écoulé depuis la dernière frame
     */
    @Override
    public void update(float delta) {}
}
