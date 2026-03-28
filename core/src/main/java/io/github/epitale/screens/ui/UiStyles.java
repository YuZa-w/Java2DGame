package io.github.epitale.screens.ui;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;

/**
 * fabrique de styles UI reutilisables
 */
public final class UiStyles {

    private UiStyles() {}

    /**
     * style standard : texte blanc, survol rouge
     */
    public static TextButton.TextButtonStyle button(BitmapFont font) {
        TextButton.TextButtonStyle style = new TextButton.TextButtonStyle();
        style.font         = font;
        style.fontColor    = Color.WHITE;
        style.overFontColor = Color.RED;
        return style;
    }

    /**
     * style titre : texte rouge, pas de survol
     */
    public static TextButton.TextButtonStyle title(BitmapFont font) {
        TextButton.TextButtonStyle style = new TextButton.TextButtonStyle();
        style.font      = font;
        style.fontColor = Color.RED;
        return style;
    }
}
