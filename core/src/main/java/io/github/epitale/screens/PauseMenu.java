package io.github.epitale.screens;

/**
 * @deprecated deplace vers {@link io.github.epitale.screens.ui.PauseMenu}
 */
@Deprecated
public class PauseMenu extends io.github.epitale.screens.ui.PauseMenu {
    public PauseMenu(io.github.epitale.Main game, Runnable onResume) {
        super(game, onResume);
    }
}
