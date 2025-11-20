package io.github.epitale.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.utils.viewport.ScreenViewport;

import io.github.epitale.core.BaseScreen;
import io.github.epitale.core.IRenderer;
import io.github.epitale.dialogues.DialogueManager;
import io.github.epitale.dialogues.DialogueBox;
import io.github.epitale.entity.Player;

/**
 * Écran principal du jeu
 * Gère le rendu du joueur, de la carte et le système de dialogues
 */
public class GameScreen extends BaseScreen {

    private Stage stage;
    private OrthographicCamera camera;

    private Texture background;
    private Player player;

    private DialogueManager dialogueManager;
    private DialogueBox dialogueBox;

    private Animation<TextureRegion> walkAnimation;
    private TextureRegion idleFrame;

    private float animationTime = 0;

    /**
     * Constructeur du GameScreen
     * @param renderer le moteur de rendu abstrait
     */
    public GameScreen(IRenderer renderer) {
        super(renderer);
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

        // --- BACKGROUND ---
        background = new Texture("images/dasel/Spawn.png");
        background.setFilter(Texture.TextureFilter.Nearest, Texture.TextureFilter.Nearest);

        // --- PLAYER SPRITES ---
        Texture idle = new Texture("images/dasel/dasel de devant qui bouge pas.png");
        Texture walk1 = new Texture("images/dasel/dasel marche a droite-1.png");
        Texture walk2 = new Texture("images/dasel/dasel marche a droite-2.png");

        idleFrame = new TextureRegion(idle);
        walkAnimation = new Animation<>(0.15f, new TextureRegion(walk1), new TextureRegion(walk2));

        // --- PLAYER INSTANCE ---
        player = new Player(150, 150, idleFrame, walkAnimation);

        // --- DIALOGUE SYSTEM ---
        dialogueManager = DialogueManager.getInstance();
        String[] lines = dialogueManager.getDialogueLines("intro"); // récupère les lignes depuis le JSON
        dialogueBox = new DialogueBox(stage, lines);
    }

    /**
     * Mise à jour logique du jeu
     * @param delta temps écoulé depuis la dernière frame
     */
    @Override
    public void update(float delta) {
        animationTime += delta;

        // --- DIALOGUE ---
        if (dialogueBox.isVisible()) {
            dialogueBox.update(delta);

            if (Gdx.input.justTouched()) {
                dialogueBox.next();
            }

            return; // tant que le dialogue est visible, le joueur ne bouge pas
        }

        // --- PLAYER UPDATE ---
        player.update(delta);
        updateCamera();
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
     * Rendu graphique de l'écran
     */
    @Override
    public void render() {
        renderer.clear(0, 0, 0, 1);
        renderer.setProjectionMatrix(camera.combined);

        renderer.begin();

        // --- WORLD ---
        renderer.draw(background, 0, 0);

        // --- PLAYER ---
        player.render(renderer);

        renderer.end();

        // --- UI ---
        stage.draw();
    }

    /**
     * Gestion du redimensionnement de la fenêtre
     * @param width nouvelle largeur
     * @param height nouvelle hauteur
     */
    @Override
    public void resize(int width, int height) {
        stage.getViewport().update(width, height, true);
        camera.setToOrtho(false, width, height);
    }

    /**
     * Libération des ressources
     */
    @Override
    public void cleanup() {
        stage.dispose();
        background.dispose();
    }
}
