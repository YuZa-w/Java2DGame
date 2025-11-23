package io.github.epitale.maps;

import com.badlogic.gdx.math.Vector2;

public class Connexion_path extends AbstractMap {

    public Connexion_path() {
        super(MapEnum.CONNEXION_PATH.getPath(),"assets/sounds/connexion_path.wav");
        super(MapEnum.CONNEXION_PATH.getPath());
        defaultSpawnPoint = new Vector2(95, 470);

        spawnPoints.put(MapEnum.VILLAGE, new Vector2(1520, 470));
    }

    @Override
    public void update(float delta) {}
}
