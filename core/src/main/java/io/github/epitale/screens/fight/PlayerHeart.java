package io.github.epitale.screens.fight;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Rectangle;
import io.github.epitale.utils.GameMathUtils;
import io.github.epitale.utils.InputManager;
import io.github.epitale.utils.PlayerAction;

/**
 * coeur rouge du joueur
 * se deplace dans la battle box pour esquiver les projectiles
 */
public class PlayerHeart {

    private float x, y;
    private float size = 16f;
    private float speed = 250f;
    private Rectangle hitbox;
    private InputManager inputManager;

    /**
     * cree le coeur a une position
     * @param x position x
     * @param y position y
     */
    public PlayerHeart(float x, float y) {
        this.x = x;
        this.y = y;
        this.hitbox = new Rectangle(x, y, size, size);
        this.inputManager = InputManager.getInstance();
    }

    /**
     * met a jour le mouvement du coeur
     * @param delta temps ecoule
     * @param box limites de la battle box
     */
    public void update(float delta, BattleBox box) {
        float dx = 0, dy = 0;

        if (Gdx.input.isKeyPressed(inputManager.getKey(PlayerAction.MOVE_UP)))    dy =  speed * delta;
        if (Gdx.input.isKeyPressed(inputManager.getKey(PlayerAction.MOVE_DOWN)))  dy = -speed * delta;
        if (Gdx.input.isKeyPressed(inputManager.getKey(PlayerAction.MOVE_LEFT)))  dx = -speed * delta;
        if (Gdx.input.isKeyPressed(inputManager.getKey(PlayerAction.MOVE_RIGHT))) dx =  speed * delta;

        float[] normalized = GameMathUtils.normalizeMovement(dx, dy);
        dx = normalized[0];
        dy = normalized[1];

        x += dx;
        y += dy;

        // Limites de la box
        x = Math.max(box.getX() + 5, Math.min(x, box.getX() + box.getWidth() - size - 5));
        y = Math.max(box.getY() + 5, Math.min(y, box.getY() + box.getHeight() - size - 5));

        hitbox.setPosition(x, y);
    }

    /**
     * dessine le coeur rouge
     * @param shapeRenderer renderer de formes
     */
    public void render(ShapeRenderer shapeRenderer) {
        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
        shapeRenderer.setColor(Color.RED);
        shapeRenderer.rect(x, y, size, size);
        shapeRenderer.end();
    }

    public Rectangle getHitbox() {
        return hitbox;
    }

    public float getX() { return x; }
    public float getY() { return y; }
}
