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
 * Représente le joueur contrôlable
 * Gère le mouvement, l'animation et le rendu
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

    public Player(float x, float y, TextureRegion idle, Animation<TextureRegion> walk) {
        super(x, y, idle.getRegionWidth() * 2f, idle.getRegionHeight() * 2f,
            100, EntityType.PLAYER);
        this.idleFrame = idle;
        this.walkAnimation = walk;
        this.hitbox = new Rectangle(x, y, width, height);
        this.inputManager = InputManager.getInstance();
    }

    @Override
    public void update(float delta) {
        animTime += delta;
        move(delta);
        bounds.setPosition(x, y);
        hitbox.setPosition(x, y);
    }

    @Override
    public void render(IRenderer renderer) {
        TextureRegion frame = (direction == Direction.NONE)
            ? idleFrame
            : walkAnimation.getKeyFrame(animTime, true);

        renderer.draw(frame, x, y, width, height);
    }

    /**
     * Déplace le joueur selon les inputs
     * @param delta temps écoulé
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
            case NONE:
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
     * Lit les touches et retourne la direction correspondante
     * Utilise InputManager pour les touches personnalisables
     */
    private Direction getDirectionFromInput() {
        if (Gdx.input.isKeyPressed(inputManager.getMoveUp())) {
            return Direction.UP;
        }
        if (Gdx.input.isKeyPressed(inputManager.getMoveDown())) {
            return Direction.DOWN;
        }
        if (Gdx.input.isKeyPressed(inputManager.getMoveLeft())) {
            return Direction.LEFT;
        }
        if (Gdx.input.isKeyPressed(inputManager.getMoveRight())) {
            return Direction.RIGHT;
        }
        return Direction.NONE;
    }

    /**
     * Résout les collisions avec les obstacles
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

    public void setCollisions(Array<Rectangle> collisions) {
        this.collisions = collisions;
    }

    /**
     * Change la vitesse du joueur
     * @param speed nouvelle vitesse
     */
    public void setSpeed(float speed) {
        this.speed = speed;
    }

    /**
     * Récupère la vitesse actuelle
     * @return vitesse
     */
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

    public Rectangle getHitbox() {
        return hitbox;
    }

    /**
     * Positionne le joueur à une coordonnée spécifique
     * @param pos position cible
     */
    public void setPosition(Vector2 pos) {
        this.x = pos.x;
        this.y = pos.y;
        this.hitbox.setPosition(x, y);
        this.bounds.setPosition(x, y); // si tu utilises bounds pour les collisions
    }

}
