package io.github.epitale.entity;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Array;
import io.github.epitale.core.IRenderer;
import io.github.epitale.utils.InputManager;

/**
 * represente le joueur controlable
 * gere le mouvement, l animation et le rendu
 */
public class Player extends Entity {

    private float speed = 200f;
    private Direction direction = Direction.NONE;
    private InputManager inputManager;

    private TextureRegion idleFrame;
    private Animation<TextureRegion> walkAnimation;
    private float animTime = 0;

    private Rectangle hitbox;
    private Array<Rectangle> collisions;

    /**
     * construit un joueur avec animation idle et marche
     * @param x position initiale x
     * @param y position initiale y
     * @param idle frame idle
     * @param walk animation de marche
     */
    public Player(float x, float y, TextureRegion idle, Animation<TextureRegion> walk) {
        super(x, y, idle.getRegionWidth() * 2f, idle.getRegionHeight() * 2f,
            100, EntityType.PLAYER);
        this.idleFrame = idle;
        this.walkAnimation = walk;
        this.hitbox = new Rectangle(x, y, width, height);
        this.inputManager = InputManager.getInstance();
    }

    /**
     * met a jour le joueur
     * @param delta temps ecoule
     */
    @Override
    public void update(float delta) {
        animTime += delta;
        move(delta);
        bounds.setPosition(x, y);
        hitbox.setPosition(x, y);
    }

    /**
     * rend le joueur selon son etat (idle ou marche)
     * @param renderer renderer abstrait
     */
    @Override
    public void render(IRenderer renderer) {
        TextureRegion frame = (direction == Direction.NONE)
            ? idleFrame
            : walkAnimation.getKeyFrame(animTime, true);

        renderer.draw(frame, x, y, width, height);
    }

    /**
     * gere le mouvement et les collisions
     * @param delta temps ecoule
     */
    public void move(float delta) {
        direction = getDirectionFromInput();

        float dx = 0, dy = 0;

        switch (direction) {
            case UP:
                dy = speed * delta;
                break;
            case DOWN:
                dy = -speed * delta;
                break;
            case LEFT:
                dx = -speed * delta;
                break;
            case RIGHT:
                dx = speed * delta;
                break;
            default:
                break;
        }

        if (collisions != null) {
            float[] resolved = resolveCollisions(dx, dy);
            dx = resolved[0];
            dy = resolved[1];
        }

        x += dx;
        y += dy;
        hitbox.setPosition(x, y);
    }

    /**
     * determine la direction en fonction des touches pressees
     * @return direction detectee
     */
    private Direction getDirectionFromInput() {
        if (Gdx.input.isKeyPressed(inputManager.getMoveUp())) return Direction.UP;
        if (Gdx.input.isKeyPressed(inputManager.getMoveDown())) return Direction.DOWN;
        if (Gdx.input.isKeyPressed(inputManager.getMoveLeft())) return Direction.LEFT;
        if (Gdx.input.isKeyPressed(inputManager.getMoveRight())) return Direction.RIGHT;
        return Direction.NONE;
    }

    /**
     * resout les collisions en annulant le mouvement axe par axe
     * @param dx deplacement x
     * @param dy deplacement y
     * @return tableau {dx, dy} corrige
     */
    private float[] resolveCollisions(float dx, float dy) {

        Rectangle nextX = new Rectangle(hitbox);
        nextX.x += dx;
        for (Rectangle rect : collisions) {
            if (nextX.overlaps(rect)) {
                dx = 0;
                break;
            }
        }

        Rectangle nextY = new Rectangle(hitbox);
        nextY.y += dy;
        for (Rectangle rect : collisions) {
            if (nextY.overlaps(rect)) {
                dy = 0;
                break;
            }
        }

        return new float[]{dx, dy};
    }

    /**
     * defini les rectangles de collision de la map
     */
    public void setCollisions(Array<Rectangle> collisions) {
        this.collisions = collisions;
    }

    /** change la vitesse du joueur */
    public void setSpeed(float speed) {
        this.speed = speed;
    }

    /** @return vitesse du joueur */
    public float getSpeed() {
        return speed;
    }

    /** @return direction actuelle */
    public Direction getDirection() {
        return direction;
    }

    /** @return largeur du joueur */
    public float getWidth() {
        return width;
    }

    /** @return hauteur du joueur */
    public float getHeight() {
        return height;
    }

    /** @return hitbox du joueur */
    public Rectangle getHitbox() {
        return hitbox;
    }

    /**
     * place le joueur a une position specifique
     * @param pos position cible
     */
    public void setPosition(Vector2 pos) {
        this.x = pos.x;
        this.y = pos.y;
        this.hitbox.setPosition(x, y);
        this.bounds.setPosition(x, y);
    }
}
