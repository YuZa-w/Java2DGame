package io.github.epitale.maps;

import com.badlogic.gdx.math.Vector2;

/**
 * Représente la map Underground du jeu
 * charge la carte, le son associé et définit les points de spawn
 */
public class Underground extends AbstractMap {

    /**
     * Constructeur qui initialise la map Underground
     * définit le point de spawn par défaut et le point de spawn pour la map SPAWN
     */
    public Underground() {
        super(MapEnum.UNDERGROUND.getPath(), "sounds/underground.wav");

        defaultSpawnPoint = new Vector2(140, 275);
        spawnPoints.put(MapEnum.CONNEXION_PATH, new Vector2(875, 405));
    }

    /**
     * Met à jour la map (ici rien à mettre à jour)
     * @param delta temps écoulé depuis la dernière frame
     */
    @Override
    public void update(float delta) {}
}
