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
 * ecran principal du jeu
 * gere le rendu du joueur, des entites et de la map
 * gere les interactions avec les NPC et ennemis
 * gere la camera et le stage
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
     * constructeur
     * @param game instance principale du jeu
     * @param renderer moteur de rendu abstrait
     */
    public GameScreen(Main game, IRenderer renderer) {
        super(renderer);
        this.game = game;
    }

    /**
     * initialisation de l ecran
     * charge le joueur, la map et les entites
     * configure la camera et le stage
     */
    @Override
    public void onEnter() {
        super.onEnter();

        camera = new OrthographicCamera();
        camera.setToOrtho(false, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());

        stage = new Stage(new ScreenViewport());
        Gdx.input.setInputProcessor(stage);

        background = new Texture("assets/maps/Spawn.tmx");
        background.setFilter(Texture.TextureFilter.Nearest, Texture.TextureFilter.Nearest);

        Texture idle = new Texture("images/dasel/dasel de devant qui bouge pas.png");
        Texture walk1 = new Texture("images/dasel/dasel marche a droite-1.png");
        Texture walk2 = new Texture("images/dasel/dasel marche a droite-2.png");

        idleFrame = new TextureRegion(idle);
        walkAnimation = new Animation<>(0.15f, new TextureRegion(walk1), new TextureRegion(walk2));

        player = new Player(150, 150, idleFrame, walkAnimation);

        inputManager = InputManager.getInstance();

        mapManager = new MapManager(player);
        mapManager.loadMap(MapEnum.SPAWN);

        if (mapManager.getCurrentMap() != null) {
            player.setCollisions(mapManager.getCurrentMap().getCollisionRectangles());
        }

        entityManager = new EntityManager(player);
        addTestEntities();

        initPauseMenu(game);
    }

    /**
     * restaure le processeur d input
     */
    @Override
    protected void resumeInputProcessor() {
        Gdx.input.setInputProcessor(stage);
    }

    /**
     * ajoute des entites de test
     */
    private void addTestEntities() {
    }

    /**
     * initialise le menu pause
     * @param game instance principale du jeu
     */
    protected void initPauseMenu(Main game) {
    }

    /**
     * mise a jour logique du jeu
     * @param delta temps ecoule depuis la derniere frame
     */
    @Override
    public void update(float delta) {
        animationTime += delta;

        if (mapManager.getCurrentMap() != null) {
            player.setCollisions(mapManager.getCurrentMap().getCollisionRectangles());
        }

        player.update(delta);
        entityManager.update(delta);

        if (Gdx.input.isKeyJustPressed(inputManager.getActionKey())) {
            Interactable nearby = entityManager.getNearestInteractable();
            if (nearby != null) {
                if (nearby instanceof Enemy) {
                    GameStateManager.getInstance(game).setState(GameState.COMBAT);
                } else if (nearby instanceof NPC) {
                    nearby.interact();
                }
            }
        }

        updateCamera();

        stage.act(delta);

        if (mapManager.getCurrentMap() != null) {
            mapManager.getCurrentMap().update(delta);
        }
    }

    /**
     * rendu de l ecran
     * @param delta temps ecoule depuis la derniere frame
     */
    @Override
    public void render(float delta) {
        update(delta);

        renderer.clear(0, 0, 0, 1);
        renderer.setProjectionMatrix(camera.combined);

        if (mapManager.getCurrentMap() != null) {
            mapManager.getCurrentMap().getRenderer().setView(camera);
            mapManager.getCurrentMap().getRenderer().render();
        }

        renderer.begin();

        if (mapManager.getCurrentMap() == null) {
            renderer.draw(background, 0, 0);
        }

        entityManager.render(renderer);
        player.render(renderer);

        renderer.end();

        stage.draw();
    }

    /**
     * rendu avec delta par defaut
     */
    @Override
    public void render() {
        render(Gdx.graphics.getDeltaTime());
    }

    /**
     * met a jour la camera pour suivre le joueur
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
     * redimensionnement de l ecran
     * @param width largeur
     * @param height hauteur
     */
    @Override
    public void resize(int width, int height) {
        super.resize(width, height);
        stage.getViewport().update(width, height, true);
        camera.setToOrtho(false, width, height);
    }

    /**
     * nettoyage des ressources
     */
    @Override
    public void cleanup() {
        stage.dispose();
        background.dispose();
    }

    /**
     * change la map actuelle
     * @param map nouvelle map a charger
     */
    public void changeMap(MapEnum map) {
        mapManager.loadMap(map);
        if (mapManager.getCurrentMap() != null) {
            player.setCollisions(mapManager.getCurrentMap().getCollisionRectangles());
        }
    }
}
