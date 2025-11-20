package io.github.epitale.utils;

import io.github.epitale.GameState;
import io.github.epitale.Main;
import io.github.epitale.adapters.LibGDXRenderer;
import io.github.epitale.adapters.LibGDXScreenAdapter;
import io.github.epitale.core.IRenderer;
import io.github.epitale.core.IScreen;
import io.github.epitale.dialogues.Dialogue;
import io.github.epitale.dialogues.DialogueManager;
import io.github.epitale.screens.*;
import io.github.epitale.screens.options.NouvellePartieEcran;

/**
 * Gestionnaire central des états du jeu
 * Gère la création et le changement d'écrans
 */
public class GameStateManager {

    private static GameStateManager instance;
    private final Main game;
    private final IRenderer renderer;
    private GameState currentState;

    /**
     * Constructeur privé
     * @param game l'instance du jeu
     */
    private GameStateManager(Main game) {
        this.game = game;
        this.renderer = new LibGDXRenderer(game.batch);
        this.currentState = GameState.MENU;
    }

    /**
     * Récupère l'instance unique du GameStateManager
     * Crée l'instance si elle n'existe pas encore
     * @param game l'instance du jeu
     * @return l'instance du manager
     */
    public static GameStateManager getInstance(Main game) {
        if (instance == null) {
            instance = new GameStateManager(game);
        }
        return instance;
    }

    /**
     * Change l'état du jeu et l'écran correspondant
     * Utilise automatiquement LibGDXScreenAdapter pour encapsuler nos écrans
     * @param newState le nouvel état (MENU, EXPLORATION, etc.)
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
     * Crée l'écran correspondant à un état
     * @param state l'état pour lequel créer un écran
     * @return l'écran créé
     */
    private IScreen createScreen(GameState state) {
        switch (state) {
            case MENU:
                return new MenuScreen(game, renderer);

            case TUTORIAL:
                return new TutorialScreen(game, renderer);

            case OPTIONS:
                return new OptionsScreen(game, renderer);

            case NOUVELLE_PARTIE:
                return new NouvellePartieEcran(game, renderer);

            case EXPLORATION:
                return new GameScreen(game, renderer);

            case DIALOGUE:
                Dialogue testDialogue = DialogueManager.getInstance()
                    .getDialogue("dasel_intro");
                return new DialogueScreen(game, testDialogue, renderer);

            case COMBAT:
                // TODO: Créer CombatScreen plus tard
                return new GameScreen(game, renderer);

            default:
                return null;
        }
    }

    /**
     * Récupère l'état actuel du jeu
     * @return l'état actuel
     */
    public GameState getCurrentState() {
        return currentState;
    }

    /**
     * Retourne le renderer utilisé par le jeu
     * @return le renderer
     */
    public IRenderer getRenderer() {
        return renderer;
    }
}
