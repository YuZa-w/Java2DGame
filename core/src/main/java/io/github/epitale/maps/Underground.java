package io.github.epitale.maps;

public class Underground extends io.github.epitale.maps.AbstractMap {

    public Underground() {
        super(MapEnum.UNDERGROUND.getPath(), "assets/sounds/underground.wav");
    }

    @Override
    public void update(float delta) {}
}
