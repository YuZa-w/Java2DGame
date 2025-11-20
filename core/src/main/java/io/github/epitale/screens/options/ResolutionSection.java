package io.github.epitale.screens.options;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import io.github.epitale.utils.SettingsManager;

/**
 * Section pour changer la résolution du jeu
 */
public class ResolutionSection {

    private final SettingsManager settings;
    private final BitmapFont font;

    /**
     * Constructeur
     * @param font la police pour les textes
     */
    public ResolutionSection(BitmapFont font) {
        this.font = font;
        this.settings = SettingsManager.getInstance();
    }

    /**
     * Construit l'interface de la section résolution
     * @param parentTable la table où on ajoute nos boutons
     */
    public void build(Table parentTable) {
        Label.LabelStyle labelStyle = new Label.LabelStyle(font, Color.WHITE);
        TextButton.TextButtonStyle btnStyle = createButtonStyle();

        parentTable.add(new Label("RESOLUTION", labelStyle)).padBottom(20);
        parentTable.row();

        addResolutionButton(parentTable, btnStyle, "800x600", 800, 600);
        addResolutionButton(parentTable, btnStyle, "1280x720", 1280, 720);
        addResolutionButton(parentTable, btnStyle, "1920x1080", 1920, 1080);
        addFullscreenButton(parentTable, btnStyle);
    }

    /**
     * Ajoute un bouton pour une résolution spécifique
     * @param table la table
     * @param style le style du bouton
     * @param text le texte à afficher
     * @param width la largeur de la résolution
     * @param height la hauteur de la résolution
     */
    private void addResolutionButton(Table table, TextButton.TextButtonStyle style,
                                     String text, int width, int height) {
        TextButton btn = new TextButton(text, style);
        btn.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                Gdx.graphics.setWindowedMode(width, height);
                settings.saveWindowedResolution(width, height);
            }
        });
        table.add(btn).width(250).height(50).padBottom(10);
        table.row();
    }

    /**
     * Ajoute le bouton pour passer en plein écran
     * @param table la table
     * @param style le style du bouton
     */
    private void addFullscreenButton(Table table, TextButton.TextButtonStyle style) {
        TextButton btn = new TextButton("Plein ecran", style);
        btn.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                Gdx.graphics.setFullscreenMode(Gdx.graphics.getDisplayMode());
                settings.saveFullscreen();
            }
        });
        table.add(btn).width(250).height(50).padBottom(10);
        table.row();
    }

    /**
     * Crée le style pour les boutons
     * @return le style créé
     */
    private TextButton.TextButtonStyle createButtonStyle() {
        TextButton.TextButtonStyle style = new TextButton.TextButtonStyle();
        style.font = font;
        style.fontColor = Color.WHITE;
        style.overFontColor = Color.RED;
        return style;
    }
}
