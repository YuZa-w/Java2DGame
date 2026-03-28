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

    private static final Color NORMAL_COLOR = Color.WHITE;
    private static final Color HOVER_COLOR = Color.RED;

    /**
     * Constructeur du bouton
     * @param texture l'image du bouton
     * @param onClick l'action à faire quand on clique
     */
    public HoverButton(Texture texture, Runnable onClick) {
        this.image = new Image(texture);
        image.setColor(NORMAL_COLOR);
        setupListeners(onClick);
    }

    /**
     * Configure les événements (survol, clic)
     * Gère le changement de couleur et de taille
     * @param onClick ce qui se passe quand on clique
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

    /**
     * Retourne l'image pour l'ajouter au Stage
     * @return l'image du bouton
     */
    public Image getImage() {
        return image;
    }

    /**
     * Déclenche le clic du bouton manuellement
     * Utile pour simuler un clic avec la touche ENTER
     */
    public void click() {
        InputEvent event = new InputEvent();
        event.setType(InputEvent.Type.touchUp);
        for (EventListener listener : image.getListeners()) {
            if (listener instanceof ClickListener) {
                ((ClickListener) listener).clicked(event, 0, 0);
            }
        }
    }
}
