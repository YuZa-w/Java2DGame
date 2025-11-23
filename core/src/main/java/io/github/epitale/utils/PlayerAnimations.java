package io.github.epitale.utils;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import io.github.epitale.entity.Direction;

/**
 * Charge et gère toutes les animations du joueur
 */
public class PlayerAnimations {

    private TextureRegion idleFrame;
    private Animation<TextureRegion> walkRight;
    private Animation<TextureRegion> walkLeft;
    private Animation<TextureRegion> walkUp;
    private Animation<TextureRegion> walkDown;

    private float animTime = 0f;

    public PlayerAnimations() {
        loadAnimations();
    }

    private void loadAnimations() {
        // Frame idle (de dos)
        Texture idleTex = new Texture("images/png/de-dos-1.png");
        idleFrame = new TextureRegion(idleTex);

        // Animation marche droite (5 frames)
        TextureRegion[] rightFrames = new TextureRegion[5];
        for (int i = 0; i < 5; i++) {
            rightFrames[i] = new TextureRegion(
                new Texture("images/png/marche-a-droite-" + (i + 1) + ".png")
            );
        }
        walkRight = new Animation<>(0.1f, rightFrames);
        walkRight.setPlayMode(Animation.PlayMode.LOOP);

        // Animation marche gauche (5 frames)
        TextureRegion[] leftFrames = new TextureRegion[5];
        for (int i = 0; i < 5; i++) {
            leftFrames[i] = new TextureRegion(
                new Texture("images/png/marche-a-gauche-" + (i + 1) + ".png")
            );
        }
        walkLeft = new Animation<>(0.1f, leftFrames);
        walkLeft.setPlayMode(Animation.PlayMode.LOOP);

        // Animation marche haut (3 frames)
        TextureRegion[] upFrames = new TextureRegion[3];
        for (int i = 0; i < 3; i++) {
            upFrames[i] = new TextureRegion(
                new Texture("images/png/marche-de-dos-" + (i + 1) + ".png")
            );
        }
        walkUp = new Animation<>(0.1f, upFrames);
        walkUp.setPlayMode(Animation.PlayMode.LOOP);

        // Animation marche bas (3 frames)
        TextureRegion[] downFrames = new TextureRegion[3];
        for (int i = 0; i < 3; i++) {
            downFrames[i] = new TextureRegion(
                new Texture("images/png/marche-de-face-" + (i + 1) + ".png")
            );
        }
        walkDown = new Animation<>(0.1f, downFrames);
        walkDown.setPlayMode(Animation.PlayMode.LOOP);
    }

    /**
     * Met à jour le timer d'animation
     */
    public void update(float delta) {
        animTime += delta;
    }

    /**
     * Retourne la frame correspondant à la direction
     */
    public TextureRegion getFrame(Direction direction) {
        switch (direction) {
            case RIGHT:
                return walkRight.getKeyFrame(animTime);
            case LEFT:
                return walkLeft.getKeyFrame(animTime);
            case UP:
                return walkUp.getKeyFrame(animTime);
            case DOWN:
                return walkDown.getKeyFrame(animTime);
            case NONE:
            default:
                return idleFrame;
        }
    }

    public TextureRegion getIdleFrame() {
        return idleFrame;
    }

    public Animation<TextureRegion> getWalkRight() {
        return walkRight;
    }
}
