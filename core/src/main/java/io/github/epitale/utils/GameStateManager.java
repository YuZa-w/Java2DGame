package io.github.epitale.utils;

import io.github.epitale.GameState;
import io.github.epitale.Main;
import io.github.epitale.adapters.LibGDXRenderer;
import io.github.epitale.adapters.LibGDXScreenAdapter;
import io.github.epitale.core.IRenderer;
import io.github.epitale.core.IScreen;
import io.github.epitale.entity.Enemy;
import io.github.epitale.screens.*;
import io.github.epitale.screens.exploration.MapConfig;

/**
 * Gestionnaire central des états du jeu
 */
public class GameStateManager {

    private static GameStateManager instance;
    private final Main game;
    private final IRenderer renderer;
    private GameState currentState;

    private Enemy currentEnemy;

    private GameStateManager(Main game) {
        this.game = game;
        this.renderer = new LibGDXRenderer();
        this.currentState = GameState.MENU;
        this.currentEnemy = null;
    }

    public static GameStateManager getInstance(Main game) {
        if (instance == null) {
            instance = new GameStateManager(game);
        }
        return instance;
    }

    /**
     * Enregistrer l'enemy avant de lancer le combat
     */
    public void setCurrentEnemy(Enemy enemy) {
        this.currentEnemy = enemy;
    }

    /**
     * Récupérer l'enemy actuel
     */
    public Enemy getCurrentEnemy() {
        return currentEnemy;
    }

    public void setState(GameState newState) {
        this.currentState = newState;
        IScreen newScreen = createScreen(newState);

        if (newScreen != null) {
            LibGDXScreenAdapter adapter = new LibGDXScreenAdapter(newScreen);
            game.setScreen(adapter);
        }
    }

    private IScreen createScreen(GameState state) {
        switch (state) {
            case MENU:
                return new MenuScreen(game, renderer);

            case TUTORIAL:
                return new ExplorationScreen(game, renderer, MapConfig.MapType.SPAWN);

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

    public GameState getCurrentState() {
        return currentState;
    }

    public IRenderer getRenderer() {
        return renderer;
    }
}
