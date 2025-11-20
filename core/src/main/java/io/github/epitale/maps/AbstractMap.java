package io.github.epitale.maps;

import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.maps.tiled.renderers.OrthogonalTiledMapRenderer;

public abstract class AbstractMap {

    protected TiledMap map;
    protected OrthogonalTiledMapRenderer renderer;

    public AbstractMap(String path) {
        map = new TmxMapLoader().load(path);
        renderer = new OrthogonalTiledMapRenderer(map);
    }

    public TiledMap getMap() {
        return map;
    }

    public OrthogonalTiledMapRenderer getRenderer() {
        return renderer;
    }

    public abstract void update(float delta);

    public void dispose() {
        map.dispose();
        renderer.dispose();
    }
}
