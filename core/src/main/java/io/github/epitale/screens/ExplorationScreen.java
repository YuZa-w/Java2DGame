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
import io.github.epitale.screens.exploration.ExplorationDialogue;
import io.github.epitale.utils.GameStateManager;
import io.github.epitale.utils.InputManager;
import io.github.epitale.utils.PlayerAnimations;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Écran d'exploration complet avec gestion des PNJ, ennemis et dialogues
 */
public class ExplorationScreen extends BaseScreen {

    private final Main game;
    private Stage stage;
    private InputManager inputManager;
    private OrthographicCamera camera;
    private Viewport gameViewport;

    private Player player;
    private MapManager mapManager;
    private PlayerAnimations playerAnimations;
    private ExplorationDialogue dialogue;

    private List<Enemy> enemies;
    private List<NPC> npcs;

    private MapEnum currentMapEnum;

    private Vector2 customSpawnPosition = null;
    private String defeatedBossId = null;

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
        this.currentMapEnum = startingMap;
    }

    /**
     * Constructeur avec position de spawn personnalisée (pour retour après victoire)
     */
    public ExplorationScreen(Main game, IRenderer renderer, MapEnum startingMap, Vector2 playerPosition, String defeatedBossId) {
        super(renderer);
        this.game = game;
        this.currentMapEnum = startingMap;
        this.customSpawnPosition = playerPosition;
        this.defeatedBossId = defeatedBossId;
        System.out.println("[EXPLORATION] Constructeur avec position custom: " + playerPosition);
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
        gameViewport = new FitViewport(1280, 720, camera);
        camera.position.set(640, 360, 0);

        playerAnimations = new PlayerAnimations();
        player = new Player(100, 100, playerAnimations.getIdleFrame(), playerAnimations.getWalkRight());

// CHARGER LA MAP D'ABORD (avant de positionner le joueur)
        mapManager = new MapManager(player);
        mapManager.loadMap(currentMapEnum);

// ENSUITE appliquer la position custom (APRÈS le chargement de la map)
        if (customSpawnPosition != null) {
            System.out.println("[EXPLORATION] Application position custom APRÈS chargement map: x=" + customSpawnPosition.x + ", y=" + customSpawnPosition.y);
            player.setPosition(customSpawnPosition);
            System.out.println("[EXPLORATION] Position finale du joueur: x=" + player.getX() + ", y=" + player.getY());
            customSpawnPosition = null;
        } else {
            System.out.println("[EXPLORATION] Pas de position custom, utilisation position par défaut de la map");
        }

        dialogue = new ExplorationDialogue();
        dialogue.initialize(stage);

        loadEntities(currentMapEnum);
        startMapDialogue(currentMapEnum);

        initPauseMenu(game);
    }

    /**
     * Lance le dialogue d'introduction selon la map
     * Utilise le tracker global du GameStateManager
     */
    private void startMapDialogue(MapEnum map) {
        // Vérifier dans le GameStateManager si déjà vu
        if (GameStateManager.getInstance(game).hasSeenDialogue(map)) {
            return;
        }

        // Marquer comme vu dans le GameStateManager
        GameStateManager.getInstance(game).markDialogueAsSeen(map);

        switch (map) {
            case SPAWN:
                dialogue.startDialogue("spawn");
                break;
            case UNDERGROUND:
                dialogue.startDialogue("path_to_boss");
                break;
            case BOSS_FIGHT:
                dialogue.startDialogue("boss_ludovick_intro");
                break;
        }
    }

    private void loadEntities(MapEnum map) {
        enemies = new ArrayList<>();
        npcs = new ArrayList<>();

        switch (map) {
            case SPAWN:
                Texture daselTex = new Texture("images/dasel/dasel de devant qui bouge pas.png");
                npcs.add(new NPC(800, 535, daselTex, "meet_dasel", 1.4f));
                break;

            case UNDERGROUND:
                Texture felipeTex = new Texture("entities/felipe_face.png");
                enemies.add(new Enemy(878, 404, felipeTex, 50, "felipe_encounter", 0.5f));
                break;

            case VILLAGE:
                Texture npcVillageTex = new Texture("images/npc/guy.png");
                npcs.add(new NPC(800, 450, npcVillageTex, "npc_village", 1.4f));
                break;

            case HOUSE1:
                Texture npcHouse1Tex = new Texture("images/npc/cat.png");
                npcs.add(new NPC(613, 156, npcHouse1Tex, "npc_house1", 1.4f));
                break;

            case HOUSE2:
                Texture npcHouse2Tex = new Texture("images/npc/fantom.png");
                npcs.add(new NPC(665, 190, npcHouse2Tex, "npc_house2", 1.4f));
                break;

            case BOSS_FIGHT:
                Texture texBoss2 = new Texture("entities/boss2_face.png");
                enemies.add(new Enemy(775, 500, texBoss2, 75, "boss_ludovick_intro", 0.6f));
                break;
        }
    }

    private void handleInteractions() {
        // Interaction avec les NPC uniquement si le joueur appuie sur la touche
        if (Gdx.input.isKeyJustPressed(inputManager.getActionKey())) {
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
                String enemyDialogue = enemy.getDialogueId();
                if (enemyDialogue != null && !enemyDialogue.isEmpty()) {
                    dialogue.startDialogue(enemyDialogue);
                }

                GameStateManager gsm = GameStateManager.getInstance(game);
                gsm.setCurrentEnemy(enemy);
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

        playerAnimations.update(deltaTime);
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

        mapManager.executePendingTransition();

        if (hadTransition && targetMap != null) {
            currentMapEnum = targetMap;
            loadEntities(targetMap);
            startMapDialogue(targetMap);
        }

        handleInteractions();
        updateCamera();
        stage.act(deltaTime);
    }

    private void updateCamera() {
        if (mapManager.getCurrentMap() == null) return;

        float mapWidth = mapManager.getCurrentMap().getMap().getProperties().get("width", Integer.class) * 32;
        float mapHeight = mapManager.getCurrentMap().getMap().getProperties().get("height", Integer.class) * 32;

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

        renderCollisions();
        stage.draw();

        if (pauseMenu != null) pauseMenu.render();
    }

    private void renderCollisions() {
        if (mapManager.getCurrentMap() == null) return;

        ShapeRenderer shapeRenderer = new ShapeRenderer();
        shapeRenderer.setProjectionMatrix(camera.combined);
        shapeRenderer.begin(ShapeRenderer.ShapeType.Line);
        shapeRenderer.setColor(1, 0, 0, 1);

        for (Rectangle rect : mapManager.getCurrentMap().getCollisionRectangles()) {
            shapeRenderer.rect(rect.x, rect.y, rect.width, rect.height);
        }

        shapeRenderer.end();
        shapeRenderer.dispose();
    }

    @Override
    public void resize(int width, int height) {
        super.resize(width, height);
        if (stage != null) stage.getViewport().update(width, height, true);
        if (gameViewport != null) gameViewport.update(width, height, true);
    }

    @Override
    public void cleanup() {
        stage.dispose();
        dialogue.dispose();
        if (pauseMenu != null) pauseMenu.dispose();
    }
}
