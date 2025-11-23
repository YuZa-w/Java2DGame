package io.github.epitale.maps;

import com.badlogic.gdx.math.Vector2;

public class Boss_fight extends AbstractMap {

    public Boss_fight() {
        super(MapEnum.BOSS_FIGHT.getPath(), "sounds/boss_fight.wav");

        defaultSpawnPoint = new Vector2(640, 360);
        //TODO : voir les coordonnées de spawn

        spawnPoints.put(MapEnum.VILLAGE, new Vector2(640, 100));
    }

    @Override
    public void update(float delta) {}
}
