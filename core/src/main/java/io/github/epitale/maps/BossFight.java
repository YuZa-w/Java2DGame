package io.github.epitale.maps;

import com.badlogic.gdx.math.Vector2;

/**
 * Map representing the boss fight arena
 * loads the tmx map and its combat music
 */
public class BossFight extends AbstractMap {

    public BossFight() {
        super(MapEnum.BOSS_FIGHT.getPath(), "sounds/boss_fight.wav");

        setDefaultSpawnPoint(new Vector2(785, 100));
    }

    @Override
    public void update(float delta) {}
}
