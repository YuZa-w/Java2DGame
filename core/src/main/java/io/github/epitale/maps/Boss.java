package io.github.epitale.maps;

import com.badlogic.gdx.math.Vector2;

/**
 * Map representing the boss path zone
 * loads the tmx map (no music for this zone)
 */
public class Boss extends AbstractMap {

    public Boss() {
        super(MapEnum.BOSS.getPath());

        setDefaultSpawnPoint(new Vector2(700, 85));

        addSpawnPoint(MapEnum.BOSS_FIGHT, new Vector2(780, 400));
    }

    @Override
    public void update(float delta) {}
}
