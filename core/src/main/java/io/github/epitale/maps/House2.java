package io.github.epitale.maps;

import com.badlogic.gdx.math.Vector2;

public class House2 extends AbstractMap {

    public House2() {
        super(MapEnum.HOUSE2.getPath(),"assets/sounds/house.wav");
        super(MapEnum.HOUSE2.getPath());
        defaultSpawnPoint = new Vector2(110, 170);
    }

    @Override
    public void update(float delta) {}
}
