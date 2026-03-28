package io.github.epitale.entity;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Array;
import io.github.epitale.core.IRenderer;
import io.github.epitale.utils.GameMathUtils;
import io.github.epitale.utils.InputManager;
import io.github.epitale.utils.PlayerAction;
import io.github.epitale.utils.PlayerAnimations;

/**
 * represente le joueur controlable
 * gere le mouvement, l animation et le rendu
 */
public class Player extends Entity {

    private float speed = 200f;
    private Direction direction = Direction.NONE;
    private InputManager inputManager;

    private PlayerAnimations animations;

    private Rectangle hitbox;
    private Array<Rectangle> collisions;

    /**
     * construit un joueur avec ses animations
     * @param x position initiale x
     * @param y position initiale y
     * @param animations gestionnaire d'animations du joueur
     */
    public Player(float x, float y, PlayerAnimations animations) {
        super(x, y, animations.getIdleFrame().getRegionWidth() * 2f,
            animations.getIdleFrame().getRegionHeight() * 2f, 100, EntityType.PLAYER);
        this.animations = animations;
        this.hitbox = new Rectangle(x, y, getWidth(), getHeight());
        this.inputManager = InputManager.getInstance();
    }

    /**
     * met a jour le joueur
     * @param delta temps ecoule
     */
    @Override
    public void update(float delta) {
        animations.update(delta);
        move(delta);
        getBounds().setPosition(getX(), getY());
        hitbox.setPosition(getX(), getY());
    }

    /**
     * rend le joueur selon son etat (idle ou marche)
     * @param renderer renderer abstrait
     */
    @Override
    public void render(IRenderer renderer) {
        TextureRegion frame = animations.getFrame(direction);
        renderer.draw(frame, getX(), getY(), getWidth(), getHeight());
    }

    /**
     * gere le mouvement et les collisions
     * supporte le mouvement diagonal (vitesse normalisee)
     * @param delta temps ecoule
     */
    public void move(float delta) {
        boolean up    = Gdx.input.isKeyPressed(inputManager.getKey(PlayerAction.MOVE_UP));
        boolean down  = Gdx.input.isKeyPressed(inputManager.getKey(PlayerAction.MOVE_DOWN));
        boolean left  = Gdx.input.isKeyPressed(inputManager.getKey(PlayerAction.MOVE_LEFT));
        boolean right = Gdx.input.isKeyPressed(inputManager.getKey(PlayerAction.MOVE_RIGHT));

        float dx = 0, dy = 0;
        if (up)    dy += 1;
        if (down)  dy -= 1;
        if (left)  dx -= 1;
        if (right) dx += 1;

        // Normaliser pour eviter une vitesse plus elevee en diagonal
        float[] normalized = GameMathUtils.normalizeMovement(dx, dy);
        dx = normalized[0];
        dy = normalized[1];

        dx *= speed * delta;
        dy *= speed * delta;

        // Mettre a jour la direction principale pour l'animation
        direction = updateDirection(up, down, left, right);

        if (collisions != null) {
            float[] resolved = resolveCollisions(dx, dy);
            dx = resolved[0];
            dy = resolved[1];
        }

        setX(getX() + dx);
        setY(getY() + dy);
        hitbox.setPosition(getX(), getY());
    }

    /**
     * determine la direction principale pour l'animation
     * en cas de mouvement diagonal, privilege l'axe vertical
     */
    private Direction updateDirection(boolean up, boolean down, boolean left, boolean right) {
        if (!up && !down && !left && !right) return Direction.NONE;
        if (up)    return Direction.UP;
        if (down)  return Direction.DOWN;
        if (left)  return Direction.LEFT;
        if (right) return Direction.RIGHT;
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

    /** @return direction actuelle */
    public Direction getDirection() {
        return direction;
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
        setX(pos.x);
        setY(pos.y);
        this.hitbox.setPosition(getX(), getY());
        getBounds().setPosition(getX(), getY());
    }
}
