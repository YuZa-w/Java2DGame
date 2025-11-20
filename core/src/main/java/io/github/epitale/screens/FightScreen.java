package io.github.epitale.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import io.github.epitale.GameState;
import io.github.epitale.Main;
import io.github.epitale.core.BaseScreen;
import io.github.epitale.core.IRenderer;
import io.github.epitale.utils.GameStateManager;

/**
 * Écran de combat
 * Pour l'instant c'est juste un écran noir
 */
public class FightScreen extends BaseScreen {

    private final Main game;

    /**
     * Crée l'écran de combat
     * @param game l'instance du jeu
     * @param renderer le renderer
     */
    public FightScreen(Main game, IRenderer renderer) {
        super(renderer);
        this.game = game;
    }

    @Override
    public void onEnter() {
        super.onEnter();
        System.out.println("=== COMBAT COMMENCE ===");
    }

    @Override
    public void update(float deltaTime) {
        // Pour tester : appuyer sur ESCAPE pour revenir à l'exploration
        if (Gdx.input.isKeyJustPressed(Input.Keys.ESCAPE)) {
            GameStateManager.getInstance(game)
                .setState(GameState.EXPLORATION);
        }
    }

    @Override
    public void render() {
        // Écran noir
        renderer.clear(0, 0, 0, 1);
    }

    @Override
    public void resize(int width, int height) {
        // Rien à faire
    }

    @Override
    public void cleanup() {
        // Rien à libérer pour l'instant
    }
}
