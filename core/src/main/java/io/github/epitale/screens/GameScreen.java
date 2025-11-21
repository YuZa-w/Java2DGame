package io.github.epitale.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.viewport.ScreenViewport;

import io.github.epitale.GameState;
import io.github.epitale.Main;
import io.github.epitale.core.BaseScreen;
import io.github.epitale.core.IRenderer;
import io.github.epitale.dialogues.DialogueManager;
import io.github.epitale.dialogues.DialogueBox;
import io.github.epitale.entity.Player;
import io.github.epitale.maps.MapEnum;
import io.github.epitale.maps.MapManager;
import io.github.epitale.maps.AbstractMap;
import com.badlogic.gdx.math.Rectangle;
import io.github.epitale.entity.*;
import io.github.epitale.utils.GameStateManager;
import io.github.epitale.utils.InputManager;

/**
 * Écran principal du jeu
 * Gère le rendu du joueur, de la carte et le système de dialogues
 */
public class GameScreen extends BaseScreen {

    private final Main game;
    private Stage stage;
    private OrthographicCamera camera;

    private Texture background;
    private Player player;

    private EntityManager entityManager;
    private InputManager inputManager;

    private DialogueManager dialogueManager;
    private DialogueBox dialogueBox;

    private Animation<TextureRegion> walkAnimation;
    private TextureRegion idleFrame;

    private float animationTime = 0;

    private MapManager mapManager;

    /**
     * Constructeur du GameScreen
     * @param renderer le moteur de rendu abstrait
     */
    public GameScreen(IRenderer renderer) {
        super(renderer);
        this.game = game;
    }

    /**
     * Initialisation de l'écran : caméra, stage, joueur, textures et dialogues
     */
    @Override
    public void onEnter() {
        super.onEnter();

        // --- CAMERA & STAGE ---
        camera = new OrthographicCamera();
        camera.setToOrtho(false, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());

        stage = new Stage(new ScreenViewport());
        Gdx.input.setInputProcessor(stage);

        // TEMP : background (à remplacer par vraie map)
        background = new Texture("maps/Spawn.tmx");
        background.setFilter(Texture.TextureFilter.Nearest, Texture.TextureFilter.Nearest);

        // --- PLAYER SPRITES ---
        Texture idle = new Texture("images/dasel/dasel de devant qui bouge pas.png");
        Texture walk1 = new Texture("images/dasel/dasel marche a droite-1.png");
        Texture walk2 = new Texture("images/dasel/dasel marche a droite-2.png");

        idleFrame = new TextureRegion(idle);
        walkAnimation = new Animation<>(0.15f,
            new TextureRegion(walk1), new TextureRegion(walk2));

        // --- PLAYER INSTANCE ---
        player = new Player(150, 150, idleFrame, walkAnimation);

        // DIALOGUES
        dialogueManager = DialogueManager.getInstance();
        dialogueBox = new DialogueBox(stage, dialogueManager.getDialogueLines("intro"));

        // MAP MANAGER
        mapManager = new MapManager();
        mapManager.loadMap(MapEnum.SPAWN);

        // Passer les collisions au joueur
        if (mapManager.getCurrentMap() != null) {
            player.setCollisions(mapManager.getCurrentMap().getCollisionRectangles());

            entityManager = new EntityManager(player);

            addTestEntities();

            initPauseMenu(game);
        }

        @Override
        protected void resumeInputProcessor() {
            Gdx.input.setInputProcessor(stage);
        }
    }

    /**
     * Mise à jour logique du jeu
     * @param delta temps écoulé depuis la dernière frame
     */
    @Override
    public void update(float delta) {
        animationTime += delta;

        // Dialogue actif = on bloque tout
        if (dialogueBox.isVisible()) {
            dialogueBox.update(delta);
            if (Gdx.input.justTouched()) dialogueBox.next();
            return;
        }

        // Player
        if (mapManager.getCurrentMap() != null) {
            player.setCollisions(mapManager.getCurrentMap().getCollisionRectangles());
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

        // Map
        if (mapManager.getCurrentMap() != null)
            mapManager.getCurrentMap().update(delta);
    }

    @Override
    public void render() {
        render(Gdx.graphics.getDeltaTime());
    }

    @Override
    public void render(float delta) {
        update(delta);

        renderer.clear(0, 0, 0, 1);
        renderer.setProjectionMatrix(camera.combined);

        renderer.begin();

        // TEMP : background
        renderer.draw(background, 0, 0);

        // Player
        player.render(renderer);

        renderer.end();

        // UI
        stage.draw();

        // Map (si présente)
        if (mapManager.getCurrentMap() != null) {
            mapManager.getCurrentMap().getRenderer().setView(camera);
            mapManager.getCurrentMap().getRenderer().render();
        }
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
    }

    public void changeMap(MapEnum map) {
        mapManager.loadMap(map);

        // Mettre à jour les collisions pour le Player
        if (mapManager.getCurrentMap() != null) {
            player.setCollisions(mapManager.getCurrentMap().getCollisionRectangles());
        }
    }
}
