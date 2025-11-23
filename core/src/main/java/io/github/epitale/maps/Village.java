package io.github.epitale.maps;

import com.badlogic.gdx.math.Vector2;

public class Village extends AbstractMap {

    public Village() {
        super(MapEnum.VILLAGE.getPath(),"assets/sounds/village.wav");
        super(MapEnum.VILLAGE.getPath());
        defaultSpawnPoint = new Vector2(100, 435);

        spawnPoints.put(MapEnum.HOUSE1, new Vector2(1132, 37));
        spawnPoints.put(MapEnum.HOUSE2, new Vector2(263, 697));
        //spawnPoints.put(MapEnum.BOSS, new Vector2(70, 850));
    }

    @Override
    public void update(float delta) {}
}
