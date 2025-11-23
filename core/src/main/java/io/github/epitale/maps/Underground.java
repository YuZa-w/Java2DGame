package io.github.epitale.maps;

import com.badlogic.gdx.math.Vector2;

public class Underground extends AbstractMap {

    public Underground() {
        super(MapEnum.UNDERGROUND.getPath(), "sounds/underground.wav");

        defaultSpawnPoint = new Vector2(140, 275);
        spawnPoints.put(MapEnum.CONNEXION_PATH, new Vector2(875, 405));
    }

    @Override
    public void update(float delta) {}
}
