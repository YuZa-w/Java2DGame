package io.github.epitale.utils;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import io.github.epitale.entity.Direction;

import java.util.ArrayList;
import java.util.List;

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
    private final List<Texture> textures = new ArrayList<>();

    /**
     * constructeur : charge toutes les animations du joueur
     */
    public PlayerAnimations() {
        loadAnimations();
    }

    /**
     * charge les textures et cree les animations pour chaque direction.
     */
    private void loadAnimations() {
        Texture idleTex = new Texture("images/png/de-dos-1.png");
        textures.add(idleTex);
        idleFrame = new TextureRegion(idleTex);

        walkRight = loadAnimationFrames("images/png/marche-a-droite-%d.png", 5);
        walkLeft  = loadAnimationFrames("images/png/marche-a-gauche-%d.png", 5);
        walkUp    = loadAnimationFrames("images/png/marche-de-dos-%d.png", 3);
        walkDown  = loadAnimationFrames("images/png/marche-de-face-%d.png", 3);
    }

    /**
     * charge une serie de frames numerotees et construit une animation en boucle.
     * @param filePattern chemin avec un %d pour l'index (ex: "images/png/walk-%d.png")
     * @param count nombre de frames
     * @return animation prete a jouer
     */
    private Animation<TextureRegion> loadAnimationFrames(String filePattern, int count) {
        TextureRegion[] frames = new TextureRegion[count];
        for (int i = 0; i < count; i++) {
            Texture t = new Texture(String.format(filePattern, i + 1));
            textures.add(t);
            frames[i] = new TextureRegion(t);
        }
        Animation<TextureRegion> anim = new Animation<>(0.1f, frames);
        anim.setPlayMode(Animation.PlayMode.LOOP);
        return anim;
    }

    /**
     * libere toutes les textures chargees
     */
    public void dispose() {
        for (Texture texture : textures) {
            texture.dispose();
        }
        textures.clear();
    }

    /**
     * met a jour le timer d'animation.
     * @param delta le temps ecoule depuis la derniere frame
     */
    public void update(float delta) {
        animTime += delta;
    }

    /**
     * recupere la frame de l'animation correspondant a la direction donnee.
     * @param direction la direction du joueur
     * @return la TextureRegion correspondante
     */
    public TextureRegion getFrame(Direction direction) {
        switch (direction) {
            case RIGHT: return walkRight.getKeyFrame(animTime);
            case LEFT:  return walkLeft.getKeyFrame(animTime);
            case UP:    return walkUp.getKeyFrame(animTime);
            case DOWN:  return walkDown.getKeyFrame(animTime);
            case NONE:
            default:    return idleFrame;
        }
    }

    /**
     * retourne la frame idle (immobile)
     */
    public TextureRegion getIdleFrame() {
        return idleFrame;
    }
}
