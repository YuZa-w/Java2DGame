package io.github.epitale.dialogues;

/**
 * Représente un choix dans un dialogue
 */
public class DialogueChoice {

    private String text;
    private String responseId;

    /**
     * Constructeur vide OBLIGATOIRE pour le JSON
     */
    public DialogueChoice() {
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public String getResponseId() {
        return responseId;
    }

    public void setResponseId(String responseId) {
        this.responseId = responseId;
    }
}
