package io.github.epitale.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import io.github.epitale.Main;
import io.github.epitale.core.BaseScreen;
import io.github.epitale.core.IRenderer;
import io.github.epitale.entity.Enemy;
import io.github.epitale.screens.ui.DialogueBox;
import io.github.epitale.screens.fight.BattleBox;
import io.github.epitale.screens.fight.BossConfig;
import io.github.epitale.screens.fight.CombatManager;
import io.github.epitale.screens.fight.HealthBar;
import io.github.epitale.screens.fight.Projectile;
import io.github.epitale.utils.DisplayConstants;
import io.github.epitale.utils.GameStateManager;

/**
 * ecran de combat undertale
 * gere le rendu du boss, des barres de vie et du mini-jeu d'esquive
 * la logique de combat est deleguee a CombatManager
 */
public class FightScreen extends BaseScreen {

    private final Main game;
    private Stage stage;
    private OrthographicCamera gameCamera;
    private Viewport gameViewport;
    private ShapeRenderer shapeRenderer;
    private BitmapFont font;
    private BitmapFont smallFont;
    private final GlyphLayout glyphLayout = new GlyphLayout();

    private Enemy boss;
    private Texture bossTexture;
    private float bossX, bossY;
    private float bossWidth, bossHeight;
    private String bossName;

    private DialogueBox dialogue;
    private boolean dialogueLaunched = false;
    private boolean combatStarted    = false;

    private CombatManager combatManager;
    private HealthBar bossHealthBar;
    private HealthBar playerHealthBar;

    private boolean gameOver    = false;
    private boolean victory     = false;
    private float   endTimer    = 0f;
    private boolean endHandled  = false;
    private boolean cleanedUp   = false;

    private static final float VIRTUAL_WIDTH  = DisplayConstants.VIRTUAL_WIDTH;
    private static final float VIRTUAL_HEIGHT = DisplayConstants.VIRTUAL_HEIGHT;

    public FightScreen(Main game, IRenderer renderer) {
        super(renderer);
        this.game = game;
    }

    @Override
    public void onEnter() {
        super.onEnter();

        stage = new Stage(new ScreenViewport());
        Gdx.input.setInputProcessor(stage);
        shapeRenderer = new ShapeRenderer();

        gameCamera = new OrthographicCamera();
        gameViewport = new FitViewport(VIRTUAL_WIDTH, VIRTUAL_HEIGHT, gameCamera);
        gameCamera.position.set(VIRTUAL_WIDTH / 2f, VIRTUAL_HEIGHT / 2f, 0);
        gameCamera.update();

        font = new BitmapFont();
        font.getData().setScale(2f);
        font.getRegion().getTexture().setFilter(Texture.TextureFilter.Linear, Texture.TextureFilter.Linear);

        smallFont = new BitmapFont();
        smallFont.getData().setScale(1.3f);
        smallFont.getRegion().getTexture().setFilter(Texture.TextureFilter.Linear, Texture.TextureFilter.Linear);

        boss = GameStateManager.getInstance().getCurrentEnemy();

        if (boss != null) {
            BossConfig config = BossConfig.forId(boss.getBossId());
            bossName = config.name;

            try {
                bossTexture = new Texture(Gdx.files.internal(config.texturePath));
            } catch (Exception e) {
                Gdx.app.error("FightScreen", "Texture boss introuvable : " + config.texturePath);
            }

            if (bossTexture != null) {
                positionBoss();
            }

            initCombatElements();
        }

        dialogue = new DialogueBox();
        dialogue.initialize(stage);

        initPauseMenu(game);
    }

    /**
     * calcule la position et la taille d'affichage du boss
     */
    private void positionBoss() {
        float maxHeight = boss.getBossId().equals(BossConfig.BOSS_ID_2)
            ? VIRTUAL_HEIGHT * 0.25f
            : VIRTUAL_HEIGHT * 0.3f;
        float yOffset = boss.getBossId().equals(BossConfig.BOSS_ID_2) ? 30f : 80f;

        float ratio = maxHeight / bossTexture.getHeight();
        bossWidth  = bossTexture.getWidth()  * ratio;
        bossHeight = bossTexture.getHeight() * ratio;
        bossX = (VIRTUAL_WIDTH  - bossWidth)  / 2f;
        bossY = VIRTUAL_HEIGHT  - bossHeight  - yOffset;
    }

    /**
     * initialise la battle box, le gestionnaire de combat et les barres de vie
     */
    private void initCombatElements() {
        float boxWidth  = 400f;
        float boxHeight = 200f;
        float boxX = (VIRTUAL_WIDTH - boxWidth) / 2f;
        float boxY = 100f;
        BattleBox battleBox = new BattleBox(boxX, boxY, boxWidth, boxHeight);

        combatManager = new CombatManager(boss, battleBox);

        float bossBarWidth = 300f, bossBarHeight = 20f;
        bossHealthBar = new HealthBar(
            (VIRTUAL_WIDTH - bossBarWidth) / 2f, bossY - 40f,
            bossBarWidth, bossBarHeight, boss.getMaxHp(), Color.YELLOW);

        float playerBarWidth = 200f, playerBarHeight = 20f;
        playerHealthBar = new HealthBar(
            50f, VIRTUAL_HEIGHT - 50f,
            playerBarWidth, playerBarHeight, combatManager.getPlayerMaxHp(), Color.GREEN);
    }

    @Override
    protected void resumeInputProcessor() {
        Gdx.input.setInputProcessor(stage);
    }

