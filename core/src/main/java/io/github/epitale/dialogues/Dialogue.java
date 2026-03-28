package io.github.epitale.dialogues;

import java.util.HashMap;
import java.util.List;

public class Dialogue {
    private String id;
    private String npc;
    private String text;
    private List<DialogueChoice> choices;
    private HashMap<String, ResponseData> responses;


    // Getters
    public String getId() { return id; }
    public String getNpc() { return npc != null ? npc : ""; }
    public String getText() { return text; }
    public List<DialogueChoice> getChoices() { return choices; }

    /**
     * Récupère le texte de réponse pour un choix
     */
    public String getResponse(String responseId) {
        if (responses != null && responses.containsKey(responseId)) {
            return responses.get(responseId).getText();
        }
        return "";
    }

    /**
     * Récupère l'ID du dialogue suivant
     */
    public String getNextDialogue(String responseId) {
        if (responses != null && responses.containsKey(responseId)) {
            return responses.get(responseId).getNext();
        }
        return null;
    }

    /**
     * Classe interne pour les réponses
     */
    public static class ResponseData {
        private String text;
        private String next;

        public String getText() { return text; }
        public String getNext() { return next; }
    }
}
