package io.github.epitale.maps;

import com.badlogic.gdx.math.Vector2;

/**
 * map representing house1
 * loads the tmx map and its music
 */
public class House1 extends AbstractMap {

    /**
     * creates the house1 map
     * sets the default spawn point and loads the map music
     */
    public House1() {
        super(MapEnum.HOUSE1.getPath(), "sounds/house.wav");
        setDefaultSpawnPoint(new Vector2(1177, 263));
        // Retour vers le village : devant l'entree de house1
        addSpawnPoint(MapEnum.VILLAGE, new Vector2(1150, 440));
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
