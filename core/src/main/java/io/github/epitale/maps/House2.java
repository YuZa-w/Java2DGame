package io.github.epitale.maps;

import com.badlogic.gdx.math.Vector2;

/**
 * map representing house2
 * loads the tmx map and its music
 */
public class House2 extends AbstractMap {

    /**
     * creates the house2 map
     * sets the default spawn point and loads the map music
     */
    public House2() {
        super(MapEnum.HOUSE2.getPath(), "sounds/house.wav");
        setDefaultSpawnPoint(new Vector2(110, 170));
        // Retour vers le village : devant l'entree de house2
        addSpawnPoint(MapEnum.VILLAGE, new Vector2(40, 178));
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
