package io.github.epitale.dialogues;

import java.util.List;
import java.util.Map;

/**
 * Représente un dialogue complet avec un PNJ
 */
public class Dialogue {

    private String id;
    private String npc;
    private String text;
    private List<DialogueChoice> choices;
    private Map<String, String> responses;

    /**
     * @return l'identifiant unique du dialogue
     */
    public String getId() {
        return id;
    }

    /**
     * @return le nom du PNJ qui parle
     */
    public String getNpc() {
        return npc;
    }

    /**
     * @return le texte initial du dialogue
     */
    public String getText() {
        return text;
    }

    /**
     * @return la liste des choix possibles
     */
    public List<DialogueChoice> getChoices() {
        return choices;
    }

    /**
     * Récupère la réponse correspondant à un choix
     * @param responseId l'identifiant de la réponse
     * @return le texte de la réponse
     */
    public String getResponse(String responseId) {
        return responses.get(responseId);
    }
}
