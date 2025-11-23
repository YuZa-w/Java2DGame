package io.github.epitale.dialogues;

/**
 * represente un choix de dialogue
 */
public class DialogueChoice {

    private String id;
    private String text;

    /**
     * constructeur vide requis pour le chargement json
     */
    public DialogueChoice() {
    }

    /**
     * @return le texte du choix
     */
    public String getText() {
        return text;
    }

    /**
     * definit le texte du choix
     */
    public void setText(String text) {
        this.text = text;
    }

    /**
     * @return l identifiant de reponse associe
     */
    public String getResponseId() {
        return id;
    }

    /**
     * definit l identifiant de reponse associe
     */
    public void setResponseId(String responseId) {
        this.id = responseId;
    }
}
