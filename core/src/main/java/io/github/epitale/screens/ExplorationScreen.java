package io.github.epitale.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import io.github.epitale.GameState;
import io.github.epitale.Main;
import io.github.epitale.core.BaseScreen;
import io.github.epitale.core.IRenderer;
import io.github.epitale.entity.Enemy;
import io.github.epitale.entity.NPC;
import io.github.epitale.entity.Player;
import io.github.epitale.maps.MapEnum;
import io.github.epitale.maps.MapManager;
import io.github.epitale.screens.exploration.EntityLoader;
import io.github.epitale.screens.ui.DialogueBox;
import io.github.epitale.screens.fight.BossConfig;
import io.github.epitale.utils.DialogueIds;
import io.github.epitale.utils.DisplayConstants;
import io.github.epitale.utils.GameStateManager;
import io.github.epitale.utils.InputManager;
import io.github.epitale.utils.PlayerAction;
import io.github.epitale.utils.PlayerAnimations;
import io.github.epitale.utils.SettingsManager;

import java.util.ArrayList;
import java.util.List;

/**
 * Écran d'exploration complet avec gestion des PNJ, ennemis et dialogues
 */
public class ExplorationScreen extends BaseScreen {

    private static final boolean DEBUG_COLLISIONS = false;

    private final Main game;
    private Stage stage;
    private InputManager inputManager;
    private OrthographicCamera camera;
    private Viewport gameViewport;

    private Player player;
    private MapManager mapManager;
    private PlayerAnimations playerAnimations;
    private DialogueBox dialogue;

    private List<Enemy> enemies;
    private List<NPC> npcs;

    private MapEnum initialMapEnum;

    private Vector2 customSpawnPosition = null;

    private ShapeRenderer shapeRenderer;
    private List<Texture> entityTextures = new ArrayList<>();
    private Runnable volumeListener;

    /**
     * Constructeur de l'écran d'exploration.
     *
     * @param game        référence à l'objet principal du jeu
     * @param renderer    renderer utilisé pour dessiner les éléments
     * @param startingMap map de départ pour le joueur
     */
    public ExplorationScreen(Main game, IRenderer renderer, MapEnum startingMap) {
        super(renderer);
        this.game = game;
        this.initialMapEnum = startingMap;
    }

    /**
     * Constructeur avec position de spawn personnalisée (pour retour après victoire)
     */
    public ExplorationScreen(Main game, IRenderer renderer, MapEnum startingMap, Vector2 playerPosition) {
        super(renderer);
        this.game = game;
        this.initialMapEnum = startingMap;
        this.customSpawnPosition = playerPosition;
    }

    /**
     * initialisation de l'ecran apres son entree, config la camera, dialogue et menu de pause
     */
    @Override
    public void onEnter() {
        super.onEnter();

        inputManager = InputManager.getInstance();
        stage = new Stage(new ScreenViewport());
        Gdx.input.setInputProcessor(stage);

        // Caméra
        camera = new OrthographicCamera();
        gameViewport = new FitViewport(DisplayConstants.DEFAULT_WIDTH, DisplayConstants.DEFAULT_HEIGHT, camera);
        camera.position.set(DisplayConstants.DEFAULT_WIDTH / 2f, DisplayConstants.DEFAULT_HEIGHT / 2f, 0);

        playerAnimations = new PlayerAnimations();
        player = new Player(100, 100, playerAnimations);

// CHARGER LA MAP D'ABORD (avant de positionner le joueur)
        mapManager = new MapManager(player);
        mapManager.loadMap(initialMapEnum);

// ENSUITE appliquer la position custom (APRÈS le chargement de la map)
        if (customSpawnPosition != null) {
            player.setPosition(customSpawnPosition);
            customSpawnPosition = null;
        }

        if (DEBUG_COLLISIONS) {
            if (shapeRenderer != null) shapeRenderer.dispose();
            shapeRenderer = new ShapeRenderer();
        }

        volumeListener = () -> {
            if (mapManager.getCurrentMap() != null) {
                mapManager.getCurrentMap().setMusicVolume(SettingsManager.getInstance().getVolume());
            }
        };
        SettingsManager.getInstance().addVolumeListener(volumeListener);

        dialogue = new DialogueBox();
        dialogue.initialize(stage);

        loadEntities(initialMapEnum);
        startMapDialogue(initialMapEnum);

        initPauseMenu(game);
    }

    /**
     * Lance le dialogue d'introduction selon la map
     * Utilise le tracker global du GameStateManager
     */
    private void startMapDialogue(MapEnum map) {
        // Vérifier dans le GameStateManager si déjà vu
        if (GameStateManager.getInstance().hasSeenDialogue(map)) {
            return;
        }

        // Marquer comme vu dans le GameStateManager
        GameStateManager.getInstance().markDialogueAsSeen(map);

        switch (map) {
            case SPAWN:
                dialogue.startDialogue(DialogueIds.SPAWN);
                break;
            case UNDERGROUND:
                dialogue.startDialogue(DialogueIds.PATH_TO_BOSS);
                break;
            case BOSS_FIGHT:
                dialogue.startDialogue(BossConfig.BOSS_ID_2);
                break;
            default:
                break;
        }
    }

    private void loadEntities(MapEnum map) {
        for (Texture t : entityTextures) t.dispose();
        entityTextures.clear();
        enemies = new ArrayList<>();
        npcs = new ArrayList<>();
        EntityLoader.load(map, enemies, npcs, entityTextures);
    }

