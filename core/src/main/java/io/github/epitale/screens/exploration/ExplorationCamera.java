package io.github.epitale.screens.exploration;

import com.badlogic.gdx.graphics.OrthographicCamera;

/**
 * Gère la caméra qui suit le joueur
 */
public class ExplorationCamera {

    private OrthographicCamera camera;
    private float mapWidth;
    private float mapHeight;

    public ExplorationCamera(float width, float height) {
        camera = new OrthographicCamera();
        camera.setToOrtho(false, width, height);
        camera.update();
    }

    public void setMapDimensions(float mapWidth, float mapHeight) {
        this.mapWidth = mapWidth;
        this.mapHeight = mapHeight;
    }

    public void followPlayer(float playerX, float playerY,
                             float playerWidth, float playerHeight) {
        float halfW = camera.viewportWidth / 2f;
        float halfH = camera.viewportHeight / 2f;

        float targetX = playerX + playerWidth / 2f;
        float targetY = playerY + playerHeight / 2f;

        float camX = Math.max(halfW, Math.min(targetX, mapWidth - halfW));
        float camY = Math.max(halfH, Math.min(targetY, mapHeight - halfH));

        camera.position.set(camX, camY, 0);
        camera.update();
    }

    public OrthographicCamera getCamera() {
        return camera;
    }
}
