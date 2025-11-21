package io.github.epitale.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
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
import io.github.epitale.entity.Player;
import io.github.epitale.entity.EntityManager;
import io.github.epitale.entity.Interactable;
import io.github.epitale.entity.Enemy;
import io.github.epitale.entity.NPC;
import io.github.epitale.maps.MapEnum;
import io.github.epitale.maps.MapManager;
import io.github.epitale.utils.GameStateManager;
import io.github.epitale.utils.InputManager;

/**
 * Écran principal du jeu
 * Gère le rendu du joueur, de la carte et des entités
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

    private float animationTime = 0;

    private MapManager mapManager;

    /**
     * Constructeur du GameScreen
     * @param game instance principale du jeu
     * @param renderer le moteur de rendu abstrait
     */
    public GameScreen(Main game, IRenderer renderer) {
        super(renderer);
        this.game = game;
    }

    /**
     * Initialisation de l'écran : caméra, stage, joueur, textures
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

        // --- INPUT MANAGER ---
        inputManager = InputManager.getInstance();


        // --- MAP MANAGER ---
        mapManager = new MapManager();
        mapManager.loadMap(MapEnum.SPAWN);

        // Passer les collisions au joueur
        if (mapManager.getCurrentMap() != null) {
            player.setCollisions(mapManager.getCurrentMap().getCollisionRectangles());
        }

        // --- ENTITY MANAGER ---
        entityManager = new EntityManager(player);
        addTestEntities();

        // --- PAUSE MENU ---
        initPauseMenu(game);
    }


    /**
     * Restaure le processeur d'input après avoir quitté un menu
     */
    @Override
    protected void resumeInputProcessor() {
        Gdx.input.setInputProcessor(stage);
    }

    /**
     * Ajoute des entités de test dans le monde
     */
    private void addTestEntities() {
        // Exemple : ajouter un NPC
        // NPC dasel = new NPC(300, 300, "Dasel");
        // entityManager.addEntity(dasel);

        // Exemple : ajouter un ennemi
        // Enemy enemy = new Enemy(500, 400);
        // entityManager.addEntity(enemy);
    }

    /**
     * Initialise le menu pause
     */
    protected void initPauseMenu(Main game) {
        // TODO: Initialiser le menu pause
        // pauseMenu = new PauseMenu(game);
    }

    /**
     * Mise à jour logique du jeu
     * @param delta temps écoulé depuis la dernière frame
     */
    @Override
    public void update(float delta) {
        animationTime += delta;

        // Mettre à jour les collisions de la map
        if (mapManager.getCurrentMap() != null) {
            player.setCollisions(mapManager.getCurrentMap().getCollisionRectangles());
        }

        // Mettre à jour le joueur et les entités
        player.update(delta);
        entityManager.update(delta);

        // Interaction avec les entités proches (touche E ou autre)
        if (Gdx.input.isKeyJustPressed(inputManager.getActionKey())) {
            Interactable nearby = entityManager.getNearestInteractable();

            if (nearby != null) {
                if (nearby instanceof Enemy) {
                    // Lancer le combat
                    GameStateManager.getInstance(game).setState(GameState.COMBAT);
                } else if (nearby instanceof NPC) {
                    // Interagir avec le NPC
                    nearby.interact();
                }
            }
        }

        // Mettre à jour la caméra pour suivre le joueur
        updateCamera();

        // Mettre à jour le stage
        stage.act(delta);

        // Mettre à jour la carte
        if (mapManager.getCurrentMap() != null) {
            mapManager.getCurrentMap().update(delta);
        }
    }

    /**
     * Rendu de l'écran
     * @param delta temps écoulé depuis la dernière frame
     */
    @Override
    public void render(float delta) {
        update(delta);

        // Effacer l'écran
        renderer.clear(0, 0, 0, 1);
        renderer.setProjectionMatrix(camera.combined);

        // Rendu de la map (si présente)
        if (mapManager.getCurrentMap() != null) {
            mapManager.getCurrentMap().getRenderer().setView(camera);
            mapManager.getCurrentMap().getRenderer().render();
        }

        renderer.begin();

        // TEMP : background (si pas de map)
        if (mapManager.getCurrentMap() == null) {
            renderer.draw(background, 0, 0);
        }

        // Rendu des entités
        entityManager.render(renderer);

        // Rendu du joueur
        player.render(renderer);

        renderer.end();

        // Rendu du stage (UI)
        stage.draw();

        // Rendu du menu pause (si présent)
        // if (pauseMenu != null) {
        //     pauseMenu.render();
        // }
    }

    @Override
    public void render() {
        // Appelle la méthode render existante en passant le delta temps actuel
        render(Gdx.graphics.getDeltaTime());
    }


    /**
     * Met à jour la position de la caméra pour suivre le joueur
     */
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

    /**
     * Redimensionnement de l'écran
     */
    @Override
    public void resize(int width, int height) {
        super.resize(width, height);
        stage.getViewport().update(width, height, true);
        camera.setToOrtho(false, width, height);
    }

    /**
     * Nettoyage des ressources
     */
    @Override
    public void cleanup() {
        stage.dispose();
        background.dispose();
        // if (pauseMenu != null) {
        //     pauseMenu.dispose();
        // }
    }

    /**
     * Change la carte actuelle
     * @param map la nouvelle carte à charger
     */
    public void changeMap(MapEnum map) {
        mapManager.loadMap(map);

        // Mettre à jour les collisions pour le Player
        if (mapManager.getCurrentMap() != null) {
            player.setCollisions(mapManager.getCurrentMap().getCollisionRectangles());
        }
    }
}
