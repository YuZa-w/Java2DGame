package io.github.epitale.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import io.github.epitale.Main;
import io.github.epitale.core.BaseScreen;
import io.github.epitale.core.IRenderer;
import io.github.epitale.entity.Enemy;
import io.github.epitale.maps.AbstractMap;
import io.github.epitale.screens.exploration.ExplorationDialogue;
import io.github.epitale.screens.fight.*;
import io.github.epitale.utils.GameStateManager;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * ecran de combat undertale
 * affiche le boss, sa barre de vie et le mini-jeu d esquive
 * gere les degats, le game over et la victoire
 */
public class FightScreen extends BaseScreen {

    private final Main game;
    private Stage stage;
    private OrthographicCamera gameCamera;
    private Viewport gameViewport;
    private ShapeRenderer shapeRenderer;
    private BitmapFont font;
    private BitmapFont smallFont;

    private Enemy boss;
    private Texture bossTexture;
    private float bossX, bossY;
    private float bossWidth, bossHeight;
    private String bossName;

    private ExplorationDialogue dialogue;
    private boolean dialogueLaunched = false;
    private boolean combatStarted = false;

    private BattleBox battleBox;
    private PlayerHeart playerHeart;
    private BossHealthBar bossHealthBar;
    private PlayerHealthBar playerHealthBar;
    private ProjectilePattern pattern;
    private List<Projectile> projectiles;

    private static final float VIRTUAL_WIDTH = 1280f;
    private static final float VIRTUAL_HEIGHT = 720f;

    private int playerMaxHp = 100;
    private int playerCurrentHp = 100;

    private float survivalTimer = 0f;
    private float survivalRequired = 5f;
    private int survivalDamage = 10;

    private boolean gameOver = false;
    private boolean victory = false;
    private float endTimer = 0f;

    private static final String FINAL_VICTORY_TEXT =
        "Tu as vaincu le Roi Ludovick.\nValentine est sauvée, et le village est libéré.";
    private static final String DEFEAT_TEXT =
        "N'abandonne pas, toi seul peut y arriver...";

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
        AbstractMap.restartActiveMapMusic();

        gameCamera = new OrthographicCamera();
        gameViewport = new FitViewport(VIRTUAL_WIDTH, VIRTUAL_HEIGHT, gameCamera);
        gameCamera.position.set(VIRTUAL_WIDTH / 2f, VIRTUAL_HEIGHT / 2f, 0);
        gameCamera.update();

        font = new BitmapFont();
        font.getData().setScale(2f);
        font.getRegion().getTexture().setFilter(
            Texture.TextureFilter.Linear,
            Texture.TextureFilter.Linear
        );

        smallFont = new BitmapFont();
        smallFont.getData().setScale(1.3f);
        smallFont.getRegion().getTexture().setFilter(
            Texture.TextureFilter.Linear,
            Texture.TextureFilter.Linear
        );

        boss = GameStateManager.getInstance(game).getCurrentEnemy();

        if (boss != null) {

            if (boss.getBossId().equals("boss1")) {
                bossName = "Felipe";
            } else if (boss.getBossId().equals("boss2")) {
                bossName = "Roi Ludovick";
            } else {
                bossName = "Boss";
            }

            String texturePath = "entities/" + boss.getBossId() + ".png";
            bossTexture = new Texture(Gdx.files.internal(texturePath));

            if (boss.getBossId().equals("boss2")) {

                float maxBossHeight = VIRTUAL_HEIGHT * 0.25f;
                float ratio = maxBossHeight / bossTexture.getHeight();
                bossWidth = bossTexture.getWidth() * ratio;
                bossHeight = bossTexture.getHeight() * ratio;
                bossX = (VIRTUAL_WIDTH - bossWidth) / 2f;
                bossY = VIRTUAL_HEIGHT - bossHeight - 30f;
            } else {

                float maxBossHeight = VIRTUAL_HEIGHT * 0.3f;
                float ratio = maxBossHeight / bossTexture.getHeight();
                bossWidth = bossTexture.getWidth() * ratio;
                bossHeight = bossTexture.getHeight() * ratio;
                bossX = (VIRTUAL_WIDTH - bossWidth) / 2f;
                bossY = VIRTUAL_HEIGHT - bossHeight - 80f;
            }

            initCombatElements();
        }

        dialogue = new ExplorationDialogue();
        dialogue.initialize(stage);

