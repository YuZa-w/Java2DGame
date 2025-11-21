package io.github.epitale.entity;

import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import io.github.epitale.core.IRenderer;
import io.github.epitale.utils.InputManager;
import com.badlogic.gdx.Gdx;

/**
 * Représente le joueur contrôlable
 */
public class Player extends Entity implements IMovable {

    private float speed = 200f;
    private Direction direction = Direction.NONE;

    private TextureRegion idleFrame;
    private Animation<TextureRegion> walkAnimation;
    private float animTime = 0;

    public Player(float x, float y, TextureRegion idle, Animation<TextureRegion> walk) {
        super(x, y, idle.getRegionWidth() * 2f, idle.getRegionHeight() * 2f,
            100, EntityType.PLAYER);
        this.idleFrame = idle;
        this.walkAnimation = walk;
    }

    @Override
    public void update(float delta) {
        animTime += delta;
        move(delta);
        bounds.setPosition(x, y);
    }

    @Override
    public void render(IRenderer renderer) {
        TextureRegion frame = (direction == Direction.NONE)
            ? idleFrame
            : walkAnimation.getKeyFrame(animTime, true);

        renderer.draw(frame, x, y, width, height);
    }

    @Override
    public void move(float delta) {
        direction = Direction.NONE;

        InputManager inputManager = InputManager.getInstance();

        if (Gdx.input.isKeyPressed(inputManager.getMoveRight())) {
            x += speed * delta;
            direction = Direction.RIGHT;
        }
        if (Gdx.input.isKeyPressed(inputManager.getMoveLeft())) {
            x -= speed * delta;
            direction = Direction.LEFT;
        }
        if (Gdx.input.isKeyPressed(inputManager.getMoveUp())) {
            y += speed * delta;
            direction = Direction.UP;
        }
        if (Gdx.input.isKeyPressed(inputManager.getMoveDown())) {
            y -= speed * delta;
            direction = Direction.DOWN;
        }
    }

    @Override
    public void setSpeed(float speed) {
        this.speed = speed;
    }

    @Override
    public float getSpeed() {
        return speed;
    }

    public Direction getDirection() {
        return direction;
    }

    public float getWidth() {
        return width;
    }

    public float getHeight() {
        return height;
    }
}
