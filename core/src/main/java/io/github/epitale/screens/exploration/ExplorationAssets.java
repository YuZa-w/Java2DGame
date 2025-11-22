package io.github.epitale.screens.exploration;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.TextureRegion;

/**
 * Gère le chargement des assets pour l'exploration
 */
public class ExplorationAssets {

    private Texture background;
    private Texture[] playerFrames;

    private TextureRegion playerIdleFrame;
    private Animation<TextureRegion> playerWalkRight;
    private Animation<TextureRegion> playerWalkLeft;
    private Animation<TextureRegion> playerWalkUp;
    private Animation<TextureRegion> playerWalkDown;
    private TextureRegion daselFrame;

    /**
     * Charge les assets selon le type de map
     */
    public void load(MapConfig.MapType mapType) {
        background = new Texture(Gdx.files.internal(MapConfig.getBackgroundPath(mapType)));
        background.setFilter(Texture.TextureFilter.Nearest, Texture.TextureFilter.Nearest);

        loadPlayerTextures();
        createPlayerAnimations();

        Texture daselTexture = new Texture("images/dasel/dasel de devant qui bouge pas.png");
        daselFrame = new TextureRegion(daselTexture);
    }

    private void loadPlayerTextures() {
        playerFrames = new Texture[]{
            new Texture(Gdx.files.internal("images/png/de-dos-1.png")),
            new Texture(Gdx.files.internal("images/png/marche-a-droite-1.png")),
            new Texture(Gdx.files.internal("images/png/marche-a-droite-2.png")),
            new Texture(Gdx.files.internal("images/png/marche-a-droite-3.png")),
            new Texture(Gdx.files.internal("images/png/marche-a-droite-4.png")),
            new Texture(Gdx.files.internal("images/png/marche-a-droite-5.png")),
            new Texture(Gdx.files.internal("images/png/marche-a-gauche-1.png")),
            new Texture(Gdx.files.internal("images/png/marche-a-gauche-2.png")),
            new Texture(Gdx.files.internal("images/png/marche-a-gauche-3.png")),
            new Texture(Gdx.files.internal("images/png/marche-a-gauche-4.png")),
            new Texture(Gdx.files.internal("images/png/marche-a-gauche-5.png")),
            new Texture(Gdx.files.internal("images/png/marche-de-dos-1.png")),
            new Texture(Gdx.files.internal("images/png/marche-de-dos-2.png")),
            new Texture(Gdx.files.internal("images/png/marche-de-dos-3.png")),
            new Texture(Gdx.files.internal("images/png/marche-de-face-1.png")),
            new Texture(Gdx.files.internal("images/png/marche-de-face-2.png")),
            new Texture(Gdx.files.internal("images/png/marche-de-face-3.png"))
        };
    }

    private void createPlayerAnimations() {
        playerIdleFrame = new TextureRegion(playerFrames[0]);

        TextureRegion[] rightFrames = new TextureRegion[5];
        for (int i = 0; i < 5; i++) {
            rightFrames[i] = new TextureRegion(playerFrames[1 + i]);
        }
        playerWalkRight = new Animation<>(0.1f, rightFrames);
        playerWalkRight.setPlayMode(Animation.PlayMode.LOOP);

        TextureRegion[] leftFrames = new TextureRegion[5];
        for (int i = 0; i < 5; i++) {
            leftFrames[i] = new TextureRegion(playerFrames[6 + i]);
        }
        playerWalkLeft = new Animation<>(0.1f, leftFrames);
        playerWalkLeft.setPlayMode(Animation.PlayMode.LOOP);

        TextureRegion[] upFrames = new TextureRegion[3];
        for (int i = 0; i < 3; i++) {
            upFrames[i] = new TextureRegion(playerFrames[11 + i]);
        }
        playerWalkUp = new Animation<>(0.1f, upFrames);
        playerWalkUp.setPlayMode(Animation.PlayMode.LOOP);

        TextureRegion[] downFrames = new TextureRegion[3];
        for (int i = 0; i < 3; i++) {
            downFrames[i] = new TextureRegion(playerFrames[14 + i]);
        }
        playerWalkDown = new Animation<>(0.1f, downFrames);
        playerWalkDown.setPlayMode(Animation.PlayMode.LOOP);
    }

    public Texture getBackground() { return background; }
    public TextureRegion getPlayerIdleFrame() { return playerIdleFrame; }
    public Animation<TextureRegion> getPlayerWalkRight() { return playerWalkRight; }
    public Animation<TextureRegion> getPlayerWalkLeft() { return playerWalkLeft; }
    public Animation<TextureRegion> getPlayerWalkUp() { return playerWalkUp; }
    public Animation<TextureRegion> getPlayerWalkDown() { return playerWalkDown; }
    public TextureRegion getDaselFrame() { return daselFrame; }

    public void dispose() {
        if (background != null) {
            background.dispose();
        }
        if (playerFrames != null) {
            for (Texture frame : playerFrames) {
                if (frame != null) {
                    frame.dispose();
                }
            }
        }
    }
}
