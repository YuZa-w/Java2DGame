package io.github.epitale.dialogues;

/**
 * Représente un choix dans un dialogue
 */
public class DialogueChoice {

    private String text;
    private String responseId;

    /**
     * @return le texte affiché pour ce choix
     */
    public String getText() {
        return text;
    }

    /**
     * @return l'identifiant de la réponse correspondante
     */
    public String getResponseId() {
        return responseId;
    }
}
