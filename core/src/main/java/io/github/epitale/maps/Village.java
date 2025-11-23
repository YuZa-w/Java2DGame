package io.github.epitale.maps;

public class Village extends io.github.epitale.maps.AbstractMap {

    public Village() {
        super(MapEnum.VILLAGE.getPath(),"assets/sounds/village.wav");
    }

    @Override
    public void update(float delta) {}
}