    private void handleInteractions() {
        // Interaction avec les NPC uniquement si le joueur appuie sur la touche
        if (Gdx.input.isKeyJustPressed(inputManager.getKey(PlayerAction.ACTION))) {
            for (NPC npc : npcs) {
                if (npc.isInRange(player.getX(), player.getY())) {
                    String dialogueId = npc.getDialogueId();
                    if (dialogueId != null && !dialogueId.isEmpty()) {
                        dialogue.startDialogue(dialogueId);
                        return;
                    }
                }
            }
        }

        // Interaction avec les ennemis / boss : automatique au contact
        for (Enemy enemy : enemies) {
            if (enemy.isInRange(player.getX(), player.getY())) {
                mapManager.stopCurrentMapMusic();

                GameStateManager gsm = GameStateManager.getInstance();
                gsm.setCurrentEnemy(enemy);
                gsm.setCurrentBossMap(mapManager.getCurrentMapEnum());
                gsm.setPlayerPositionBeforeFight(new Vector2(player.getX(), player.getY()));
                gsm.setState(GameState.COMBAT);
                return;
            }
        }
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
            if (Gdx.input.justTouched()) dialogue.advance();
            stage.act(deltaTime);
            return;
        }

        player.update(deltaTime);
        mapManager.checkDoorTransitions();

        MapEnum targetMap = mapManager.getPendingTransition();
        boolean hadTransition = (targetMap != null);

        if (targetMap == MapEnum.END) {
            mapManager.clearPendingTransition();
            GameStateManager.getInstance().setState(GameState.END);
            return;
        }

        mapManager.executePendingTransition();

        if (hadTransition && targetMap != null) {
            loadEntities(targetMap);
            startMapDialogue(targetMap);
        }

        handleInteractions();
        updateCamera();
        stage.act(deltaTime);
    }

    private void updateCamera() {
        if (mapManager.getCurrentMap() == null) return;

        int tileW = mapManager.getCurrentMap().getTileWidth();
        int tileH = mapManager.getCurrentMap().getTileHeight();
        float mapWidth  = mapManager.getCurrentMap().getMap().getProperties().get("width",  Integer.class) * tileW;
        float mapHeight = mapManager.getCurrentMap().getMap().getProperties().get("height", Integer.class) * tileH;

        float targetX = player.getX() + player.getWidth() / 2;
        float targetY = player.getY() + player.getHeight() / 2;

        float halfCamWidth = camera.viewportWidth / 2;
        float halfCamHeight = camera.viewportHeight / 2;

        float clampedX = Math.max(halfCamWidth, Math.min(targetX, mapWidth - halfCamWidth));
        float clampedY = Math.max(halfCamHeight, Math.min(targetY, mapHeight - halfCamHeight));

        camera.position.set(clampedX, clampedY, 0);
        camera.update();
    }

    @Override
    public void render() {
        renderer.clear(0, 0, 0, 1);

        gameViewport.apply();

        if (mapManager.getCurrentMap() != null) {
            mapManager.getCurrentMap().getRenderer().setView(camera);
            mapManager.getCurrentMap().getRenderer().render();
        }

        renderer.setProjectionMatrix(camera.combined);
        renderer.begin();

        for (Enemy enemy : enemies) enemy.render(renderer);
        for (NPC npc : npcs) npc.render(renderer);

        TextureRegion frame = playerAnimations.getFrame(player.getDirection());
        renderer.draw(frame, player.getX(), player.getY(), player.getWidth(), player.getHeight());

        renderer.end();

        if (DEBUG_COLLISIONS) renderCollisions();
        stage.draw();

        if (pauseMenu != null) pauseMenu.render();
    }

    private void renderCollisions() {
        if (mapManager.getCurrentMap() == null) return;

        shapeRenderer.setProjectionMatrix(camera.combined);
        shapeRenderer.begin(ShapeRenderer.ShapeType.Line);
        shapeRenderer.setColor(1, 0, 0, 1);

        for (Rectangle rect : mapManager.getCurrentMap().getCollisionRectangles()) {
            shapeRenderer.rect(rect.x, rect.y, rect.width, rect.height);
        }

        shapeRenderer.end();
    }

    @Override
    public void resize(int width, int height) {
        super.resize(width, height);
        if (stage != null) stage.getViewport().update(width, height, true);
        if (gameViewport != null) gameViewport.update(width, height, true);
    }

    @Override
    public void onExit() {
        super.onExit();
        // Retirer le volume listener immédiatement pour éviter son accumulation
        // sans disposer les ressources audio (évite le timeout ALSA/PulseAudio sur WSL2)
        if (volumeListener != null) {
            SettingsManager.getInstance().removeVolumeListener(volumeListener);
            volumeListener = null;
        }
        if (mapManager != null) {
            mapManager.stopCurrentMapMusic();
        }
    }

    @Override
    public void cleanup() {
        if (volumeListener != null) {
            SettingsManager.getInstance().removeVolumeListener(volumeListener);
            volumeListener = null;
        }
        if (mapManager != null) mapManager.dispose();
        if (stage != null) stage.dispose();
        if (dialogue != null) dialogue.dispose();
        if (playerAnimations != null) playerAnimations.dispose();
        if (shapeRenderer != null) shapeRenderer.dispose();
        for (Texture t : entityTextures) {
            t.dispose();
        }
        entityTextures.clear();
    }
}
