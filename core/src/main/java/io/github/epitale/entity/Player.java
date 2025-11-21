package io.github.epitale.entity;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.utils.Array;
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

    private Rectangle hitbox;
    private Array<Rectangle> collisions; // Liste des collisions à gérer

    public Player(float x, float y, TextureRegion idle, Animation<TextureRegion> walk) {
        super(x, y, idle.getRegionWidth() * 2f, idle.getRegionHeight() * 2f,
            100, EntityType.PLAYER); // 100 = hp max, type = PLAYER
        this.idleFrame = idle;
        this.walkAnimation = walk;
        this.hitbox = new Rectangle(x, y, width, height); // initialiser la hitbox
    }


    @Override
    public void update(float delta) {
        animTime += delta;
        move(delta);  // appelle l’interface
        bounds.setPosition(x, y);
        hitbox.setPosition(x, y);
    }


    /**
     * Rendu du joueur
     */
    @Override
    public void render(IRenderer renderer) {
        TextureRegion frame = (direction == Direction.NONE)
            ? idleFrame
            : walkAnimation.getKeyFrame(animTime, true);

        renderer.draw(frame, x, y, width, height);
    }

    @Override
    public void move(float delta) {
        if (collisions != null) {
            move(delta, collisions); // Appelle la méthode privée qui gère collisions
        }
    }

    /**
     * Déplace le joueur avec gestion des collisions
     */
    private void move(float delta, Array<Rectangle> collisions) {
        direction = Direction.NONE;
        float dx = 0, dy = 0;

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

        // Gestion des collisions séparément pour X et Y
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

        // Mise à jour de la position
        x += dx;
        y += dy;
        hitbox.setPosition(x, y);
    }

    /**
     * Définit les rectangles de collisions pour le joueur
     */
    public void setCollisions(Array<Rectangle> collisions) {
        this.collisions = collisions;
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

    public Rectangle getHitbox() {
        return hitbox; }
}