        initPauseMenu(game);
    }

    /**
     * initialise les elements du combat
     */
    private void initCombatElements() {

        float boxWidth = 400f;
        float boxHeight = 200f;
        float boxX = (VIRTUAL_WIDTH - boxWidth) / 2f;
        float boxY = 100f;
        battleBox = new BattleBox(boxX, boxY, boxWidth, boxHeight);

        float heartX = boxX + boxWidth / 2f - 8f;
        float heartY = boxY + boxHeight / 2f - 8f;
        playerHeart = new PlayerHeart(heartX, heartY);

        float bossBarWidth = 300f;
        float bossBarHeight = 20f;
        float bossBarX;

        if (boss.getBossId().equals("boss2")) {

            bossBarX = (VIRTUAL_WIDTH / 2f) + 50f;
        } else {

            bossBarX = (VIRTUAL_WIDTH - bossBarWidth) / 2f;
        }

        float bossBarY = bossY - 40f;
        bossHealthBar = new BossHealthBar(bossBarX, bossBarY, bossBarWidth, bossBarHeight, boss.getMaxHp());

        float playerBarWidth = 200f;
        float playerBarHeight = 20f;
        float playerBarX = 50f;
        float playerBarY = VIRTUAL_HEIGHT - 50f;
        playerHealthBar = new PlayerHealthBar(playerBarX, playerBarY, playerBarWidth, playerBarHeight, playerMaxHp);

        pattern = new ProjectilePattern(boss.getBossId(), battleBox);
        projectiles = new ArrayList<>();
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
            if (Gdx.input.justTouched()) {
                dialogue.advance();
            }
            stage.act(deltaTime);
            return;
        }

        if (!combatStarted) {
            combatStarted = true;
        }

        updateCombat(deltaTime);
        stage.act(deltaTime);
    }

    /**
     * met a jour la logique du combat
     */
    private void updateCombat(float deltaTime) {
        playerHeart.update(deltaTime, battleBox);
        pattern.update(deltaTime, projectiles);

        survivalTimer += deltaTime;

        if (survivalTimer >= survivalRequired) {
            boss.takeDamage(survivalDamage);
            survivalTimer = 0f;
            System.out.println("Survie parfaite ! Boss prend " + survivalDamage + " degats ! HP : " + boss.getCurrentHp());
        }

        Iterator<Projectile> iter = projectiles.iterator();
        while (iter.hasNext()) {
            Projectile proj = iter.next();
            proj.update(deltaTime);

            if (proj.collidesWith(playerHeart)) {
                int damage = getDamageFromBoss();
                takeDamage(damage);
                survivalTimer = 0f;
                iter.remove();
                continue;
            }

            if (proj.getY() < battleBox.getY() - 50) {
                iter.remove();
            }
        }

        bossHealthBar.setCurrentHp(boss.getCurrentHp());
        playerHealthBar.setCurrentHp(playerCurrentHp);

        if (playerCurrentHp <= 0) {
            gameOver = true;
        }
        if (boss.getCurrentHp() <= 0) {
            victory = true;
        }
    }

    /**
     * retourne les degats infliges par le boss actuel
     */
    private int getDamageFromBoss() {
        if (boss.getBossId().equals("boss1")) {
            return 20;
        } else if (boss.getBossId().equals("boss2")) {
            return 50;
        }
        return 10;
    }

    /**
     * le joueur prend des degats
     */
    private void takeDamage(int damage) {
        playerCurrentHp = Math.max(0, playerCurrentHp - damage);
        playerHealthBar.takeDamage(damage);
        System.out.println("HIT ! Joueur HP : " + playerCurrentHp);
    }

    /**
     * gere l etat de fin (game over ou victoire)
     */
    private void handleEndState(float deltaTime) {
        endTimer += deltaTime;

        float waitTime = victory ? 2f : 4f;
        if (endTimer >= waitTime) {
            Gdx.app.postRunnable(new Runnable() {
                @Override
                public void run() {
                    if (victory) {
                        if (boss != null && boss.getBossId().equals("boss2")) {
                            game.setScreen(new BadEndScreen(game, FINAL_VICTORY_TEXT));
                        } else {
                            GameStateManager.getInstance(game).returnToExplorationAfterVictory();
                        }
                    } else {
                        GameStateManager.getInstance(game).returnToExploration();
                    }
                }
            });
            endTimer = -999f;
        }
    }

    @Override
    public void render() {
        renderer.clear(0, 0, 0, 1);

        gameViewport.apply();
        renderer.setProjectionMatrix(gameCamera.combined);
        shapeRenderer.setProjectionMatrix(gameCamera.combined);

        renderer.begin();
        if (bossTexture != null) {
            renderer.draw(bossTexture, bossX, bossY, bossWidth, bossHeight);
        }
        renderer.end();

        if (combatStarted && !gameOver && !victory) {
            bossHealthBar.render(shapeRenderer);
            playerHealthBar.render(shapeRenderer);
            battleBox.render(shapeRenderer);
            playerHeart.render(shapeRenderer);

            for (Projectile proj : projectiles) {
                proj.render(shapeRenderer);
            }

            renderSurvivalBar();
        }

        if (combatStarted && !gameOver && !victory) {
            renderLabels();
        }

        if (gameOver) {
            renderGameOver();
        } else if (victory) {
            renderVictory();
        }

        stage.draw();

        if (pauseMenu != null) {
            pauseMenu.render();
        }
    }

    /**
     * affiche la barre de progression de survie
     */
    private void renderSurvivalBar() {
        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
        shapeRenderer.setColor(Color.CYAN);

        float barWidth = 150f;
        float barHeight = 10f;
        float barX = VIRTUAL_WIDTH - barWidth - 50f;
        float barY = VIRTUAL_HEIGHT - 70f;

        float progress = survivalTimer / survivalRequired;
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
        com.badlogic.gdx.graphics.g2d.GlyphLayout bossLayout =
            new com.badlogic.gdx.graphics.g2d.GlyphLayout(smallFont, bossName);

        float bossNameX;
        if (boss.getBossId().equals("boss2")) {
            bossNameX = bossHealthBar.getX() + 10;
        } else {
            bossNameX = (VIRTUAL_WIDTH - bossLayout.width) / 2f;
        }

        float bossNameY = bossHealthBar.getY() + 40;
        smallFont.draw(renderer.getSpriteBatch(), bossName, bossNameX, bossNameY);

        smallFont.setColor(Color.GREEN);
        float playerNameX = playerHealthBar.getX() + 5;
        float playerNameY = playerHealthBar.getY() + 40;
        smallFont.draw(renderer.getSpriteBatch(), "Voyageur", playerNameX, playerNameY);

        smallFont.setColor(Color.CYAN);
        float timeRemaining = survivalRequired - survivalTimer;
        String timerText = String.format("Esquive : %.1fs", timeRemaining);
        com.badlogic.gdx.graphics.g2d.GlyphLayout timerLayout =
            new com.badlogic.gdx.graphics.g2d.GlyphLayout(smallFont, timerText);
        float timerX = VIRTUAL_WIDTH - timerLayout.width - 50;
        float timerY = VIRTUAL_HEIGHT - 95;
        smallFont.draw(renderer.getSpriteBatch(), timerText, timerX, timerY);

        renderer.end();
    }

    /**
     * affiche l ecran de game over
     */
    private void renderGameOver() {
        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
        shapeRenderer.setColor(0, 0, 0, 0.9f);
        shapeRenderer.rect(0, 0, VIRTUAL_WIDTH, VIRTUAL_HEIGHT);
        shapeRenderer.end();

        renderer.begin();

        String text = "DÉFAITE";
        font.setColor(Color.RED);

        float textX = (VIRTUAL_WIDTH - 240) / 2f;
        float textY = (VIRTUAL_HEIGHT / 2f) + 20f;

        font.draw(renderer.getSpriteBatch(), text, textX, textY);

        if (endTimer >= 2f) {
            smallFont.setColor(Color.WHITE);
            com.badlogic.gdx.graphics.g2d.GlyphLayout layout =
                new com.badlogic.gdx.graphics.g2d.GlyphLayout(smallFont, DEFEAT_TEXT);
            float messageX = (VIRTUAL_WIDTH - layout.width) / 2f;
            float messageY = textY - 70f;
            smallFont.draw(renderer.getSpriteBatch(), DEFEAT_TEXT, messageX, messageY);
        }

        renderer.end();
    }

    /**
     * affiche l ecran de victoire
     */
    private void renderVictory() {
        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
        shapeRenderer.setColor(0, 0, 0, 0.9f);
        shapeRenderer.rect(0, 0, VIRTUAL_WIDTH, VIRTUAL_HEIGHT);
        shapeRenderer.end();

        renderer.begin();

        String text = "VICTOIRE !";
        font.setColor(Color.YELLOW);

        float textX = (VIRTUAL_WIDTH - 280) / 2f;
        float textY = (VIRTUAL_HEIGHT / 2f) + 20f;

        font.draw(renderer.getSpriteBatch(), text, textX, textY);
        renderer.end();
    }

    @Override
    public void resize(int width, int height) {
        super.resize(width, height);

        if (stage != null) {
            stage.getViewport().update(width, height, true);
        }

        if (gameViewport != null) {
            gameViewport.update(width, height, true);
            gameCamera.update();
        }
    }

    @Override
    public void cleanup() {
        System.out.println("[FIGHT] Nettoyage des ressources...");

        if (bossTexture != null) {
            bossTexture.dispose();
            bossTexture = null;
        }
        if (dialogue != null) {
            dialogue.dispose();
            dialogue = null;
        }
        if (stage != null) {
            stage.dispose();
            stage = null;
        }
        if (shapeRenderer != null) {
            shapeRenderer.dispose();
            shapeRenderer = null;
        }
        if (font != null) {
            font.dispose();
            font = null;
        }
        if (smallFont != null) {
            smallFont.dispose();
            smallFont = null;
        }
        if (pauseMenu != null) {
            pauseMenu.dispose();
            pauseMenu = null;
        }

        System.out.println("[FIGHT] Ressources nettoyées");
    }
}
