package io.github.epitale.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import io.github.epitale.GameState;
import io.github.epitale.Main;
import io.github.epitale.core.BaseScreen;
import io.github.epitale.core.IRenderer;
import io.github.epitale.screens.options.NouvellePartieEcran;
import io.github.epitale.utils.GameStateManager;

/**
 * Écran du tutoriel
 * Montre l'intro avec Dasel qui parle lettre par lettre
 */
public class TutorialScreen extends BaseScreen {

    private final Main game;
    private Stage stage;
    private Label dialogueLabel;
    private Table dialogueTable;

    private String[] dialogues;       // plusieurs dialogues
    private int dialogueIndex = 0;    // index du dialogue actuel
    private String currentText;       // texte actuel
    private int currentCharIndex = 0; // index du caractère pour effet lettre par lettre
    private float timer = 0f;
    private final float charSpeed = 0.03f; // vitesse du texte
    private boolean dialogueVisible = true;
    private boolean persoVisible = true;
    private String fullText;
    private int currentIndex = 0;
    private float timer = 0f;
    private Texture background;
    private Texture character;
    private BitmapFont font;
    private OrthographicCamera camera;
    private float startDelay = 3f;
    private boolean started = false;
    private float charWidth;
    private float charHeight;
    private float charX;
    private float charY;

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

        stage = new Stage(new ScreenViewport());
        Gdx.input.setInputProcessor(stage);

        background = new Texture(Gdx.files.internal("images/Spawn.png"));
        character = new Texture(Gdx.files.internal("images/dasel.png"));

        font = new BitmapFont();
        font.getData().setScale(2f);

        dialogues = new String[]{
            "Je... je viens de voir Valentine se faire attraper. Ce truc... ce monstre, il est sorti de l'ombre sans un son.",
            "Avant que j'aie le temps de réagir, il l'a attrapée et l'a traînée vers le sous-sol.",
            "Aide-moi... je t'en supplie."
        };
        currentText = dialogues[dialogueIndex];

        camera = new OrthographicCamera();
        camera.setToOrtho(false, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());

        float scale = 6f;
        charWidth = character.getWidth() * scale;
        charHeight = character.getHeight() * scale;
        charX = 0;
        charY = -(character.getHeight() * scale * 0.15f);

        Label.LabelStyle style = new Label.LabelStyle(font, Color.WHITE);
        dialogueLabel = new Label("", style);
        dialogueLabel.setWrap(true);

        dialogueTable = new Table();
        float padding = 30f;
        float tableX = charWidth + padding;
        float tableY = padding;
        float tableWidth = Gdx.graphics.getWidth() - charWidth - 2 * padding;
        float tableHeight = Gdx.graphics.getHeight() * 0.35f;

        dialogueTable.setSize(tableWidth, tableHeight);
        dialogueTable.setPosition(tableX, tableY);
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
        final float charSpeed = 0.05f;

        Gdx.gl.glClearColor(0, 0, 0, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        camera.update();
        game.batch.setProjectionMatrix(camera.combined);

        game.batch.begin();
        game.batch.draw(background, 0, 0, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        if (persoVisible) {
            game.batch.draw(character, charX, charY, charWidth, charHeight);
        }
        game.batch.end();

        if (!started) {
            startDelay -= delta;
            if (startDelay <= 0) {
                started = true;
            }
        }

        if (started) {
            timer += delta;
            if (timer >= charSpeed && currentCharIndex < currentText.length()) {
                currentCharIndex++;
                dialogueLabel.setText(currentText.substring(0, currentCharIndex));
                timer = 0f;
            }
        }

        stage.act(delta);
        stage.draw();

        // Gère le clic pour avancer dans le dialogue
        if (Gdx.input.justTouched() && dialogueVisible) {

            if (currentCharIndex < currentText.length()) {
                currentCharIndex = currentText.length();
                dialogueLabel.setText(currentText);
            }

            else {
                dialogueIndex++;
                if (dialogueIndex < dialogues.length) {
                    currentText = dialogues[dialogueIndex];
                    currentCharIndex = 0;
                    dialogueLabel.setText("");
                } else {
                    dialogueVisible = false;
                    dialogueTable.setVisible(false);
                    persoVisible = false;
                }
            }
        }

        stage.act(deltaTime);
    }

    /**
     * Dessine le fond, le perso et le stage
     */
    @Override
    public void render() {
        renderer.clear(0, 0, 0, 1);

        camera.update();

        renderer.begin();
        renderer.draw(background, 0, 0,
            Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        renderer.draw(character, 50, 100,
            character.getWidth() * 2f, character.getHeight() * 2f);
        renderer.end();

        stage.draw();
    }

    /**
     * Gère le redimensionnement de la fenêtre
     * @param width nouvelle largeur
     * @param height nouvelle hauteur
     */
    @Override
    public void resize(int width, int height) {
        stage.getViewport().update(width, height, true);
        camera.setToOrtho(false, width, height);
    }

    /**
     * Appeler quand le jeu se met en pause
     */
    @Override public void pause() {}

    /**
     * Appeler quand le jeu reprend après une pause
     */
    @Override public void resume() {}

    /**
     * Appeler quand on quitte l'écran
     */
    @Override public void hide() {}

    /**
     * Libère toutes les ressources
     */
    @Override
    public void dispose() {
        stage.dispose();
        font.dispose();
        background.dispose();
        character.dispose();
    }

    /**
     * Nettoie les ressources
     */
    @Override
    public void cleanup() {
        if (stage != null) stage.dispose();
        if (font != null) font.dispose();
        if (background != null) background.dispose();
        if (character != null) character.dispose();
    }
}
