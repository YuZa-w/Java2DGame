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
import io.github.epitale.Main;
import io.github.epitale.core.BaseScreen;
import io.github.epitale.core.IRenderer;

public class GameScreen extends BaseScreen {

    private Stage stage;
    private Label dialogueLabel;
    private Table dialogueTable;

    private String[] dialogues;
    private int dialogueIndex = 0;
    private String currentText;
    private int currentCharIndex = 0;
    private float textTimer = 0f;
    private final float charSpeed = 0.03f;
    private boolean dialogueVisible = true;

    private boolean started = false;
    private float startDelay = 1.5f;

    private Texture background;
    private Texture[] characterFrames;
    private Animation<TextureRegion> walkAnimation;
    private TextureRegion idleFrame;
    private float animationTime = 0f;
    private float charX, charY, charWidth, charHeight;

    private BitmapFont font;
    private OrthographicCamera camera;

    /**
     * Crée l'écran de jeu
     * @param game l'instance principale du jeu
     * @param renderer le renderer pour dessiner
     */
    public GameScreen(Main game, IRenderer renderer) {
        super(renderer);
    }

    /**
     * Initialise tout quand on arrive sur l'écran
     * Charge la map et prépare la caméra
     */
    @Override
    public void onEnter() {
        super.onEnter();

        camera = new OrthographicCamera();
        camera.setToOrtho(false, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());

        stage = new Stage(new ScreenViewport());
        Gdx.input.setInputProcessor(stage);

        background = new Texture(Gdx.files.internal("images/dasel/Spawn.png"));
        background.setFilter(Texture.TextureFilter.Nearest, Texture.TextureFilter.Nearest);

        characterFrames = new Texture[]{
            new Texture(Gdx.files.internal("images/dasel/dasel de devant qui bouge pas.png")),
            new Texture(Gdx.files.internal("images/dasel/dasel marche a droite-1.png")),
            new Texture(Gdx.files.internal("images/dasel/dasel marche a droite-2.png"))
        };

        idleFrame = new TextureRegion(characterFrames[0]);

        charWidth = idleFrame.getRegionWidth() * 2f;
        charHeight = idleFrame.getRegionHeight() * 2f;
        charX = 150;
        charY = 150;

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
        float tableWidth = Gdx.graphics.getWidth() - charWidth - 2 * padding;
        float tableHeight = Gdx.graphics.getHeight() * 0.35f;

        dialogueTable.setSize(tableWidth, tableHeight);
        dialogueTable.setPosition(charWidth + padding, padding);
        dialogueTable.add(dialogueLabel)
            .width(tableWidth - padding)
            .expandY()
            .bottom()
            .left();

        stage.addActor(dialogueTable);
    }

    /**
     * Gère les inputs du joueur
     * D pour dialogue, ÉCHAP pour retour au menu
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

        if (!dialogueVisible) {
            float dx = 0, dy = 0;
            float speed = 200f;

            if (Gdx.input.isKeyPressed(Input.Keys.RIGHT) || Gdx.input.isKeyPressed(Input.Keys.D)) dx += speed * deltaTime;
            if (Gdx.input.isKeyPressed(Input.Keys.LEFT)  || Gdx.input.isKeyPressed(Input.Keys.A)) dx -= speed * deltaTime;
            if (Gdx.input.isKeyPressed(Input.Keys.UP)    || Gdx.input.isKeyPressed(Input.Keys.W)) dy += speed * deltaTime;
            if (Gdx.input.isKeyPressed(Input.Keys.DOWN)  || Gdx.input.isKeyPressed(Input.Keys.S)) dy -= speed * deltaTime;

            charX = Math.max(0, Math.min(charX + dx, mapWidth - charWidth));
            charY = Math.max(0, Math.min(charY + dy, mapHeight - charHeight));

            float cameraHalfWidth = camera.viewportWidth / 2f;
            float cameraHalfHeight = camera.viewportHeight / 2f;

            float camX = Math.max(cameraHalfWidth, Math.min(charX + charWidth / 2f, mapWidth - cameraHalfWidth));
            float camY = Math.max(cameraHalfHeight, Math.min(charY + charHeight / 2f, mapHeight - cameraHalfHeight));

            camera.position.set(camX, camY, 0);
        }

        if (started && dialogueVisible && currentCharIndex < currentText.length()) {
            textTimer += deltaTime;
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
     * Dessine la map et les textes d'aide
     */
    @Override
    public void render() {
        renderer.clear(0, 0, 0, 1);
        renderer.setProjectionMatrix(camera.combined);

        renderer.begin();
        renderer.draw(background, 0, 0);

        if (dialogueVisible) {
            renderer.draw(idleFrame, charX, charY, charWidth, charHeight);
        } else {
            TextureRegion frame = walkAnimation.getKeyFrame(animationTime);
            renderer.draw(frame, charX, charY, charWidth, charHeight);
        }
        renderer.end();

        stage.draw();
    }

    /**
     * Ajuste la caméra quand on redimensionne
     * @param width nouvelle largeur
     * @param height nouvelle hauteur
     */
    @Override
    public void resize(int width, int height) {
        if (stage != null) stage.getViewport().update(width, height, true);
        camera.setToOrtho(false, width, height);
    }

    /**
     * Nettoie tout proprement
     */
    @Override
    public void cleanup() {
        stage.dispose();
        font.dispose();
        background.dispose();
        for (Texture t : characterFrames) t.dispose();
    }
}
