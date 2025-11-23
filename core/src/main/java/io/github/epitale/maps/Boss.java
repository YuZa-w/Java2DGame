package io.github.epitale.maps;

import com.badlogic.gdx.math.Vector2;

public class Boss extends AbstractMap {

    public Boss() {
        super(MapEnum.BOSS.getPath(), "sounds/boss.wav");

        defaultSpawnPoint = new Vector2(640, 360);

        spawnPoints.put(MapEnum.VILLAGE, new Vector2(640, 100));
    }

    @Override
    public void update(float delta) {}
}
