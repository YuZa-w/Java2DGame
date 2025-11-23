package io.github.epitale.maps;

import com.badlogic.gdx.math.Vector2;

public class Connexion_path extends io.github.epitale.maps.AbstractMap {

    public Connexion_path() {
        super(MapEnum.CONNEXION_PATH.getPath(),"assets/sounds/connexion_path.wav");
        defaultSpawnPoint = new Vector2(110, 170);
    }

    @Override
    public void update(float delta) {}
}
