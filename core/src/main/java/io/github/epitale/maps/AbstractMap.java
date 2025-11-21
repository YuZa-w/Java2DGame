package io.github.epitale.maps;

import com.badlogic.gdx.maps.MapLayer;
import com.badlogic.gdx.maps.MapObject;
import com.badlogic.gdx.maps.objects.RectangleMapObject;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.maps.tiled.renderers.OrthogonalTiledMapRenderer;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.utils.Array;

public abstract class AbstractMap {

    protected TiledMap map;
    protected OrthogonalTiledMapRenderer renderer;

    // Collisions
    protected Array<Rectangle> collisionRects = new Array<>();

    public AbstractMap(String path) {
        map = new TmxMapLoader().load(path);
        renderer = new OrthogonalTiledMapRenderer(map);

        loadCollisionObjects();
    }

    /**
     * Charge les objets de collision depuis la couche "collisions"
     */
    private void loadCollisionObjects() {
        MapLayer layer = map.getLayers().get("collisions"); // Nom de la couche Tiled

        if (layer == null) return;

        for (MapObject obj : layer.getObjects()) {
            if (obj instanceof RectangleMapObject rectObj) {
                collisionRects.add(rectObj.getRectangle());
            }
        }
    }

    /**
     * Retourne toutes les collisions de la map sous forme de Array<Rectangle>
     */
    public Array<Rectangle> getCollisionRectangles() {
        return collisionRects;
    }

    /**
     * Accès à la map Tiled
     */
    public TiledMap getMap() {
        return map;
    }

    /**
     * Accès au renderer
     */
    public OrthogonalTiledMapRenderer getRenderer() {
        return renderer;
    }

    /**
     * Mise à jour spécifique à la map (animations, entités, etc.)
     */
    public abstract void update(float delta);

    /**
     * Libération des ressources
     */
    public void dispose() {
        map.dispose();
        renderer.dispose();
    }
}
