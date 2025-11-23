package io.github.epitale.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.badlogic.gdx.utils.viewport.FitViewport;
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
import java.util.List;

/**
 * ecran d'exploiration du jeu, gere la map, le joueur et les pnj
 * implemente le systeme de dialogue et les interactions
 * camera qui suit le joueur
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
     * initialisation de l'ecran apres son entree, config la camera, dialogue et menu de pause
     */
    @Override
    public void onEnter() {
        super.onEnter();

        inputManager = InputManager.getInstance();
        stage = new Stage(new ScreenViewport());
        Gdx.input.setInputProcessor(stage);

        camera = new OrthographicCamera();
        gameViewport = new FitViewport(1280, 720, camera);
        camera.position.set(640, 360, 0);

        playerAnimations = new PlayerAnimations();
        player = new Player(100, 100, playerAnimations.getIdleFrame(), playerAnimations.getWalkRight());

        mapManager = new MapManager(player);
        mapManager.loadMap(currentMapEnum);

        dialogue = new ExplorationDialogue();
        dialogue.initialize(stage);

        loadEntities(currentMapEnum);

        if (currentMapEnum == MapEnum.SPAWN) {
            dialogue.startDialogue("spawn");
        }

        initPauseMenu(game);
    }

    /**
     * Charge les ennemis et pnj en fonction de la map.
     *
     * @param map map actuelle
     */
    private void loadEntities(MapEnum map) {
        enemies = new ArrayList<>();
        npcs = new ArrayList<>();

        switch (map) {
            case SPAWN:
                Texture texBoss1 = new Texture("entities/boss1_face.png");
                enemies.add(new Enemy(500, 500, texBoss1, 50, "boss1", 0.5f));

                Texture texBoss2 = new Texture("entities/boss2_face.png");
                enemies.add(new Enemy(780, 500, texBoss2, 75, "boss2", 0.6f));

                Texture daselTex = new Texture("images/dasel/dasel de devant qui bouge pas.png");
                npcs.add(new NPC(800, 450, daselTex, "meet_dasel", 1.2f));
                break;

            case VILLAGE:
                // Ajouter des NPCs pour le village
                break;

            case UNDERGROUND:
                // Ajouter des ennemis pour underground
                break;

            // Autres maps...
        }
    }

    /**
     *recois les entrées utilisateur.
     */
    @Override
    protected void resumeInputProcessor() {
        Gdx.input.setInputProcessor(stage);
    }

    /**
     * met a jour la logique de l'écran
     * @param deltaTime temps ecoulé depuis al derniere frame
     */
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
            if (Gdx.input.justTouched()) {
                dialogue.advance();
            }
            stage.act(deltaTime);
            return;
        }

        player.update(deltaTime);
        mapManager.checkDoorTransitions();

        handleInteractions();
        updateCamera();
        stage.act(deltaTime);
    }

    /**
     * gere les interactions entre le joueur, les pnj et les ennemis
     * lance le dialogue ou combat
     */
    private void handleInteractions() {
        if (Gdx.input.isKeyJustPressed(inputManager.getActionKey())) {
            for (NPC npc : npcs) {
                if (npc.isInRange(player.getX(), player.getY())) {
                    dialogue.startDialogue(npc.getDialogueId());
                    return;
                }
            }
            for (Enemy enemy : enemies) {
                if (enemy.isInRange(player.getX(), player.getY())) {
                    GameStateManager.getInstance(game).setCurrentEnemy(enemy);
                    GameStateManager.getInstance(game).setState(GameState.COMBAT);
                    return;
                }
            }
        }
    }

    /**
     * met a jour la cam pour suivre le joueur sans depasser les limites
     */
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

    /**
     * dessine tous les elem de l'ecran
     */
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

    /**
     * dessine les rectangles de collision de la map en rouge pour le debug
     */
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

    /**
     * redimensionne la viewport et le stage lors d'un changement de taille.
     *
     * @param width  nouvelle largeur
     * @param height nouvelle hauteur
     */
    @Override
    public void resize(int width, int height) {
        super.resize(width, height);
        if (stage != null) stage.getViewport().update(width, height, true);
        if (gameViewport != null) gameViewport.update(width, height, true);
    }

    /**
     * libère les ressources de l'écran.
     */
    @Override
    public void cleanup() {
        stage.dispose();
        dialogue.dispose();
        if (pauseMenu != null) pauseMenu.dispose();
    }
}
