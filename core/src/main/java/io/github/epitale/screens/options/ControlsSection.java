package io.github.epitale.screens.options;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import io.github.epitale.utils.InputManager;

/**
 * Section pour configurer les touches du clavier
 */
public class ControlsSection {

    private final InputManager inputManager;
    private final BitmapFont font;
    private final Stage stage;
    private TextButton waitingButton;
    private KeyBindingInfo waitingBinding;

    /**
     * Constructeur
     * @param font la police pour afficher le texte
     * @param stage le stage pour gérer les inputs
     */
    public ControlsSection(BitmapFont font, Stage stage) {
        this.font = font;
        this.stage = stage;
        this.inputManager = InputManager.getInstance();
    }

    /**
     * Construit l'interface pour changer les touches
     * @param parentTable table où on met nos boutons
     */
    public void build(Table parentTable) {
        Label.LabelStyle labelStyle = new Label.LabelStyle(font, Color.WHITE);
        TextButton.TextButtonStyle btnStyle = createButtonStyle();

        parentTable.add(new Label("CONTROLES", labelStyle)).padTop(30).padBottom(20);
        parentTable.row();

        addKeyButton(parentTable, btnStyle, "Haut",
            inputManager.getMoveUp(), KeyBindingType.UP);
        addKeyButton(parentTable, btnStyle, "Bas",
            inputManager.getMoveDown(), KeyBindingType.DOWN);
        addKeyButton(parentTable, btnStyle, "Gauche",
            inputManager.getMoveLeft(), KeyBindingType.LEFT);
        addKeyButton(parentTable, btnStyle, "Droite",
            inputManager.getMoveRight(), KeyBindingType.RIGHT);
        addKeyButton(parentTable, btnStyle, "Action",
            inputManager.getActionKey(), KeyBindingType.ACTION);
    }

    /**
     * Ajoute un bouton pour changer une touche
     * @param table la table
     * @param style le style du bouton
     * @param actionName le nom de l'action
     * @param currentKey la touche actuelle
     * @param type le type de liaison
     */
    private void addKeyButton(Table table, TextButton.TextButtonStyle style,
                              String actionName, int currentKey, KeyBindingType type) {
        Label label = new Label(actionName + " :", new Label.LabelStyle(font, Color.WHITE));
        TextButton btn = new TextButton(inputManager.getKeyName(currentKey), style);

        btn.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                if (waitingButton != null) {
                    waitingButton.setText(inputManager.getKeyName(getCurrentKey(waitingBinding.type)));
                }
                btn.setText("Appuyez...");
                waitingButton = btn;
                waitingBinding = new KeyBindingInfo(type);

                stage.setKeyboardFocus(null);
                Gdx.input.setInputProcessor(stage);
            }
        });

        table.add(label).left().padRight(20);
        table.add(btn).width(200).height(50).padBottom(10);
        table.row();
    }

    /**
     * Récupère la touche actuelle selon le type
     * @param type le type de touche (UP, DOWN, etc)
     * @return le code de la touche
     */
    private int getCurrentKey(KeyBindingType type) {
        switch (type) {
            case UP: return inputManager.getMoveUp();
            case DOWN: return inputManager.getMoveDown();
            case LEFT: return inputManager.getMoveLeft();
            case RIGHT: return inputManager.getMoveRight();
            case ACTION: return inputManager.getActionKey();
            default: return Input.Keys.UNKNOWN;
        }
    }

    /**
     * Gère quand le joueur appuie sur une touche pour la changer
     * @param keycode le code de la touche pressée
     * @return true si on a géré l'input, false sinon
     */
    public boolean handleKeyInput(int keycode) {
        if (waitingButton != null && keycode != Input.Keys.ESCAPE) {
            switch (waitingBinding.type) {
                case UP: inputManager.setMoveUp(keycode); break;
                case DOWN: inputManager.setMoveDown(keycode); break;
                case LEFT: inputManager.setMoveLeft(keycode); break;
                case RIGHT: inputManager.setMoveRight(keycode); break;
                case ACTION: inputManager.setActionKey(keycode); break;
            }
            waitingButton.setText(inputManager.getKeyName(keycode));
            waitingButton = null;
            waitingBinding = null;
            return true;
        }
        return false;
    }

    /**
     * Crée le style des boutons
     * @return le style créé
     */
    private TextButton.TextButtonStyle createButtonStyle() {
        TextButton.TextButtonStyle style = new TextButton.TextButtonStyle();
        style.font = font;
        style.fontColor = Color.WHITE;
        style.overFontColor = Color.RED;
        return style;
    }

    /**
     * Enum pour savoir quel type de touche on configure
     */
    private enum KeyBindingType {
        UP, DOWN, LEFT, RIGHT, ACTION
    }

    /**
     * Classe pour stocker les infos sur la touche qu'on est en train de changer
     */
    private static class KeyBindingInfo {
        KeyBindingType type;

        /**
         * Constructeur
         * @param type le type de binding
         */
        KeyBindingInfo(KeyBindingType type) {
            this.type = type;
        }
    }
}
