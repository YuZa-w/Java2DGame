package io.github.epitale.utils;

import com.badlogic.gdx.math.Vector2;
import io.github.epitale.GameState;
import io.github.epitale.Main;
import io.github.epitale.adapters.LibGDXScreenAdapter;
import io.github.epitale.core.IRenderer;
import io.github.epitale.core.IScreen;
import io.github.epitale.entity.Enemy;
import io.github.epitale.maps.MapEnum;
import io.github.epitale.screens.ExplorationScreen;
import java.util.HashSet;
import java.util.Set;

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
    private Set<MapEnum> seenDialogues = new HashSet<>();
    private Set<String> defeatedBossIds = new HashSet<>();

    private GameStateManager(Main game, IRenderer renderer) {
        this.game = game;
        this.renderer = renderer;
        this.currentState = GameState.MENU;
        this.currentEnemy = null;
        this.currentBossMap = null;
        this.playerPositionBeforeFight = null;
    }

    /**
     * recupere l'instance unique
     */
    public static GameStateManager getInstance() {
        if (instance == null) {
            throw new IllegalStateException("GameStateManager not initialized. Call getInstance(game, renderer) first.");
        }
        return instance;
    }

    /**
     * initialise et recupere l'instance unique avec un renderer
     */
    public static GameStateManager getInstance(Main game, IRenderer renderer) {
        if (instance == null) {
            instance = new GameStateManager(game, renderer);
        }
        return instance;
    }

    /**
     * reinitialise tout pour une nouvelle partie
     */
    public void startNewGame() {
        // Réinitialiser tous les états pour une nouvelle partie propre
        currentState = GameState.EXPLORATION;
        currentEnemy = null;
        currentBossMap = null;
        playerPositionBeforeFight = null;
        seenDialogues.clear();
        defeatedBossIds.clear();

        // Créer le nouvel écran
        IScreen newScreen = new ExplorationScreen(game, renderer, MapEnum.SPAWN);
        LibGDXScreenAdapter adapter = new LibGDXScreenAdapter(newScreen);
        game.setScreen(adapter);
    }

    /**
     * marque un boss comme vaincu
     */
    public void markBossDefeated(String bossId) {
        defeatedBossIds.add(bossId);
    }

    /**
     * verifie si un boss a deja ete vaincu
     */
    public boolean isBossDefeated(String bossId) {
        return defeatedBossIds.contains(bossId);
    }

    /**
     * marque un dialogue comme vu pour une map
     */
    public void markDialogueAsSeen(MapEnum map) {
        seenDialogues.add(map);
    }

    /**
     * verifie si le dialogue d une map a deja ete vu
     */
    public boolean hasSeenDialogue(MapEnum map) {
        return seenDialogues.contains(map);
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
    public void setPlayerPositionBeforeFight(Vector2 position) {
        this.playerPositionBeforeFight = new Vector2(position);
    }

    /**
     * retourne a l exploration sur la map du boss (pour game over)
     * retourne au spawn point par defaut
     * LE BOSS RESTE PRESENT
     */
    public void returnToExploration() {
        MapEnum mapToLoad = (currentBossMap != null) ? currentBossMap : MapEnum.SPAWN;

        IScreen newScreen = new ExplorationScreen(game, renderer, mapToLoad);
        LibGDXScreenAdapter adapter = new LibGDXScreenAdapter(newScreen);
        game.setScreen(adapter);
        currentState = GameState.EXPLORATION;

        // NE PAS RESET currentEnemy - le boss reste présent
        // Reset seulement la position
        playerPositionBeforeFight = null;
    }

    /**
     * retourne a l exploration apres victoire
     * retourne a la position exacte du joueur
     * LE BOSS EST SUPPRIME
     */
    public void returnToExplorationAfterVictory() {
        MapEnum mapToLoad = (currentBossMap != null) ? currentBossMap : MapEnum.SPAWN;

        // Marquer le boss comme vaincu AVANT de créer le nouvel écran
        // (setScreen appelle onEnter/loadEntities immédiatement)
        if (currentEnemy != null) {
            defeatedBossIds.add(currentEnemy.getBossId());
        }

        IScreen newScreen = new ExplorationScreen(game, renderer, mapToLoad, playerPositionBeforeFight);
        LibGDXScreenAdapter adapter = new LibGDXScreenAdapter(newScreen);
        game.setScreen(adapter);
        currentState = GameState.EXPLORATION;

        playerPositionBeforeFight = null;
        currentEnemy = null;
    }

    /**
     * change l'etat du jeu et instancie le nouvel ecran
     */
    public void setState(GameState newState) {
        this.currentState = newState;
        IScreen newScreen = ScreenFactory.create(newState, game, renderer);

        if (newScreen != null) {
            LibGDXScreenAdapter adapter = new LibGDXScreenAdapter(newScreen);
            game.setScreen(adapter);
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
