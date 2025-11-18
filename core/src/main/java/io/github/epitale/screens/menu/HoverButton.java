package io.github.epitale.screens.menu;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.scenes.scene2d.EventListener;

/**
 * Un bouton avec effet de zoom quand on passe la souris dessus
 * Utiliser pour les boutons du menu principal
 */
public class HoverButton {

    private final Image image;
    private static final float HOVER_SCALE = 1.05f;
    private static final float NORMAL_SCALE = 1.0f;

    // Couleurs utilisées
    private static final Color NORMAL_COLOR = Color.WHITE;
    private static final Color HOVER_COLOR = Color.YELLOW; // devient jaune au hover

    public HoverButton(Texture texture, Runnable onClick) {
        this.image = new Image(texture);
        image.setColor(NORMAL_COLOR);
        setupListeners(onClick);
    }

    /**
     * Configure les évènements (survol, clic)
     */
    private void setupListeners(Runnable onClick) {
        image.addListener(new ClickListener() {
            @Override
            public void enter(InputEvent event, float x, float y, int pointer, Actor fromActor) {
                image.setScale(HOVER_SCALE);
                image.setColor(HOVER_COLOR);
            }

            @Override
            public void exit(InputEvent event, float x, float y, int pointer, Actor toActor) {
                image.setScale(NORMAL_SCALE);
                image.setColor(NORMAL_COLOR);
            }

            @Override
            public void clicked(InputEvent event, float x, float y) {
                onClick.run();
            }
        });
    }

    /** Retourne l'image pour l'ajouter au Stage */
    public Image getImage() {
        return image;
    }

    /** Déclenche le clic du bouton (utile pour ENTER) */
    public void click() {
        for (EventListener listener : image.getListeners()) {
            if (listener instanceof ClickListener) {
                ((ClickListener) listener).clicked(null, 0, 0);
            }
        }
    }
}
