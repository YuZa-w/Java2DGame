package io.github.epitale.dialogues;

/**
 * Représente un choix dans un dialogue
 * Quand on parle à un PNJ, c'est un des boutons qu'on peut cliquer
 */
public class DialogueChoice {

    private String text;
    private String responseId;

    /**
     * Constructeur pour créer un choix
     */
    public DialogueChoice(String text, String responseId) {
        this.text = text;
        this.responseId = responseId;
    }

    /**
     * Donne le texte du choix
     * @return le texte affiché pour ce choix
     */
    public String getText() {
        return text;
    }

    /**
     * Retourne l'id de la réponse
     * @return l'identifiant de la réponse correspondante
     */
    public String getResponseId() {
        return responseId;
    }
}
