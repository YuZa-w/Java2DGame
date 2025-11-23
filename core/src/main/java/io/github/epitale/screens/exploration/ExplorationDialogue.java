package io.github.epitale.screens.exploration;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import io.github.epitale.dialogues.Dialogue;
import io.github.epitale.dialogues.DialogueChoice;

import java.util.List;

/**
 * Système de dialogues affiché sur la map
 * Utilise DialogueManager pour charger depuis JSON
 */
public class ExplorationDialogue {

    private Stage stage;
    private BitmapFont font;
    private Label npcLabel;
    private Label dialogueLabel;
    private Table dialogueTable;
    private Table choicesTable;

    private Dialogue currentDialogue;
    private String[] textLines;
    private int lineIndex = 0;
    private String currentText;
    private int currentCharIndex = 0;
    private float textTimer = 0f;
    private boolean dialogueVisible = false;
    private boolean showingChoices = false;
    private boolean waitingForChoice = false;
    private String pendingNextDialogue = null;
    private boolean shouldCloseAfterText = false;
    private static final String[] DIALOGUE_STOPS = {
        "spawn",
        "meet_dasel",
        "path_to_boss",
        "boss_battle",
        "victory",
        "boss1",
        "boss2"
    };

    /**
     * Initialise le système
     * @param stage le stage pour l'affichage
     */
    public void initialize(Stage stage) {
        this.stage = stage;

        font = new BitmapFont();
        font.getData().setScale(1.5f);

        createDialogueUI();
    }

    /**
     * Crée l'UI du dialogue
     */
    private void createDialogueUI() {
        dialogueTable = new Table();
        dialogueTable.setFillParent(true);
        dialogueTable.bottom();

        Table dialogueBox = new Table();
        dialogueBox.setBackground(createBoxBackground());

        Label.LabelStyle style = new Label.LabelStyle(font, Color.WHITE);

        npcLabel = new Label("", style);
        npcLabel.setColor(Color.RED);

        dialogueLabel = new Label("", style);
        dialogueLabel.setWrap(true);

        dialogueBox.add(npcLabel).left().padLeft(20).padTop(10);
        dialogueBox.row();
        dialogueBox.add(dialogueLabel)
            .width(Gdx.graphics.getWidth() - 100)
            .left()
            .padLeft(20)
            .padRight(20)
            .padBottom(20);

        dialogueTable.add(dialogueBox)
            .width(Gdx.graphics.getWidth() - 40)
            .padBottom(20);

        dialogueTable.setVisible(false);
        stage.addActor(dialogueTable);

        choicesTable = new Table();
        choicesTable.setVisible(false);
        stage.addActor(choicesTable);
    }

    /**
     * Crée le fond noir
     */
    private TextureRegionDrawable createBoxBackground() {
        Pixmap pixmap = new Pixmap(1, 1, Pixmap.Format.RGBA8888);
        pixmap.setColor(0, 0, 0, 0.8f);
        pixmap.fill();
        Texture texture = new Texture(pixmap);
        pixmap.dispose();
        return new TextureRegionDrawable(new TextureRegion(texture));
    }

    /**
     * Démarre un dialogue depuis son ID
     * @param dialogueId l'ID du dialogue dans le JSON
     */
    public void startDialogue(String dialogueId) {
        // Utilise DialogueManager au lieu de DialogueDatabase
        Dialogue dialogue = io.github.epitale.dialogues.DialogueManager.getInstance()
            .getDialogue(dialogueId);

        if (dialogue == null) {
            Gdx.app.error("ExplorationDialogue", "Dialogue introuvable : " + dialogueId);
            return;
        }

        this.currentDialogue = dialogue;
        this.textLines = dialogue.getText().split("\\n");
        this.lineIndex = 0;
        this.currentCharIndex = 0;
        this.dialogueVisible = true;
        this.showingChoices = false;
        this.waitingForChoice = false;

        npcLabel.setText(dialogue.getNpc());
        currentText = textLines[lineIndex];
        dialogueLabel.setText("");

        dialogueTable.setVisible(true);
        choicesTable.setVisible(false);
    }

