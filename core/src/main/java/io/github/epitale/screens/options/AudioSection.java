package io.github.epitale.screens.options;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Slider;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import io.github.epitale.utils.SettingsManager;

/**
 * Section pour gérer les paramètres audio du jeu
 */
public class AudioSection implements OptionsSection {

    private final SettingsManager settings;
    private final BitmapFont font;
    private Texture sliderBgTexture;
    private Texture sliderKnobTexture;

    /**
     * Constructeur de la section audio
     * @param font la police à utiliser pour les textes
     */
    public AudioSection(BitmapFont font) {
        this.font = font;
        this.settings = SettingsManager.getInstance();
        createSliderTextures();
    }

    /**
     * Crée les textures pour le slider de volume
     * Une pour le fond et une pour le bouton du volume qu'on déplace
     */
    private void createSliderTextures() {
        Pixmap bgPixmap = new Pixmap(10, 10, Pixmap.Format.RGBA8888);
        bgPixmap.setColor(0.3f, 0.3f, 0.3f, 1);
        bgPixmap.fill();
        sliderBgTexture = new Texture(bgPixmap);
        bgPixmap.dispose();

        Pixmap knobPixmap = new Pixmap(20, 30, Pixmap.Format.RGBA8888);
        knobPixmap.setColor(1, 1, 1, 1);
        knobPixmap.fill();
        sliderKnobTexture = new Texture(knobPixmap);
        knobPixmap.dispose();
    }

    /**
     * Construit l'interface graphique de la section audio
     * Ajoute le titre, le slider de volume et le pourcentage
     * @param parentTable la table où on ajoute nos éléments
     */
    public void build(Table parentTable) {
        Label.LabelStyle labelStyle = new Label.LabelStyle(font, Color.WHITE);

        parentTable.add(new Label("AUDIO", labelStyle)).padTop(30).padBottom(20);
        parentTable.row();

        Label label = new Label("Volume", labelStyle);
        parentTable.add(label).left().padRight(20);

        Slider.SliderStyle sliderStyle = new Slider.SliderStyle();
        sliderStyle.background = new TextureRegionDrawable(sliderBgTexture);
        sliderStyle.knob = new TextureRegionDrawable(sliderKnobTexture);

        Slider slider = new Slider(0, 100, 1, false, sliderStyle);
        slider.setValue(settings.getVolume() * 100);

        Label percentLabel = new Label(((int)(settings.getVolume() * 100)) + "%", labelStyle);

        slider.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                float volume = slider.getValue() / 100f;
                settings.saveVolume(volume);
                percentLabel.setText(((int)slider.getValue()) + "%");
            }
        });

        parentTable.add(slider).width(300).padRight(15);
        parentTable.add(percentLabel).width(60).left();
        parentTable.row();
    }

    /**
     * Libère les ressources (les textures)
     */
    public void dispose() {
        sliderBgTexture.dispose();
        sliderKnobTexture.dispose();
    }
}
