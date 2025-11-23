package io.github.epitale.maps;

import com.badlogic.gdx.math.Vector2;

public class Spawn extends AbstractMap {

    public Spawn() {
        super(MapEnum.SPAWN.getPath(),"assets/sounds/spawn.wav");

        spawnPoint = new Vector2(750, 150);
    }

    @Override
    public void update(float delta) {}
}
