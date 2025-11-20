package io.github.epitale.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import io.github.epitale.GameState;
import io.github.epitale.Main;
import io.github.epitale.core.BaseScreen;
import io.github.epitale.core.IRenderer;
import io.github.epitale.entity.Enemy;
import io.github.epitale.utils.GameStateManager;
import io.github.epitale.utils.InputManager;

public class TutorialScreen extends BaseScreen {

    private final Main game;
    private Stage stage;
    private Label dialogueLabel;
    private Table dialogueTable;

    private String[] dialogues;
    private int dialogueIndex = 0;
    private String currentText;
    private int currentCharIndex = 0;
    private float textTimer = 0f;
    private boolean dialogueVisible = true;
    private boolean started = false;
    private float startDelay = 1.5f;

    private Texture background;
    private Texture[] daselFrames;
    private TextureRegion daselIdleFrame;

    private Texture[] playerFrames;
    private TextureRegion playerIdleFrame;
    private Animation<TextureRegion> playerWalkRight, playerWalkLeft, playerWalkUp, playerWalkDown;

    private float animationTime = 0f;
    private float playerX, playerY, playerWidth, playerHeight;
    private float daselX = 300;
    private float daselY = 250;

    private BitmapFont font;
    private OrthographicCamera camera;
    private InputManager inputManager;

    // Enemy
    private Enemy enemy;
    private Texture enemyTexture;

    private enum Direction { IDLE, UP, DOWN, LEFT, RIGHT }
    private Direction currentDirection = Direction.IDLE;

    /**
     * Crée l'écran de tutoriel
     * @param game l'instance du jeu
     * @param renderer le renderer pour dessiner
     */
    public TutorialScreen(Main game, IRenderer renderer) {
        super(renderer);
        this.game = game;
    }

