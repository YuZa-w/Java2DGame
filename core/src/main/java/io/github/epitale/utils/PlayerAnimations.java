package io.github.epitale.utils;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import io.github.epitale.entity.Direction;

/**
 * gestion des animations du joueur.
 * charge les textures et cree les animations pour chaque direction (haut, bas, gauche, droite)
 * ainsi qu'une frame idle. Fournit la frame appropriee selon la direction actuelle du joueur.
 */
public class PlayerAnimations {

    private TextureRegion idleFrame;
    private Animation<TextureRegion> walkRight;
    private Animation<TextureRegion> walkLeft;
    private Animation<TextureRegion> walkUp;
    private Animation<TextureRegion> walkDown;

    private float animTime = 0f;

    /**
     * constructeur : charge toutes les animations du joueur
     */
    public PlayerAnimations() {
        loadAnimations();
    }

    /**
     * charge les textures et crée les animations pour chaque direction.
     */
    private void loadAnimations() {
        Texture idleTex = new Texture("images/png/de-dos-1.png");
        idleFrame = new TextureRegion(idleTex);

        TextureRegion[] rightFrames = new TextureRegion[5];
        for (int i = 0; i < 5; i++) {
            rightFrames[i] = new TextureRegion(
                new Texture("images/png/marche-a-droite-" + (i + 1) + ".png")
            );
        }
        walkRight = new Animation<>(0.1f, rightFrames);
        walkRight.setPlayMode(Animation.PlayMode.LOOP);

        TextureRegion[] leftFrames = new TextureRegion[5];
        for (int i = 0; i < 5; i++) {
            leftFrames[i] = new TextureRegion(
                new Texture("images/png/marche-a-gauche-" + (i + 1) + ".png")
            );
        }
        walkLeft = new Animation<>(0.1f, leftFrames);
        walkLeft.setPlayMode(Animation.PlayMode.LOOP);

        TextureRegion[] upFrames = new TextureRegion[3];
        for (int i = 0; i < 3; i++) {
            upFrames[i] = new TextureRegion(
                new Texture("images/png/marche-de-dos-" + (i + 1) + ".png")
            );
        }
        walkUp = new Animation<>(0.1f, upFrames);
        walkUp.setPlayMode(Animation.PlayMode.LOOP);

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
     * met a jour le timer d'animation.
     *
     * @param delta le temps écoulé depuis la dernière frame
     */
    public void update(float delta) {
        animTime += delta;
    }

    /**
     * recupere la frame de l'animation correspondant à la direction donnee.
     *
     * @param direction la direction du joueur
     * @return la TextureRegion correspondante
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

    /**
     * retourne la frame idle (immobile)
     */
    public TextureRegion getIdleFrame() {
        return idleFrame;
    }

    /**
     * retourne l'animation de marche vers la droite
     */
    public Animation<TextureRegion> getWalkRight() {
        return walkRight;
    }
}
