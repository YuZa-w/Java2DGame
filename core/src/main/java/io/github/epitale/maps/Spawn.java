package io.github.epitale.maps;

import com.badlogic.gdx.math.Vector2;

public class Spawn extends AbstractMap {

    public Spawn() {
        super(MapEnum.SPAWN.getPath(),"assets/sounds/spawn.wav");
        super(MapEnum.SPAWN.getPath());
        defaultSpawnPoint = new Vector2(800, 40);

        spawnPoints.put(MapEnum.UNDERGROUND, new Vector2(70, 760));
    }

    @Override
    public void update(float delta) {}
}
