package io.github.epitale.maps;

import com.badlogic.gdx.math.Vector2;

/**
 * Map representing the boss fight arena
 * loads the tmx map and its combat music
 */
public class Boss_fight extends AbstractMap {

    public Boss_fight() {
        super(MapEnum.BOSS_FIGHT.getPath(), "sounds/boss_fight.wav");

        defaultSpawnPoint = new Vector2(785, 100);
    }

    @Override
    public void update(float delta) {}
}
