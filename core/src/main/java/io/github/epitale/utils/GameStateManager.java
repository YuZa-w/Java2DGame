package io.github.epitale.utils;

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

    private GameStateManager(Main game) {
        this.game = game;
        this.renderer = new LibGDXRenderer();
        this.currentState = GameState.MENU;
        this.currentEnemy = null;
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
