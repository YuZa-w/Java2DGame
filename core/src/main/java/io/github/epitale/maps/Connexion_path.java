package io.github.epitale.maps;

import com.badlogic.gdx.math.Vector2;
/**
 * map representing the connexion_path zone
 * loads the tmx map and its music
 */
public class Connexion_path extends AbstractMap {

    /**
     * creates the connexion_path map
     * loads the map file and its associated music
     */
    public Connexion_path() {
        super(MapEnum.CONNEXION_PATH.getPath(),"assets/sounds/connexion_path.wav");
        defaultSpawnPoint = new Vector2(110, 170);
    }

    /**
     * updates the map logic
     * this map has no dynamic logic to update
     *
     * @param delta time elapsed
     */
    @Override
    public void update(float delta) {}
}
