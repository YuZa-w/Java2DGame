package io.github.epitale.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.utils.viewport.ScreenViewport;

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
 * Écran principal du jeu.
 * Gère le rendu du joueur, des entités et de la map.
 * Gère les interactions avec les NPC et ennemis.
 * Gère la caméra, le stage et la détection de la porte finale.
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

    // Pour gérer le fade vers noir
    private boolean transitioningToEnd = false;
    private float fadeAlpha = 0f;

    public GameScreen(Main game, IRenderer renderer) {
        super(renderer);
        this.game = game;
    }

    @Override
    public void onEnter() {
        super.onEnter();

        camera = new OrthographicCamera();
        camera.setToOrtho(false, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());

        stage = new Stage(new ScreenViewport());
        Gdx.input.setInputProcessor(stage);

        background = new Texture("assets/maps/Spawn.tmx");
        background.setFilter(Texture.TextureFilter.Nearest, Texture.TextureFilter.Nearest);

        // Initialisation textures du joueur
        Texture idle = new Texture("images/dasel/dasel de devant qui bouge pas.png");
        Texture walk1 = new Texture("images/dasel/dasel marche a droite-1.png");
        Texture walk2 = new Texture("images/dasel/dasel marche a droite-2.png");

        idleFrame = new TextureRegion(idle);
        walkAnimation = new Animation<>(0.15f, new TextureRegion(walk1), new TextureRegion(walk2));

        player = new Player(150, 150, idleFrame, walkAnimation);

        inputManager = InputManager.getInstance();

        // Création du MapManager et chargement de la map
        mapManager = new MapManager(player);
        mapManager.loadMap(MapEnum.SPAWN);

        // Joueur doit connaître les collisions
        if (mapManager.getCurrentMap() != null) {
            player.setCollisions(mapManager.getCurrentMap().getCollisionRectangles());
        }

        entityManager = new EntityManager(player);
        addTestEntities();

        initPauseMenu(game);

        // **Lancer la musique de la map ici uniquement**
        if (mapManager.getCurrentMap() != null) {
            mapManager.getCurrentMap().loopSound();
        }
    }

    @Override
    protected void resumeInputProcessor() {
        Gdx.input.setInputProcessor(stage);
    }

    private void addTestEntities() {}

    protected void initPauseMenu(Main game) {}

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
                    GameStateManager.getInstance(game).setState(io.github.epitale.GameState.COMBAT);
                } else if (nearby instanceof NPC) {
                    nearby.interact();
                }
            }
        }

        // Détection de la porte finale
        if (!transitioningToEnd) {
            float doorX = 500, doorY = 50, doorWidth = 64, doorHeight = 32;
            if (player.getX() + player.getWidth() > doorX &&
                player.getX() < doorX + doorWidth &&
                player.getY() + player.getHeight() > doorY &&
                player.getY() < doorY + doorHeight) {
                transitioningToEnd = true;
                fadeAlpha = 0f;
            }
        } else {
            fadeAlpha += delta;
            if (fadeAlpha >= 1f) {
                game.setScreen(new FinalScreen());
            }
        }

        updateCamera();
        stage.act(delta);

        if (mapManager.getCurrentMap() != null) {
            mapManager.getCurrentMap().update(delta);
        }
    }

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

        if (transitioningToEnd) {
            renderer.drawRect(0, 0, Gdx.graphics.getWidth(), Gdx.graphics.getHeight(),
                0, 0, 0, fadeAlpha);
        }
        renderer.end();

        stage.draw();
    }

    @Override
    public void render() {
        render(Gdx.graphics.getDeltaTime());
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
    public void resize(int width, int height) {
        super.resize(width, height);
        stage.getViewport().update(width, height, true);
        camera.setToOrtho(false, width, height);
    }

    /**
     * **Arrêt de la musique à la sortie de l'écran**
     */
    @Override
    public void hide() {
        super.hide();
        if (mapManager != null && mapManager.getCurrentMap() != null) {
            mapManager.getCurrentMap().stopSound();
        }
    }

    @Override
    public void cleanup() {
        if (mapManager != null && mapManager.getCurrentMap() != null) {
            mapManager.getCurrentMap().stopSound();
        }
        stage.dispose();
        background.dispose();
    }
}