    /**
     * Met à jour l'effet lettre par lettre
     */
    public void update(float delta) {
        if (!dialogueVisible || waitingForChoice) return;

        if (currentCharIndex < currentText.length()) {
            textTimer += delta;
            float charSpeed = 0.03f;
            if (textTimer >= charSpeed) {
                currentCharIndex++;
                dialogueLabel.setText(currentText.substring(0, currentCharIndex));
                textTimer = 0f;
            }
        }
    }

    /**
     * Avance dans le dialogue
     * @return true si terminé
     */
    public boolean advance() {
        if (waitingForChoice) return false;

        if (currentCharIndex < currentText.length()) {
            currentCharIndex = currentText.length();
            dialogueLabel.setText(currentText);
            return false;
        }

        lineIndex++;

        if (lineIndex < textLines.length) {
            currentText = textLines[lineIndex];
            currentCharIndex = 0;
            dialogueLabel.setText("");
            return false;
        }

        if (shouldCloseAfterText) {
            shouldCloseAfterText = false;
            hideDialogue();
            return true;
        }

        if (pendingNextDialogue != null) {
            String nextId = pendingNextDialogue;
            pendingNextDialogue = null;
            startDialogue(nextId);
            return false;
        }

        // Sinon vérifier s'il y a des choix
        if (hasChoices() && !showingChoices) {
            showChoices();
            return false;
        } else {
            hideDialogue();
            return true;
        }
    }

    /**
     * Vérifie si le dialogue a des choix
     */
    private boolean hasChoices() {
        return currentDialogue.getChoices() != null &&
            !currentDialogue.getChoices().isEmpty();
    }

    /**
     * Affiche les choix
     */
    private void showChoices() {
        showingChoices = true;
        waitingForChoice = true;

        choicesTable.clear();
        choicesTable.setFillParent(true);
        choicesTable.center();

        Table choicesBox = new Table();
        choicesBox.setBackground(createBoxBackground());
        choicesBox.pad(20);
        TextButton.TextButtonStyle btnStyle = new TextButton.TextButtonStyle();
        btnStyle.font = font;
        btnStyle.fontColor = Color.WHITE;
        btnStyle.overFontColor = Color.RED;

        List<DialogueChoice> choices = currentDialogue.getChoices();
        for (DialogueChoice choice : choices) {
            TextButton btn = new TextButton(choice.getText(), btnStyle);
            btn.addListener(new ClickListener() {
                @Override
                public void clicked(InputEvent event, float x, float y) {
                    handleChoice(choice);
                }
            });

            choicesBox.add(btn).width(400).height(60).pad(10);
            choicesBox.row();
        }

        choicesTable.add(choicesBox);

        choicesTable.setVisible(true);
    }

    /**
     * Gère le choix et enchaîne au dialogue suivant si nécessaire
     */
    private void handleChoice(DialogueChoice choice) {
        choicesTable.setVisible(false);
        showingChoices = false;
        waitingForChoice = false;

        String response = currentDialogue.getResponse(choice.getResponseId());
        String nextDialogueId = currentDialogue.getNextDialogue(choice.getResponseId());

        boolean shouldStop = false;
        for (String stopId : DIALOGUE_STOPS) {
            if (currentDialogue.getId().equals(stopId)) {
                shouldStop = true;
                break;
            }
        }

        if (shouldStop) {
            currentText = response;
            currentCharIndex = 0;
            dialogueLabel.setText("");
            this.pendingNextDialogue = null;
            this.shouldCloseAfterText = true;
        } else if (nextDialogueId != null && !nextDialogueId.isEmpty()) {
            currentText = response;
            currentCharIndex = 0;
            dialogueLabel.setText("");
            this.pendingNextDialogue = nextDialogueId;
            this.shouldCloseAfterText = false;
        } else {
            currentText = response;
            currentCharIndex = 0;
            dialogueLabel.setText("");
            this.pendingNextDialogue = null;
            this.shouldCloseAfterText = false;
        }
    }

    /**
     * Cache le dialogue
     */
    private void hideDialogue() {
        dialogueVisible = false;
        dialogueTable.setVisible(false);
        choicesTable.setVisible(false);
    }

    public boolean isDialogueVisible() { return dialogueVisible; }

    public void dispose() {
        if (font != null) font.dispose();
    }
}
