package io.github.epitale.screens.exploration;

import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;

/**
 * Gère la caméra qui suit le joueur
 */
public class ExplorationCamera {

    private OrthographicCamera camera;
    private Texture mapBackground;

    public ExplorationCamera(float width, float height) {
        camera = new OrthographicCamera();
        camera.setToOrtho(false, width, height);
    }

    public void setMap(Texture background) {
        this.mapBackground = background;
    }

    public void followPlayer(float playerX, float playerY,
                             float playerWidth, float playerHeight) {
        float halfW = camera.viewportWidth / 2f;
        float halfH = camera.viewportHeight / 2f;

        float targetX = playerX + playerWidth / 2f;
        float targetY = playerY + playerHeight / 2f;

        float mapW = mapBackground.getWidth();
        float mapH = mapBackground.getHeight();

        camera.position.set(
            Math.max(halfW, Math.min(targetX, mapW - halfW)),
            Math.max(halfH, Math.min(targetY, mapH - halfH)),
            0
        );
        camera.update();
    }

    public OrthographicCamera getCamera() { return camera; }
}
