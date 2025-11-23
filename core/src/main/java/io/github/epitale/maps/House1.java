package io.github.epitale.maps;

import com.badlogic.gdx.math.Vector2;

public class House1 extends AbstractMap {

    public House1() {
        super(MapEnum.HOUSE1.getPath(),"assets/sounds/house.wav");
        super(MapEnum.HOUSE1.getPath());
        defaultSpawnPoint = new Vector2(1177, 263);


    }

    @Override
    public void update(float delta) {}
}
