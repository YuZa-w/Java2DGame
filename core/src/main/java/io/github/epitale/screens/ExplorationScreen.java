package io.github.epitale.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import io.github.epitale.GameState;
import io.github.epitale.Main;
import io.github.epitale.core.BaseScreen;
import io.github.epitale.core.IRenderer;
import io.github.epitale.entity.Enemy;
import io.github.epitale.entity.NPC;
import io.github.epitale.entity.Player;
import io.github.epitale.screens.exploration.*;
import io.github.epitale.utils.GameStateManager;
import io.github.epitale.utils.InputManager;

import java.util.List;

/**
 * Écran d'exploration avec TiledMap
 */
public class ExplorationScreen extends BaseScreen {

    private final Main game;
    private Stage stage;
    private InputManager inputManager;

    private ExplorationAssets assets;
    private ExplorationDialogue dialogue;
    private ExplorationCamera exploCamera;

    private Player player;
    private float daselX = 300;
    private float daselY = 250;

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

        // Charger les assets
        assets = new ExplorationAssets();
        assets.load(currentMap);

        // Configurer la caméra
        exploCamera = new ExplorationCamera(
            Gdx.graphics.getWidth(),
            Gdx.graphics.getHeight()
        );
        exploCamera.setMapDimensions(
            assets.getMapWidth(),
            assets.getMapHeight()
        );

        // Créer le Player
        player = new Player(
            150, 150,
            assets.getPlayerIdleFrame(),
            assets.getPlayerWalkRight()
        );

        // Passer les collisions au player
        player.setCollisions(assets.getCollisions());

        // Charger enemies et NPCs
        enemies = MapConfig.createEnemies(currentMap);
        npcs = MapConfig.createNPCs(currentMap);

        // Dialogue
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

        dialogue.update(deltaTime);

        if (dialogue.isDialogueVisible()) {
            if (Gdx.input.justTouched()) {
                dialogue.advance();
            }
            stage.act(deltaTime);
            return;
        }

        player.update(deltaTime);
        handleInteractions();

        exploCamera.followPlayer(
            player.getX(),
            player.getY(),
            player.getWidth(),
            player.getHeight()
        );

        stage.act(deltaTime);
    }

    private void handleInteractions() {
        if (Gdx.input.isKeyJustPressed(inputManager.getActionKey())) {

            // Priorité 1 : NPCs
            for (NPC npc : npcs) {
                if (npc.isInRange(player.getX(), player.getY())) {
                    String dialogueId = npc.getDialogueId();
                    Gdx.app.log("ExplorationScreen", "Lancement dialogue : " + dialogueId);
                    dialogue.startDialogue(dialogueId);
                    return;
                }
            }

            // Priorité 2 : Enemies
            for (Enemy enemy : enemies) {
                if (enemy.isInRange(player.getX(), player.getY())) {
                    GameStateManager.getInstance(game).setCurrentEnemy(enemy);
                    GameStateManager.getInstance(game).setState(GameState.COMBAT);
                    return;
                }
            }
        }
    }

    @Override
    public void render() {
        renderer.clear(0, 0, 0, 1);

        // Dessiner la TiledMap
        assets.getMapRenderer().setView(exploCamera.getCamera());
        assets.getMapRenderer().render();

        // Dessiner les entités
        renderer.setProjectionMatrix(exploCamera.getCamera().combined);
        renderer.begin();

        renderer.draw(assets.getDaselFrame(), daselX, daselY,
            assets.getPlayerIdleFrame().getRegionWidth() * 2f,
            assets.getPlayerIdleFrame().getRegionHeight() * 2f);

        for (Enemy enemy : enemies) {
            enemy.render(renderer);
        }

        for (NPC npc : npcs) {
            npc.render(renderer);
        }

        player.render(renderer);

        renderer.end();

        stage.draw();

        if (pauseMenu != null) {
            pauseMenu.render();
        }
    }

    @Override
    public void resize(int width, int height) {
        super.resize(width, height);
        if (stage != null) {
            stage.getViewport().update(width, height, true);
        }
        exploCamera = new ExplorationCamera(width, height);
        exploCamera.setMapDimensions(
            assets.getMapWidth(),
            assets.getMapHeight()
        );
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
