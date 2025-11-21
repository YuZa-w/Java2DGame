package io.github.epitale.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.utils.viewport.ScreenViewport;

import io.github.epitale.GameState;
import io.github.epitale.Main;
import io.github.epitale.core.BaseScreen;
import io.github.epitale.core.IRenderer;
import io.github.epitale.entity.*;
import io.github.epitale.utils.GameStateManager;
import io.github.epitale.utils.InputManager;

/**
 * Écran principal du jeu
 */
public class GameScreen extends BaseScreen {

    private final Main game;
    private Stage stage;
    private OrthographicCamera camera;
    private Texture background;
    private Player player;
    private EntityManager entityManager;
    private InputManager inputManager;

    private Animation<TextureRegion> walkAnimation;
    private TextureRegion idleFrame;

    public GameScreen(Main game, IRenderer renderer) {
        super(renderer);
        this.game = game;
    }

    @Override
    public void onEnter() {
        super.onEnter();

        inputManager = InputManager.getInstance();

        camera = new OrthographicCamera();
        camera.setToOrtho(false, Gdx.graphics.getWidth(),
            Gdx.graphics.getHeight());
        stage = new Stage(new ScreenViewport());
        Gdx.input.setInputProcessor(stage);

        background = new Texture("images/dasel/Spawn.png");
        background.setFilter(Texture.TextureFilter.Nearest,
            Texture.TextureFilter.Nearest);

        Texture idle = new Texture("images/dasel/dasel de devant qui bouge pas.png");
        Texture walk1 = new Texture("images/dasel/dasel marche a droite-1.png");
        Texture walk2 = new Texture("images/dasel/dasel marche a droite-2.png");

        idleFrame = new TextureRegion(idle);
        walkAnimation = new Animation<>(0.15f,
            new TextureRegion(walk1), new TextureRegion(walk2));

        player = new Player(150, 150, idleFrame, walkAnimation);

        entityManager = new EntityManager(player);

        addTestEntities();

        initPauseMenu(game);
    }

    @Override
    protected void resumeInputProcessor() {
        if (optionsOverlay != null && optionsOverlay.isVisible()) {
            return;
        }
        Gdx.input.setInputProcessor(stage);
    }

    private void addTestEntities() {
        Texture enemyTexture = new Texture("images/dasel/dasel de devant qui bouge pas.png");
        Enemy enemy1 = new Enemy(400, 200, enemyTexture, 50);
        entityManager.addEntity(enemy1);

        Texture npcTexture = new Texture("images/dasel/dasel de devant qui bouge pas.png");
        NPC npc1 = new NPC(300, 300, npcTexture, "dasel_intro");
        entityManager.addEntity(npc1);
    }

    @Override
    public void update(float delta) {
        handlePauseInput();

        if (isPaused()) {
            pauseMenu.update(delta);
            optionsOverlay.update(delta);
            return;
        }

        player.update(delta);
        entityManager.update(delta);

        if (Gdx.input.isKeyJustPressed(inputManager.getActionKey())) {
            Interactable nearby = entityManager.getNearestInteractable();

            if (nearby != null) {
                if (nearby instanceof Enemy) {
                    GameStateManager.getInstance(game)
                        .setState(GameState.COMBAT);
                } else if (nearby instanceof NPC) {
                    nearby.interact();
                }
            }
        }

        updateCamera();
        stage.act(delta);
    }

    private void updateCamera() {
        float halfW = camera.viewportWidth / 2f;
        float halfH = camera.viewportHeight / 2f;

        float targetX = player.getX() + player.getWidth() / 2f;
        float targetY = player.getY() + player.getHeight() / 2f;

        float mapW = background.getWidth();
        float mapH = background.getHeight();

        camera.position.set(
            Math.max(halfW, Math.min(targetX, mapW - halfW)),
            Math.max(halfH, Math.min(targetY, mapH - halfH)),
            0
        );
        camera.update();
    }

    @Override
    public void render() {
        renderer.clear(0, 0, 0, 1);
        renderer.setProjectionMatrix(camera.combined);

        renderer.begin();

        renderer.draw(background, 0, 0);
        entityManager.render(renderer);
        player.render(renderer);

        renderer.end();

        stage.draw();

        if (pauseMenu != null) {
            pauseMenu.render();
        }

        if (optionsOverlay != null) {
            optionsOverlay.render();
        }
    }

    @Override
    public void resize(int width, int height) {
        super.resize(width, height);
        stage.getViewport().update(width, height, true);
        camera.setToOrtho(false, width, height);
    }

    @Override
    public void cleanup() {
        stage.dispose();
        background.dispose();
        if (pauseMenu != null) {
            pauseMenu.dispose();
        }
        if (optionsOverlay != null) {
            optionsOverlay.dispose();
        }
    }
}
