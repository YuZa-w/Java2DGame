package io.github.epitale.utils;

import com.badlogic.gdx.Screen;
import io.github.epitale.GameState;
import io.github.epitale.Main;
import io.github.epitale.dialogues.Dialogue;
import io.github.epitale.dialogues.DialogueManager;
import io.github.epitale.screens.DialogueScreen;
import io.github.epitale.screens.GameScreen;
import io.github.epitale.screens.MenuScreen;
import io.github.epitale.screens.OptionsScreen;
import io.github.epitale.screens.options.NouvellePartieEcran;

/**
 * Gestionnaire pour changer d'écran
 */
public class GameStateManager {

    private static GameStateManager instance;
    private final Main game;
    private GameState currentState;

    private GameStateManager(Main game) {
        this.game = game;
        this.currentState = GameState.MENU;
    }

    /**
     * Récupère l'instance unique du manager
     * Si elle n'existe pas, on la crée
     *
     * @param game Jeu Principal
     * @return l'instance du GameStateManager
     */
    public static GameStateManager getInstance(Main game) {
        if (instance == null) {
            instance = new GameStateManager(game);
        }
        return instance;
    }


    /**
     * Change l'état du jeu et l'écran correspondant.
     *
     * @param newState Le nouvel état (MENU, EXPLORATION, etc.)
     */
    public void setState(GameState newState) {
        this.currentState = newState;

        Screen newScreen = null;

        if (newState == GameState.MENU) {
            newScreen = new MenuScreen(game);

        } else if (newState == GameState.OPTIONS) {
            newScreen = new OptionsScreen(game);

        } else if (newState == GameState.NOUVELLE_PARTIE) {
            newScreen = new NouvellePartieEcran(game);

        } else if (newState == GameState.EXPLORATION) {
            newScreen = new GameScreen(game);

        } else if (newState == GameState.DIALOGUE) {
            // Pour tester : charge le dialogue "dasel_intro"
            Dialogue testDialogue = DialogueManager.getInstance()
                .getDialogue("dasel_intro");
            newScreen = new DialogueScreen(game, testDialogue);

        } else if (newState == GameState.COMBAT) {
            // TODO : Créer CombatScreen plus tard
            newScreen = new GameScreen(game);
            // newScreen = new CombatScreen(game); Mettre ça à la place si le fichier est créer
        }

        game.setScreen(newScreen);
    }

    /**
     * @return l'état actuel du jeu
     */
    public GameState getCurrentState() {
        return currentState;
    }
}
