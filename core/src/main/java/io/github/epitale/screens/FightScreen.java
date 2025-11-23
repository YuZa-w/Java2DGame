package io.github.epitale.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import io.github.epitale.Main;
import io.github.epitale.core.BaseScreen;
import io.github.epitale.core.IRenderer;
import io.github.epitale.entity.Enemy;
import io.github.epitale.screens.exploration.ExplorationDialogue;
import io.github.epitale.utils.GameStateManager;

/**
 * ecran de combat
 * affiche le boss et gère le combat style Undertale
 * recupere le boss courant depuis gamestatemanager
 * affiche sa texture et prepare la logique de combat
 */
public class FightScreen extends BaseScreen {

    private final Main game;
    private Stage stage;

    private Enemy boss;
    private Texture bossTexture;
    private float bossX, bossY;
    private float bossWidth, bossHeight;
/**
 * constructor de l'ecran de combat
 * @param game #reference a l'objet principal du jeu
 * @param renderer #renderer utilise pour dessiner les elements
 * **/

    private ExplorationDialogue dialogue;
    private boolean dialogueLaunched = false;

    public FightScreen(Main game, IRenderer renderer) {
        super(renderer);
        this.game = game;
    }
    
    /**
     * initialisation de l'ecran apres son entree 
     * charge le boss courant depuis gamestatemanager et configure sa texture et position
     * **/

    @Override
    public void onEnter() {
        super.onEnter();

        // Stage pour les dialogues
        stage = new Stage(new ScreenViewport());
        Gdx.input.setInputProcessor(stage);

        boss = GameStateManager.getInstance(game).getCurrentEnemy();

        if (boss != null) {
            String texturePath = "entities/" + boss.getBossId() + ".png";
            bossTexture = new Texture(Gdx.files.internal(texturePath));

            float screenWidth = Gdx.graphics.getWidth();
            float screenHeight = Gdx.graphics.getHeight();

            float maxBossHeight = screenHeight * 0.4f;
            float ratio = maxBossHeight / bossTexture.getHeight();

            bossWidth = bossTexture.getWidth() * ratio;
            bossHeight = bossTexture.getHeight() * ratio;

            bossX = (screenWidth - bossWidth) / 2f;
            bossY = screenHeight - bossHeight - 50f;

            System.out.println("Boss chargé : " + boss.getBossId());
            System.out.println("HP du boss : " + boss.getCurrentHp());
        } else {
            System.err.println("ERREUR : Aucun boss trouvé !");
        }

        dialogue = new ExplorationDialogue();
        dialogue.initialize(stage);

        initPauseMenu(game);
    }
    /**
     * reactive le  stage pour recevoir les entrees utilisateur
     * combat = ne fait rien pour le moment
     * **/
    @Override
    protected void resumeInputProcessor() {
        Gdx.input.setInputProcessor(stage);
    }
    /**
     * @param deltaTime #temps ecoulé depuis la derniere frame
     * 
     * **/
    @Override
    public void update(float deltaTime) {
        handlePauseInput();

        if (isPaused()) {
            pauseMenu.update(deltaTime);
            return;
        }

        if (!dialogueLaunched && boss != null) {
            startBossDialogue();
            dialogueLaunched = true;
        }

        dialogue.update(deltaTime);

        if (dialogue.isDialogueVisible()) {
            if (Gdx.input.justTouched()) {
                dialogue.advance();
            }
            stage.act(deltaTime);
            return;
        }

        stage.act(deltaTime);

        // TODO: Logique de combat ici (après le dialogue)
    }

    /**
     * Lance le dialogue approprié selon le boss
     */
    private void startBossDialogue() {
        String dialogueId = boss.getBossId();

        dialogue.startDialogue(dialogueId);
    }
    /**
     * dessine le boss et les elements de l'écran **/
    @Override
    public void render() {
        renderer.clear(0, 0, 0, 1);

        renderer.begin();

        if (bossTexture != null) {
            renderer.draw(bossTexture, bossX, bossY, bossWidth, bossHeight);
        }

        renderer.end();

        stage.draw();

        if (pauseMenu != null) {
            pauseMenu.render();
        }
    }
    
    /**
     * @param width #nouvelle largeur de lecran
     * @param height #nouvelle hauteur de l'écran
     * **/

    @Override
    public void resize(int width, int height) {
        super.resize(width, height);

        if (bossTexture != null) {
            float maxBossHeight = height * 0.4f;
            float ratio = maxBossHeight / bossTexture.getHeight();

            bossWidth = bossTexture.getWidth() * ratio;
            bossHeight = bossTexture.getHeight() * ratio;

            bossX = (width - bossWidth) / 2f;
            bossY = height - bossHeight - 50f;
        }

        if (stage != null) {
            stage.getViewport().update(width, height, true);
        }
    }
    /**
     * libere les ressources, dispose la texture du boss et le menu pause
     * 
     * **/

    @Override
    public void cleanup() {
        if (bossTexture != null) {
            bossTexture.dispose();
        }
        if (dialogue != null) {
            dialogue.dispose();
        }
        if (stage != null) {
            stage.dispose();
        }
        if (pauseMenu != null) {
            pauseMenu.dispose();
        }
    }
}