    /**
     * Initialise tout quand on arrive sur l'écran
     * Charge les textures, prépare les dialogues et le stage
     */
    @Override
    public void onEnter() {
        super.onEnter();

        inputManager = InputManager.getInstance();

        camera = new OrthographicCamera();
        camera.setToOrtho(false, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());

        stage = new Stage(new ScreenViewport());
        Gdx.input.setInputProcessor(stage);

        // Background
        background = new Texture(Gdx.files.internal("images/dasel/Spawn.png"));
        background.setFilter(Texture.TextureFilter.Nearest, Texture.TextureFilter.Nearest);

        // Dasel
        daselFrames = new Texture[]{
            new Texture(Gdx.files.internal("images/dasel/dasel de devant qui bouge pas.png"))
        };
        daselIdleFrame = new TextureRegion(daselFrames[0]);

        // Player
        playerFrames = new Texture[]{
            new Texture(Gdx.files.internal("images/png/de-dos-1.png")),
            new Texture(Gdx.files.internal("images/png/marche-a-droite-1.png")),
            new Texture(Gdx.files.internal("images/png/marche-a-droite-2.png")),
            new Texture(Gdx.files.internal("images/png/marche-a-droite-3.png")),
            new Texture(Gdx.files.internal("images/png/marche-a-droite-4.png")),
            new Texture(Gdx.files.internal("images/png/marche-a-droite-5.png")),
            new Texture(Gdx.files.internal("images/png/marche-a-gauche-1.png")),
            new Texture(Gdx.files.internal("images/png/marche-a-gauche-2.png")),
            new Texture(Gdx.files.internal("images/png/marche-a-gauche-3.png")),
            new Texture(Gdx.files.internal("images/png/marche-a-gauche-4.png")),
            new Texture(Gdx.files.internal("images/png/marche-a-gauche-5.png")),
            new Texture(Gdx.files.internal("images/png/marche-de-dos-1.png")),
            new Texture(Gdx.files.internal("images/png/marche-de-dos-2.png")),
            new Texture(Gdx.files.internal("images/png/marche-de-dos-3.png")),
            new Texture(Gdx.files.internal("images/png/marche-de-face-1.png")),
            new Texture(Gdx.files.internal("images/png/marche-de-face-2.png")),
            new Texture(Gdx.files.internal("images/png/marche-de-face-3.png"))
        };

        playerIdleFrame = new TextureRegion(playerFrames[0]);

        playerWalkUp = new Animation<>(0.15f,
            new TextureRegion(playerFrames[11]),
            new TextureRegion(playerFrames[12]),
            new TextureRegion(playerFrames[13])
        );
        playerWalkUp.setPlayMode(Animation.PlayMode.LOOP);

        playerWalkDown = new Animation<>(0.15f,
            new TextureRegion(playerFrames[14]),
            new TextureRegion(playerFrames[15]),
            new TextureRegion(playerFrames[16])
        );
        playerWalkDown.setPlayMode(Animation.PlayMode.LOOP);

        playerWalkRight = new Animation<>(0.15f,
            new TextureRegion(playerFrames[1]),
            new TextureRegion(playerFrames[2]),
            new TextureRegion(playerFrames[3]),
            new TextureRegion(playerFrames[4]),
            new TextureRegion(playerFrames[5])
        );
        playerWalkRight.setPlayMode(Animation.PlayMode.LOOP);

        playerWalkLeft = new Animation<>(0.15f,
            new TextureRegion(playerFrames[6]),
            new TextureRegion(playerFrames[7]),
            new TextureRegion(playerFrames[8]),
            new TextureRegion(playerFrames[9]),
            new TextureRegion(playerFrames[10])
        );
        playerWalkLeft.setPlayMode(Animation.PlayMode.LOOP);

        // Taille et position du joueur
        playerWidth = daselIdleFrame.getRegionWidth() * 2f;
        playerHeight = daselIdleFrame.getRegionHeight() * 2f;
        playerX = 150;
        playerY = 150;

        // Enemy fixe (à droite de Dasel)
        enemyTexture = new Texture(Gdx.files.internal("images/dasel/dasel de devant qui bouge pas.png"));
        enemy = new Enemy(500, 300, enemyTexture, 50);

        // Dialogues
        font = new BitmapFont();
        font.getData().setScale(2f);
        Label.LabelStyle style = new Label.LabelStyle(font, Color.WHITE);

        dialogues = new String[]{
            "Je... je viens de voir Valentine se faire attraper.",
            "Avant que j'aie le temps de réagir, il l'a attrapée.",
            "Aide-moi... je t'en supplie."
        };
        currentText = dialogues[dialogueIndex];

        dialogueLabel = new Label("", style);
        dialogueLabel.setWrap(true);

        dialogueTable = new Table();
        float padding = 30f;
        float tableWidth = Gdx.graphics.getWidth() - playerWidth - 2 * padding;
        float tableHeight = Gdx.graphics.getHeight() * 0.35f;

        dialogueTable.setSize(tableWidth, tableHeight);
        dialogueTable.setPosition(playerWidth + padding, padding);
        dialogueTable.add(dialogueLabel)
            .width(tableWidth - padding)
            .expandY()
            .bottom()
            .left();

        stage.addActor(dialogueTable);
    }

