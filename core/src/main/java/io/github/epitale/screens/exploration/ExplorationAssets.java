package io.github.epitale.screens.exploration;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.TextureRegion;

/**
 * Gère toutes les ressources de l'exploration
 * Textures, animations du joueur et NPCs
 */
public class ExplorationAssets {

    private Texture background;
    private Texture daselTexture;
    private TextureRegion daselFrame;
    private Texture[] playerFrames;
    private TextureRegion playerIdleFrame;
    private Animation<TextureRegion> playerWalkRight;
    private Animation<TextureRegion> playerWalkLeft;
    private Animation<TextureRegion> playerWalkUp;
    private Animation<TextureRegion> playerWalkDown;

    /**
     * Charge toutes les ressources
     * @param mapType la map à charger
     */
    public void load(MapConfig.MapType mapType) {
        String bgPath = MapConfig.getBackgroundPath(mapType);
        background = new Texture(Gdx.files.internal(bgPath));
        background.setFilter(Texture.TextureFilter.Nearest,
            Texture.TextureFilter.Nearest);

        daselTexture = new Texture(Gdx.files.internal(
            "images/dasel/dasel de devant qui bouge pas.png"));
        daselFrame = new TextureRegion(daselTexture);

        loadPlayerTextures();
        createPlayerAnimations();
    }

    /**
     * Charge toutes les textures du joueur
     */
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

        playerIdleFrame = new TextureRegion(playerFrames[0]);
    }

    /**
     * Crée les animations de marche
     */
    private void createPlayerAnimations() {
        playerWalkUp = new Animation<>(0.15f,
            new TextureRegion(playerFrames[11]),
            new TextureRegion(playerFrames[12]),
            new TextureRegion(playerFrames[13])
        );
        playerWalkUp.setPlayMode(Animation.PlayMode.LOOP);

        playerWalkDown = new Animation<>(0.15f,
            new TextureRegion(playerFrames[14]),
            new TextureRegion(playerFrames[15]),
            new TextureRegion(playerFrames[16])
        );
        playerWalkDown.setPlayMode(Animation.PlayMode.LOOP);

        playerWalkRight = new Animation<>(0.15f,
            new TextureRegion(playerFrames[1]),
            new TextureRegion(playerFrames[2]),
            new TextureRegion(playerFrames[3]),
            new TextureRegion(playerFrames[4]),
            new TextureRegion(playerFrames[5])
        );
        playerWalkRight.setPlayMode(Animation.PlayMode.LOOP);

        playerWalkLeft = new Animation<>(0.15f,
            new TextureRegion(playerFrames[6]),
            new TextureRegion(playerFrames[7]),
            new TextureRegion(playerFrames[8]),
            new TextureRegion(playerFrames[9]),
            new TextureRegion(playerFrames[10])
        );
        playerWalkLeft.setPlayMode(Animation.PlayMode.LOOP);
    }

    public Texture getBackground() { return background; }
    public TextureRegion getDaselFrame() { return daselFrame; }
    public TextureRegion getPlayerIdleFrame() { return playerIdleFrame; }
    public Animation<TextureRegion> getPlayerWalkRight() { return playerWalkRight; }
    public Animation<TextureRegion> getPlayerWalkLeft() { return playerWalkLeft; }
    public Animation<TextureRegion> getPlayerWalkUp() { return playerWalkUp; }
    public Animation<TextureRegion> getPlayerWalkDown() { return playerWalkDown; }

    /**
     * Libère les ressources
     */
    public void dispose() {
        background.dispose();
        daselTexture.dispose();
        for (Texture t : playerFrames) {
            t.dispose();
        }
    }
}