    @Override
    public void update(float deltaTime) {
        if (gameOver || victory) {
            handleEndState(deltaTime);
            return;
        }

        handlePauseInput();
        if (isPaused()) {
            pauseMenu.update(deltaTime);
            return;
        }

        if (!dialogueLaunched && boss != null) {
            dialogue.startDialogue(boss.getBossId());
            dialogueLaunched = true;
        }

        dialogue.update(deltaTime);

        if (dialogue.isDialogueVisible()) {
            if (Gdx.input.justTouched()) dialogue.advance();
            stage.act(deltaTime);
            return;
        }

        if (!combatStarted) combatStarted = true;

        combatManager.update(deltaTime);
        bossHealthBar.setCurrentHp(combatManager.getBossHp());
        playerHealthBar.setCurrentHp(combatManager.getPlayerHp());
        gameOver = combatManager.isGameOver();
        victory  = combatManager.isVictory();

        stage.act(deltaTime);
    }

    /**
     * gere l'attente avant retour a l'exploration (game over ou victoire)
     */
    private void handleEndState(float deltaTime) {
        if (endHandled) return;
        endTimer += deltaTime;
        if (endTimer >= 2f) {
            endHandled = true;
            Gdx.app.postRunnable(() -> {
                if (victory) {
                    GameStateManager.getInstance().returnToExplorationAfterVictory();
                } else {
                    GameStateManager.getInstance().returnToExploration();
                }
            });
        }
    }

    @Override
    public void render() {
        if (cleanedUp) return;
        renderer.clear(0, 0, 0, 1);

        gameViewport.apply();
        renderer.setProjectionMatrix(gameCamera.combined);
        shapeRenderer.setProjectionMatrix(gameCamera.combined);

        renderer.begin();
        if (bossTexture != null) renderer.draw(bossTexture, bossX, bossY, bossWidth, bossHeight);
        renderer.end();

        if (combatStarted && !gameOver && !victory) {
            bossHealthBar.render(shapeRenderer);
            playerHealthBar.render(shapeRenderer);
            combatManager.getBattleBox().render(shapeRenderer);
            combatManager.getPlayerHeart().render(shapeRenderer);
            for (Projectile proj : combatManager.getProjectiles()) proj.render(shapeRenderer);
            renderSurvivalBar();
            renderLabels();
        }

        if (gameOver)        renderEndScreen("GAME OVER",  Color.RED);
        else if (victory)    renderEndScreen("VICTOIRE !", Color.YELLOW);

        stage.draw();
        if (pauseMenu != null) pauseMenu.render();
    }

    /**
     * affiche la barre de progression de survie
     */
    private void renderSurvivalBar() {
        float barWidth = 150f, barHeight = 10f;
        float barX = VIRTUAL_WIDTH - barWidth - 50f;
        float barY = VIRTUAL_HEIGHT - 70f;
        float progress = combatManager.getSurvivalTimer() / combatManager.getSurvivalRequired();

        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
        shapeRenderer.setColor(Color.CYAN);
        shapeRenderer.rect(barX, barY, barWidth * progress, barHeight);
        shapeRenderer.end();

        shapeRenderer.begin(ShapeRenderer.ShapeType.Line);
        shapeRenderer.setColor(Color.WHITE);
        shapeRenderer.rect(barX, barY, barWidth, barHeight);
        shapeRenderer.end();
    }

    /**
     * affiche les noms et le timer de survie
     */
    private void renderLabels() {
        renderer.begin();

        smallFont.setColor(Color.RED);
        glyphLayout.setText(smallFont, bossName);
        smallFont.draw(renderer.getSpriteBatch(), bossName,
            (VIRTUAL_WIDTH - glyphLayout.width) / 2f,
            bossHealthBar.getY() + 40f);

        smallFont.setColor(Color.GREEN);
        smallFont.draw(renderer.getSpriteBatch(), "Voyageur",
            playerHealthBar.getX() + 5f,
            playerHealthBar.getY() + 40f);

        smallFont.setColor(Color.CYAN);
        float timeRemaining = combatManager.getSurvivalRequired() - combatManager.getSurvivalTimer();
        String timerText = String.format("Esquive : %.1fs", timeRemaining);
        glyphLayout.setText(smallFont, timerText);
        smallFont.draw(renderer.getSpriteBatch(), timerText,
            VIRTUAL_WIDTH - glyphLayout.width - 50f,
            VIRTUAL_HEIGHT - 95f);

        renderer.end();
    }

    /**
     * affiche un ecran de fin (game over ou victoire) avec le texte et la couleur donnee
     */
    private void renderEndScreen(String text, Color color) {
        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
        shapeRenderer.setColor(0, 0, 0, 0.9f);
        shapeRenderer.rect(0, 0, VIRTUAL_WIDTH, VIRTUAL_HEIGHT);
        shapeRenderer.end();

        renderer.begin();
        font.setColor(color);
        glyphLayout.setText(font, text);
        font.draw(renderer.getSpriteBatch(), text,
            (VIRTUAL_WIDTH  - glyphLayout.width)  / 2f,
            (VIRTUAL_HEIGHT / 2f) + glyphLayout.height / 2f);
        renderer.end();
    }

    @Override
    public void resize(int width, int height) {
        super.resize(width, height);
        if (stage != null)        stage.getViewport().update(width, height, true);
        if (gameViewport != null) { gameViewport.update(width, height, true); gameCamera.update(); }
    }

    @Override
    public void cleanup() {
        if (cleanedUp) return;
        cleanedUp = true;
        if (bossTexture != null)  { bossTexture.dispose();  bossTexture = null; }
        if (dialogue != null)     { dialogue.dispose();     dialogue    = null; }
        if (stage != null)        { stage.dispose();        stage       = null; }
        if (shapeRenderer != null){ shapeRenderer.dispose(); shapeRenderer = null; }
        if (font != null)         { font.dispose();         font        = null; }
        if (smallFont != null)    { smallFont.dispose();    smallFont   = null; }
        pauseMenu = null;
    }
}
