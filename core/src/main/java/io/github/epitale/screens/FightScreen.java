package io.github.epitale.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import io.github.epitale.Main;
import io.github.epitale.core.BaseScreen;
import io.github.epitale.core.IRenderer;
import io.github.epitale.entity.Enemy;
import io.github.epitale.utils.GameStateManager;

/**
 * Écran de combat
 * Affiche le boss et gère le combat style Undertale
 */
public class FightScreen extends BaseScreen {

    private final Main game;

    private Enemy boss;
    private Texture bossTexture;
    private float bossX, bossY;
    private float bossWidth, bossHeight;

    public FightScreen(Main game, IRenderer renderer) {
        super(renderer);
        this.game = game;
    }

    @Override
    public void onEnter() {
        super.onEnter();
        System.out.println("=== COMBAT COMMENCE ===");

        boss = GameStateManager.getInstance(game).getCurrentEnemy();

        if (boss != null) {
            String texturePath = "entities/" + boss.getBossId() + ".png";
            bossTexture = new Texture(Gdx.files.internal(texturePath));

            float screenWidth = Gdx.graphics.getWidth();
            float screenHeight = Gdx.graphics.getHeight();

            float maxBossHeight = screenHeight * 0.4f;

            float ratio = maxBossHeight / bossTexture.getHeight();

            bossWidth = bossTexture.getWidth() * ratio;
            bossHeight = bossTexture.getHeight() * ratio;

            bossX = (screenWidth - bossWidth) / 2f;
            bossY = screenHeight - bossHeight - 50f;

            System.out.println("Boss chargé : " + boss.getBossId());
            System.out.println("Texture : " + texturePath);
            System.out.println("Taille : " + bossWidth + "x" + bossHeight);
            System.out.println("HP du boss : " + boss.getCurrentHp());
        } else {
            System.err.println("ERREUR : Aucun boss trouvé !");
        }

        initPauseMenu(game);
    }

    @Override
    protected void resumeInputProcessor() {
    }

    @Override
    public void update(float deltaTime) {
        handlePauseInput();

        if (isPaused()) {
            pauseMenu.update(deltaTime);
            return;
        }

        // TODO: Logique de combat ici
    }

    @Override
    public void render() {
        renderer.clear(0, 0, 0, 1);

        renderer.begin();

        if (bossTexture != null) {
            renderer.draw(bossTexture, bossX, bossY, bossWidth, bossHeight);
        }

        renderer.end();

        if (pauseMenu != null) {
            pauseMenu.render();
        }
    }

    @Override
    public void resize(int width, int height) {
        super.resize(width, height);

        if (bossTexture != null) {
            float maxBossHeight = height * 0.4f;
            float ratio = maxBossHeight / bossTexture.getHeight();

            bossWidth = bossTexture.getWidth() * ratio;
            bossHeight = bossTexture.getHeight() * ratio;

            bossX = (width - bossWidth) / 2f;
            bossY = height - bossHeight - 50f;
        }
    }

    @Override
    public void cleanup() {
        if (bossTexture != null) {
            bossTexture.dispose();
        }
        if (pauseMenu != null) {
            pauseMenu.dispose();
        }
    }
}