    /**
     * Met à jour le tutoriel chaque frame
     * Gère l'effet lettre par lettre et le passage aux dialogues suivants
     * @param deltaTime temps écoulé depuis la dernière frame
     */
    @Override
    public void update(float deltaTime) {
        if (!started) {
            startDelay -= deltaTime;
            if (startDelay <= 0) started = true;
        }

        animationTime += deltaTime;

        float mapWidth = background.getWidth();
        float mapHeight = background.getHeight();

        // Dans la méthode update(), partie déplacement :
        if (!dialogueVisible) {
            float dx = 0, dy = 0;
            float speed = 200f;

            if (Gdx.input.isKeyPressed(Input.Keys.RIGHT) || Gdx.input.isKeyPressed(Input.Keys.D)) dx += speed * deltaTime;
            if (Gdx.input.isKeyPressed(Input.Keys.LEFT) || Gdx.input.isKeyPressed(Input.Keys.A)) dx -= speed * deltaTime;
            if (Gdx.input.isKeyPressed(Input.Keys.UP) || Gdx.input.isKeyPressed(Input.Keys.W)) dy += speed * deltaTime;
            if (Gdx.input.isKeyPressed(Input.Keys.DOWN) || Gdx.input.isKeyPressed(Input.Keys.S)) dy -= speed * deltaTime;

            if (dx > 0) currentDirection = Direction.RIGHT;
            else if (dx < 0) currentDirection = Direction.LEFT;
            else if (dy > 0) currentDirection = Direction.UP;
            else if (dy < 0) currentDirection = Direction.DOWN;
            else currentDirection = Direction.IDLE;

            playerX = Math.max(0, Math.min(playerX + dx, mapWidth - playerWidth));
            playerY = Math.max(0, Math.min(playerY + dy, mapHeight - playerHeight));

            // Vérifier interaction avec enemy (touche E)
            if (Gdx.input.isKeyJustPressed(inputManager.getActionKey())) {
                if (enemy.isInRange(playerX, playerY)) {
                    System.out.println("Combat avec l'enemy !");
                    GameStateManager.getInstance(game).setState(GameState.COMBAT);
                }
            }

            // Camera
            float cameraHalfWidth = camera.viewportWidth / 2f;
            float cameraHalfHeight = camera.viewportHeight / 2f;
            float camX = Math.max(cameraHalfWidth, Math.min(playerX + playerWidth / 2f, mapWidth - cameraHalfWidth));
            float camY = Math.max(cameraHalfHeight, Math.min(playerY + playerHeight / 2f, mapHeight - cameraHalfHeight));
            camera.position.set(camX, camY, 0);
        }

        if (started && dialogueVisible && currentCharIndex < currentText.length()) {
            textTimer += deltaTime;
            float charSpeed = 0.03f;
            if (textTimer >= charSpeed) {
                currentCharIndex++;
                dialogueLabel.setText(currentText.substring(0, currentCharIndex));
                textTimer = 0f;
            }
        }

        if (Gdx.input.justTouched() && dialogueVisible) {
            if (currentCharIndex < currentText.length()) {
                currentCharIndex = currentText.length();
                dialogueLabel.setText(currentText);
            } else {
                dialogueIndex++;
                if (dialogueIndex < dialogues.length) {
                    currentText = dialogues[dialogueIndex];
                    currentCharIndex = 0;
                    dialogueLabel.setText("");
                } else {
                    dialogueVisible = false;
                    dialogueTable.setVisible(false);
                }
            }
        }

        camera.update();
        stage.act(deltaTime);
    }

    /**
     * Dessine le fond, le perso et le stage
     */
    @Override
    public void render() {
        renderer.clear(0, 0, 0, 1);
        renderer.setProjectionMatrix(camera.combined);

        renderer.begin();
        renderer.draw(background, 0, 0);

        // Dasel
        renderer.draw(daselIdleFrame, daselX, daselY, playerWidth, playerHeight);

        // Enemy
        enemy.render(renderer);

        // Player
        TextureRegion frame;
        switch (currentDirection) {
            case RIGHT: frame = playerWalkRight.getKeyFrame(animationTime); break;
            case LEFT: frame = playerWalkLeft.getKeyFrame(animationTime); break;
            case UP: frame = playerWalkUp.getKeyFrame(animationTime); break;
            case DOWN: frame = playerWalkDown.getKeyFrame(animationTime); break;
            default: frame = playerIdleFrame; break;
        }
        renderer.draw(frame, playerX, playerY, playerWidth, playerHeight);

        renderer.end();
        stage.draw();
    }

    @Override
    public void resize(int width, int height) {
        if (stage != null) stage.getViewport().update(width, height, true);
        camera.setToOrtho(false, width, height);
    }

    @Override
    public void cleanup() {
        stage.dispose();
        font.dispose();
        background.dispose();
        enemyTexture.dispose();
        for (Texture t : daselFrames) t.dispose();
        for (Texture t : playerFrames) t.dispose();
    }
}
