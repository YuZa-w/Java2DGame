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
import java.util.function.Consumer;

/**
 * systeme de dialogues sur la map
 * gere l affichage du texte lettre par lettre, les dialogues npc et les choix
 * utilise DialogueManager pour recuperer les dialogues depuis JSON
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
    private String pendingEndingText = null;
    private boolean shouldCloseAfterText = false;
    private Consumer<String> endingHandler;

    /**
     * initialise le systeme de dialogue
     * @param stage stage pour l affichage
     */
    public void initialize(Stage stage) {
        this.stage = stage;
        font = new BitmapFont();
        font.getData().setScale(1.5f);
        createDialogueUI();
    }

    public void setEndingHandler(Consumer<String> endingHandler) {
        this.endingHandler = endingHandler;
    }

    /**
     * cree l interface du dialogue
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
     * cree le fond noir du dialogue
     * @return drawable pour le fond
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
     * demarre un dialogue depuis son id
     * @param dialogueId id du dialogue
     */
    public void startDialogue(String dialogueId) {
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
     * met a jour l effet lettre par lettre
     * @param delta temps ecoule depuis la derniere frame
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
     * avance dans le dialogue
     * @return true si le dialogue est termine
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
            String endingText = pendingEndingText;
            pendingEndingText = null;
            shouldCloseAfterText = false;
            hideDialogue();
            if (endingText != null && endingHandler != null) {
                endingHandler.accept(endingText);
            }
            return true;
        }

        if (pendingNextDialogue != null) {
            String nextId = pendingNextDialogue;
            pendingNextDialogue = null;
            startDialogue(nextId);
            return false;
        }

        if (hasChoices() && !showingChoices) {
            showChoices();
            return false;
        } else {
            hideDialogue();
            return true;
        }
    }

    /**
     * verifie si le dialogue contient des choix
     * @return true si des choix sont presents
     */
    private boolean hasChoices() {
        return currentDialogue.getChoices() != null && !currentDialogue.getChoices().isEmpty();
    }

    /**
     * affiche les choix a l ecran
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
     * gere le choix et passe au dialogue suivant si necessaire
     * @param choice choix selectionne
     */
    private void handleChoice(DialogueChoice choice) {
        choicesTable.setVisible(false);
        showingChoices = false;
        waitingForChoice = false;

        String response = currentDialogue.getResponse(choice.getResponseId());
        String nextDialogueId = currentDialogue.getNextDialogue(choice.getResponseId());
        String endingText = currentDialogue.getEnding(choice.getResponseId());

        if (nextDialogueId != null && !nextDialogueId.isEmpty()) {
            currentText = response;
            currentCharIndex = 0;
            dialogueLabel.setText("");
            pendingNextDialogue = nextDialogueId;
            pendingEndingText = null;
            shouldCloseAfterText = false;
        } else {
            currentText = response;
            currentCharIndex = 0;
            dialogueLabel.setText("");
            pendingNextDialogue = null;
            pendingEndingText = endingText;
            shouldCloseAfterText = true;
        }
    }

    /**
     * cache le dialogue
     */
    private void hideDialogue() {
        dialogueVisible = false;
        dialogueTable.setVisible(false);
        choicesTable.setVisible(false);
    }

    /**
     * retourne true si un dialogue est visible
     * @return dialogue visible
     */
    public boolean isDialogueVisible() {
        return dialogueVisible;
    }

    /**
     * libere les ressources
     */
    public void dispose() {
        if (font != null) font.dispose();
    }
}
