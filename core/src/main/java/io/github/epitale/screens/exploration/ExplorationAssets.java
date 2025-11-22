package io.github.epitale.screens.exploration;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.maps.MapLayer;
import com.badlogic.gdx.maps.MapObject;
import com.badlogic.gdx.maps.MapObjects;
import com.badlogic.gdx.maps.objects.RectangleMapObject;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.maps.tiled.renderers.OrthogonalTiledMapRenderer;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.utils.Array;

/**
 * Gère le chargement des assets pour l'exploration
 * Inclut la gestion des TiledMaps
 */
public class ExplorationAssets {

    private TiledMap tiledMap;
    private OrthogonalTiledMapRenderer mapRenderer;
    private Array<Rectangle> collisions;

    private TextureRegion playerIdleFrame;
    private Animation<TextureRegion> playerWalkRight;
    private Animation<TextureRegion> playerWalkLeft;
    private Animation<TextureRegion> playerWalkUp;
    private Animation<TextureRegion> playerWalkDown;
    private TextureRegion daselFrame;

    /**
     * Charge les assets selon le type de map
     */
    public void load(MapConfig.MapType mapType) {
        // Charger la TiledMap
        String mapPath = MapConfig.getMapPath(mapType);
        tiledMap = new TmxMapLoader().load(mapPath);
        mapRenderer = new OrthogonalTiledMapRenderer(tiledMap);

        // Extraire les collisions
        collisions = new Array<>();
        extractCollisions();

        // Charger les sprites du joueur
        Texture playerIdle = new Texture("images/dasel/dasel de devant qui bouge pas.png");
        playerIdleFrame = new TextureRegion(playerIdle);

        Texture walkSheet = new Texture("images/dasel/dasel marche a droite-1.png");
        TextureRegion walk1 = new TextureRegion(walkSheet);

        Texture walkSheet2 = new Texture("images/dasel/dasel marche a droite-2.png");
        TextureRegion walk2 = new TextureRegion(walkSheet2);

        playerWalkRight = new Animation<>(0.15f, walk1, walk2);
        playerWalkLeft = new Animation<>(0.15f, walk1, walk2);
        playerWalkUp = new Animation<>(0.15f, walk1, walk2);
        playerWalkDown = new Animation<>(0.15f, walk1, walk2);

        playerWalkRight.setPlayMode(Animation.PlayMode.LOOP);

        // Dasel NPC
        Texture daselTexture = new Texture("images/dasel/dasel de devant qui bouge pas.png");
        daselFrame = new TextureRegion(daselTexture);
    }

    /**
     * Extrait les rectangles de collision depuis la layer "collision"
     */
    private void extractCollisions() {
        MapLayer collisionLayer = tiledMap.getLayers().get("collision");

        if (collisionLayer == null) {
            collisionLayer = tiledMap.getLayers().get("Collision");
        }

        if (collisionLayer != null) {
            MapObjects objects = collisionLayer.getObjects();

            for (MapObject object : objects) {
                if (object instanceof RectangleMapObject) {
                    Rectangle rect = ((RectangleMapObject) object).getRectangle();
                    collisions.add(rect);
                }
            }

            Gdx.app.log("ExplorationAssets", "Collisions : " + collisions.size + " rectangles");
        } else {
            Gdx.app.log("ExplorationAssets", "ATTENTION : Pas de layer 'collision'");
        }
    }

    /**
     * Récupère la largeur de la map en pixels
     */
    public float getMapWidth() {
        int mapWidth = tiledMap.getProperties().get("width", Integer.class);
        int tileWidth = tiledMap.getProperties().get("tilewidth", Integer.class);
        return mapWidth * tileWidth;
    }

    /**
     * Récupère la hauteur de la map en pixels
     */
    public float getMapHeight() {
        int mapHeight = tiledMap.getProperties().get("height", Integer.class);
        int tileHeight = tiledMap.getProperties().get("tileheight", Integer.class);
        return mapHeight * tileHeight;
    }

    public OrthogonalTiledMapRenderer getMapRenderer() { return mapRenderer; }
    public Array<Rectangle> getCollisions() { return collisions; }
    public TextureRegion getPlayerIdleFrame() { return playerIdleFrame; }
    public Animation<TextureRegion> getPlayerWalkRight() { return playerWalkRight; }
    public Animation<TextureRegion> getPlayerWalkLeft() { return playerWalkLeft; }
    public Animation<TextureRegion> getPlayerWalkUp() { return playerWalkUp; }
    public Animation<TextureRegion> getPlayerWalkDown() { return playerWalkDown; }
    public TextureRegion getDaselFrame() { return daselFrame; }

    /**
     * Libère les ressources
     */
    public void dispose() {
        if (tiledMap != null) {
            tiledMap.dispose();
        }
        if (mapRenderer != null) {
            mapRenderer.dispose();
        }
    }
}
