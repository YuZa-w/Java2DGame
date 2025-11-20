package io.github.epitale.dialogues;

import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;

public class DialogueBox {

    private String[] lines;
    private int index = 0;

    private String currentLine;
    private int charIndex = 0;
    private float timer = 0f;
    private final float speed = 0.03f;

    private Label textLabel;
    private Table table;
    private boolean visible = true;

    public DialogueBox(Stage stage, String[] lines) {
        this.lines = lines;
        currentLine = lines[0];

        BitmapFont font = new BitmapFont();
        font.getData().setScale(2f);
        Label.LabelStyle style = new Label.LabelStyle(font, Color.WHITE);

        textLabel = new Label("", style);
        textLabel.setWrap(true);

        table = new Table();
        table.setFillParent(true);
        table.add(textLabel).width(800);

        stage.addActor(table);
    }

    public void update(float delta) {
        if (!visible) return;

        timer += delta;
        if (charIndex < currentLine.length() && timer >= speed) {
            charIndex++;
            textLabel.setText(currentLine.substring(0, charIndex));
            timer = 0;
        }
    }

    public void next() {
        if (!visible) return;

        if (charIndex < currentLine.length()) {
            charIndex = currentLine.length();
            textLabel.setText(currentLine);
            return;
        }

        index++;
        if (index >= lines.length) {
            visible = false;
            table.setVisible(false);
            return;
        }

        currentLine = lines[index];
        charIndex = 0;
        textLabel.setText("");
    }

    public boolean isVisible() { return visible; }
}
