package io.github.epitale.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import io.github.epitale.GameState;
import io.github.epitale.Main;
import io.github.epitale.core.BaseScreen;
import io.github.epitale.core.IRenderer;
import io.github.epitale.entity.Direction;
import io.github.epitale.entity.Enemy;
import io.github.epitale.entity.NPC;
import io.github.epitale.screens.exploration.*;
import io.github.epitale.utils.GameStateManager;
import io.github.epitale.utils.InputManager;

import java.util.List;

/**
 * Écran d'exploration
 */
public class ExplorationScreen extends BaseScreen {

    private final Main game;
    private Stage stage;
    private InputManager inputManager;

    private ExplorationAssets assets;
    private ExplorationDialogue dialogue;
    private ExplorationCamera exploCamera;

    private float playerX, playerY, playerWidth, playerHeight;
    private float animationTime = 0f;
    private Direction currentDirection = Direction.NONE;

    private float daselX = 300;
    private float daselY = 250;
    private List<Enemy> enemies;  // ✅ MODIFIÉ : Liste au lieu d'un seul
    private List<Enemy> enemies;
    private List<NPC> npcs;

    private MapConfig.MapType currentMap;

    public ExplorationScreen(Main game, IRenderer renderer, MapConfig.MapType mapType) {
        super(renderer);
        this.game = game;
        this.currentMap = mapType;
    }

    @Override
    public void onEnter() {
        super.onEnter();

        inputManager = InputManager.getInstance();
        stage = new Stage(new ScreenViewport());
        Gdx.input.setInputProcessor(stage);

        assets = new ExplorationAssets();
        assets.load(currentMap);

        exploCamera = new ExplorationCamera(
            Gdx.graphics.getWidth(),
            Gdx.graphics.getHeight()
        );
        exploCamera.setMap(assets.getBackground());

        playerWidth = assets.getPlayerIdleFrame().getRegionWidth() * 2f;
        playerHeight = assets.getPlayerIdleFrame().getRegionHeight() * 2f;
        playerX = 150;
        playerY = 150;

        enemies = MapConfig.createEnemies(currentMap);  // ✅ MODIFIÉ : Récupère la liste

        dialogue = new ExplorationDialogue();
        dialogue.initialize(stage);

        Gdx.app.log("ExplorationScreen", "Lancement du dialogue intro");
        dialogue.startDialogue("intro");

        initPauseMenu(game);
    }

    @Override
    protected void resumeInputProcessor() {
        Gdx.input.setInputProcessor(stage);
    }

    @Override
    public void update(float deltaTime) {
        handlePauseInput();

        if (isPaused()) {
            pauseMenu.update(deltaTime);
            return;
        }

        animationTime += deltaTime;
        dialogue.update(deltaTime);

        if (dialogue.isDialogueVisible()) {
            if (Gdx.input.justTouched()) {
                dialogue.advance();
            }
            stage.act(deltaTime);
            return;
        }

        handlePlayerMovement(deltaTime);
        handleInteractions();

        exploCamera.followPlayer(playerX, playerY, playerWidth, playerHeight);
        stage.act(deltaTime);
    }

    private void handlePlayerMovement(float deltaTime) {
        float dx = 0, dy = 0;
        float speed = 200f;

        currentDirection = Direction.NONE;

        if (Gdx.input.isKeyPressed(inputManager.getMoveRight())) {
            dx += speed * deltaTime;
            currentDirection = Direction.RIGHT;
        }
        if (Gdx.input.isKeyPressed(inputManager.getMoveLeft())) {
            dx -= speed * deltaTime;
            currentDirection = Direction.LEFT;
        }
        if (Gdx.input.isKeyPressed(inputManager.getMoveUp())) {
            dy += speed * deltaTime;
            currentDirection = Direction.UP;
        }
        if (Gdx.input.isKeyPressed(inputManager.getMoveDown())) {
            dy -= speed * deltaTime;
            currentDirection = Direction.DOWN;
        }

        float mapW = assets.getBackground().getWidth();
        float mapH = assets.getBackground().getHeight();
        playerX = Math.max(0, Math.min(playerX + dx, mapW - playerWidth));
        playerY = Math.max(0, Math.min(playerY + dy, mapH - playerHeight));
    }

    // ✅ MODIFIÉ : Boucle sur tous les enemies
    private void handleEnemyInteraction() {
        if (Gdx.input.isKeyJustPressed(inputManager.getActionKey())) {

            for (NPC npc : npcs) {
                if (npc.isInRange(playerX, playerY)) {
                    String dialogueId = npc.getDialogueId();
                    Gdx.app.log("ExplorationScreen", "Lancement dialogue : " + dialogueId);
                    dialogue.startDialogue(dialogueId);
                    return;
                }
            }

            for (Enemy enemy : enemies) {
                if (enemy.isInRange(playerX, playerY)) {
                    // Enregistrer l'enemy avant de lancer le combat
                    GameStateManager.getInstance(game).setCurrentEnemy(enemy);
                    GameStateManager.getInstance(game).setState(GameState.COMBAT);
                    break;  // Sortir après avoir trouvé le premier enemy
                }
            }
        }
    }

    @Override
    public void render() {
        renderer.clear(0, 0, 0, 1);
        renderer.setProjectionMatrix(exploCamera.getCamera().combined);

        renderer.begin();

        renderer.draw(assets.getBackground(), 0, 0);
        renderer.draw(assets.getDaselFrame(), daselX, daselY,
            playerWidth, playerHeight);

        // ✅ MODIFIÉ : Dessiner tous les enemies
        for (Enemy enemy : enemies) {
            enemy.render(renderer);
        }

        for (NPC npc : npcs) {
            npc.render(renderer);
        }

        TextureRegion frame = getPlayerFrame();
        renderer.draw(frame, playerX, playerY, playerWidth, playerHeight);

        renderer.end();
        stage.draw();

        if (pauseMenu != null) {
            pauseMenu.render();
        }
    }

    private TextureRegion getPlayerFrame() {
        switch (currentDirection) {
            case RIGHT:
                return assets.getPlayerWalkRight().getKeyFrame(animationTime);
            case LEFT:
                return assets.getPlayerWalkLeft().getKeyFrame(animationTime);
            case UP:
                return assets.getPlayerWalkUp().getKeyFrame(animationTime);
            case DOWN:
                return assets.getPlayerWalkDown().getKeyFrame(animationTime);
            case NONE:
                return assets.getPlayerIdleFrame();
            default:
                return assets.getPlayerIdleFrame();
        }
    }

    @Override
    public void resize(int width, int height) {
        super.resize(width, height);
        if (stage != null) {
            stage.getViewport().update(width, height, true);
        }
        exploCamera = new ExplorationCamera(width, height);
        exploCamera.setMap(assets.getBackground());
    }

    @Override
    public void cleanup() {
        stage.dispose();
        assets.dispose();
        dialogue.dispose();
        if (pauseMenu != null) {
            pauseMenu.dispose();
        }
    }
}
