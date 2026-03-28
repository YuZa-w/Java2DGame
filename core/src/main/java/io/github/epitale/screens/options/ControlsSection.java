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
import io.github.epitale.screens.ui.UiStyles;
import io.github.epitale.utils.InputManager;
import io.github.epitale.utils.PlayerAction;

/**
 * section de configuration des touches clavier
 */
public class ControlsSection implements OptionsSection {

    private static final PlayerAction[] ACTIONS = {
        PlayerAction.MOVE_UP,
        PlayerAction.MOVE_DOWN,
        PlayerAction.MOVE_LEFT,
        PlayerAction.MOVE_RIGHT,
        PlayerAction.ACTION
    };

    private static final String[] ACTION_LABELS = {
        "Haut", "Bas", "Gauche", "Droite", "Action"
    };

    private final InputManager inputManager;
    private final BitmapFont font;
    private final Stage stage;
    private TextButton waitingButton;
    private PlayerAction waitingAction;

    public ControlsSection(BitmapFont font, Stage stage) {
        this.font = font;
        this.stage = stage;
        this.inputManager = InputManager.getInstance();
    }

    @Override
    public void build(Table parentTable) {
        Label.LabelStyle labelStyle = new Label.LabelStyle(font, Color.WHITE);
        TextButton.TextButtonStyle btnStyle = UiStyles.button(font);

        parentTable.add(new Label("CONTROLES", labelStyle)).padTop(30).padBottom(20);
        parentTable.row();

        for (int i = 0; i < ACTIONS.length; i++) {
            addKeyButton(parentTable, btnStyle, ACTION_LABELS[i], ACTIONS[i]);
        }
    }

    private void addKeyButton(Table table, TextButton.TextButtonStyle style,
                              String actionName, PlayerAction action) {
        Label label = new Label(actionName + " :", new Label.LabelStyle(font, Color.WHITE));
        TextButton btn = new TextButton(inputManager.getKeyName(inputManager.getKey(action)), style);

        btn.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                if (waitingButton != null) {
                    waitingButton.setText(inputManager.getKeyName(inputManager.getKey(waitingAction)));
                }
                btn.setText("Appuyez...");
                waitingButton = btn;
                waitingAction = action;
                stage.setKeyboardFocus(null);
                Gdx.input.setInputProcessor(stage);
            }
        });

        table.add(label).left().padRight(20);
        table.add(btn).width(200).height(50).padBottom(10);
        table.row();
    }

    /**
     * gere la saisie d une nouvelle touche
     * @return true si l input a ete consomme
     */
    public boolean handleKeyInput(int keycode) {
        if (waitingButton != null && waitingAction != null && keycode != Input.Keys.ESCAPE) {
            inputManager.setKey(waitingAction, keycode);
            waitingButton.setText(inputManager.getKeyName(keycode));
            waitingButton = null;
            waitingAction = null;
            return true;
        }
        return false;
    }
}
