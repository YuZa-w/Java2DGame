package io.github.epitale.utils;

import com.badlogic.gdx.math.Vector2;
import io.github.epitale.GameState;
import io.github.epitale.Main;
import io.github.epitale.adapters.LibGDXRenderer;
import io.github.epitale.adapters.LibGDXScreenAdapter;
import io.github.epitale.core.IRenderer;
import io.github.epitale.core.IScreen;
import io.github.epitale.entity.Enemy;
import io.github.epitale.maps.MapEnum;
import io.github.epitale.screens.*;

/**
 * gestionnaire central des etats du jeu
 * s'occupe de changer d'ecran, de gerer l'etat actuel et l'enemy courant
 */
public class GameStateManager {

    private static GameStateManager instance;
    private final Main game;
    private final IRenderer renderer;
    private GameState currentState;
    private Enemy currentEnemy;
    private MapEnum currentBossMap;
    private Vector2 playerPositionBeforeFight;

    private GameStateManager(Main game) {
        this.game = game;
        this.renderer = new LibGDXRenderer();
        this.currentState = GameState.MENU;
        this.currentEnemy = null;
        this.currentBossMap = null;
        this.playerPositionBeforeFight = null;
    }

    /**
     * recupere l'instance unique
     */
    public static GameStateManager getInstance(Main game) {
        if (instance == null) {
            instance = new GameStateManager(game);
        }
        return instance;
    }

    /**
     * definit l'enemy courant pour le combat
     */
    public void setCurrentEnemy(Enemy enemy) {
        this.currentEnemy = enemy;
    }

    /**
     * recupere l'enemy courant
     */
    public Enemy getCurrentEnemy() {
        return currentEnemy;
    }

    /**
     * definit la map ou se trouve le boss
     */
    public void setCurrentBossMap(MapEnum map) {
        this.currentBossMap = map;
    }

    /**
     * recupere la map du boss
     */
    public MapEnum getCurrentBossMap() {
        return currentBossMap;
    }

    /**
     * sauvegarde la position du joueur avant le combat
     */
    public void setPlayerPositionBeforeFight(float x, float y) {
        this.playerPositionBeforeFight = new Vector2(x, y);
        System.out.println("[GSM] Position joueur sauvegardée : " + x + ", " + y);
    }

    /**
     * retourne a l exploration sur la map du boss (pour game over)
     * retourne au spawn point par defaut
     * LE BOSS RESTE PRESENT
     */
    public void returnToExploration() {
        MapEnum mapToLoad = (currentBossMap != null) ? currentBossMap : MapEnum.SPAWN;
        System.out.println("[GSM] returnToExploration() GAME OVER - Map: " + mapToLoad);

        com.badlogic.gdx.Screen currentScreen = game.getScreen();
        if (currentScreen != null && currentScreen instanceof LibGDXScreenAdapter) {
            currentScreen.hide();
        }

        IScreen newScreen = new ExplorationScreen(game, renderer, mapToLoad);
        LibGDXScreenAdapter adapter = new LibGDXScreenAdapter(newScreen);
        game.setScreen(adapter);
        currentState = GameState.EXPLORATION;

        // NE PAS RESET currentEnemy - le boss reste présent
        // Reset seulement la position
        playerPositionBeforeFight = null;

        System.out.println("[GSM] Retour après Game Over - Boss toujours présent");
    }

    /**
     * retourne a l exploration apres victoire
     * retourne a la position exacte du joueur
     * LE BOSS EST SUPPRIME
     */
    public void returnToExplorationAfterVictory() {
        MapEnum mapToLoad = (currentBossMap != null) ? currentBossMap : MapEnum.SPAWN;
        System.out.println("[GSM] returnToExplorationAfterVictory() VICTOIRE - Map: " + mapToLoad);

        com.badlogic.gdx.Screen currentScreen = game.getScreen();
        if (currentScreen != null && currentScreen instanceof LibGDXScreenAdapter) {
            currentScreen.hide();
        }

        String defeatedBossId = (currentEnemy != null) ? currentEnemy.getBossId() : null;

        IScreen newScreen = new ExplorationScreen(game, renderer, mapToLoad, playerPositionBeforeFight, defeatedBossId);
        LibGDXScreenAdapter adapter = new LibGDXScreenAdapter(newScreen);
        game.setScreen(adapter);
        currentState = GameState.EXPLORATION;

        // Reset tout après victoire
        playerPositionBeforeFight = null;
        currentEnemy = null;
    }

    /**
     * change l'etat du jeu et instancie le nouvel ecran
     */
    public void setState(GameState newState) {
        this.currentState = newState;
        IScreen newScreen = createScreen(newState);

        if (newScreen != null) {
            LibGDXScreenAdapter adapter = new LibGDXScreenAdapter(newScreen);
            game.setScreen(adapter);
        }
    }

    /**
     * cree l'ecran correspondant a l'etat
     */
    private IScreen createScreen(GameState state) {
        switch (state) {
            case MENU:
                return new MenuScreen(game, renderer);
            case TUTORIAL:
                return new ExplorationScreen(game, renderer, MapEnum.SPAWN);
            case OPTIONS:
                return new OptionsScreen(game, renderer);
            case EXPLORATION:
                return new GameScreen(game, renderer);
            case COMBAT:
                return new FightScreen(game, renderer);
            default:
                return null;
        }
    }

    private ExplorationScreen explorationScreen;

    public void setExplorationScreen(ExplorationScreen screen) {
        this.explorationScreen = screen;
    }

    public ExplorationScreen getExplorationScreen() {
        return this.explorationScreen;
    }


    /**
     * recupere l'etat actuel
     */
    public GameState getCurrentState() {
        return currentState;
    }

    /**
     * recupere le renderer
     */
    public IRenderer getRenderer() {
        return renderer;
    }
}
