package io.github.epitale.entity;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import io.github.epitale.core.IRenderer;

/**
 * Représente le joueur contrôlable
 * Gère le mouvement, l'animation et le rendu
 */
public class Player extends Entity implements IMovable {

    private float speed = 200f;
    private Direction direction = Direction.NONE;

    private TextureRegion idleFrame;
    private Animation<TextureRegion> walkAnimation;
    private float animTime = 0;

    /**
     * Constructeur du joueur
     * @param x position initiale X
     * @param y position initiale Y
     * @param idle sprite lorsque le joueur est immobile
     * @param walk animation de marche
     */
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

        if (Gdx.input.isKeyPressed(Input.Keys.D) || Gdx.input.isKeyPressed(Input.Keys.RIGHT)) {
            x += speed * delta;
            direction = Direction.RIGHT;
        }
        if (Gdx.input.isKeyPressed(Input.Keys.A) || Gdx.input.isKeyPressed(Input.Keys.LEFT)) {
            x -= speed * delta;
            direction = Direction.LEFT;
        }
        if (Gdx.input.isKeyPressed(Input.Keys.W) || Gdx.input.isKeyPressed(Input.Keys.UP)) {
            y += speed * delta;
            direction = Direction.UP;
        }
        if (Gdx.input.isKeyPressed(Input.Keys.S) || Gdx.input.isKeyPressed(Input.Keys.DOWN)) {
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


    /**
     * Retourne la direction actuelle du joueur
     * @return direction
     */
    public Direction getDirection() {
        return direction;
    }

    /**
     * Retourne la largeur du joueur pour la caméra ou collisions
     * @return largeur en pixels
     */
    public float getWidth() {
        return width;
    }

    /**
     * Retourne la hauteur du joueur pour la caméra ou collisions
     * @return hauteur en pixels
     */
    public float getHeight() {
        return height;
    }
}
