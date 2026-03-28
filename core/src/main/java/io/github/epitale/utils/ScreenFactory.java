package io.github.epitale.utils;

import com.badlogic.gdx.Gdx;
import io.github.epitale.GameState;
import io.github.epitale.Main;
import io.github.epitale.core.IRenderer;
import io.github.epitale.core.IScreen;
import io.github.epitale.maps.MapEnum;
import io.github.epitale.screens.EndScreen;
import io.github.epitale.screens.ExplorationScreen;
import io.github.epitale.screens.FightScreen;
import io.github.epitale.screens.MenuScreen;
import io.github.epitale.screens.OptionsScreen;

/**
 * fabrique d'ecrans selon l'etat du jeu
 */
public final class ScreenFactory {

    private ScreenFactory() {}

    /**
     * cree l'ecran correspondant a l'etat donne
     * @return l'ecran cree, ou null si l'etat est inconnu
     */
    public static IScreen create(GameState state, Main game, IRenderer renderer) {
        switch (state) {
            case MENU:
                return new MenuScreen(game, renderer);
            case EXPLORATION:
                return new ExplorationScreen(game, renderer, MapEnum.SPAWN);
            case OPTIONS:
                return new OptionsScreen(game, renderer);
            case COMBAT:
                return new FightScreen(game, renderer);
            case END:
                return new EndScreen(game, renderer);
            default:
                Gdx.app.error("ScreenFactory", "Aucun ecran defini pour l'etat : " + state);
                return null;
        }
    }
}
