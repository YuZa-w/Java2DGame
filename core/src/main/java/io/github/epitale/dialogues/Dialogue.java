package io.github.epitale.dialogues;

import java.util.HashMap;
import java.util.List;

/**
 * Représente un dialogue complet avec un PNJ
 */
public class Dialogue {

    private String id;
    private String npc;
    private String text;
    private List<DialogueChoice> choices;
    private HashMap<String, String> responses;  // ← CHANGÉ ICI

    /**
     * Constructeur vide OBLIGATOIRE pour le JSON
     */
    public Dialogue() {
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNpc() {
        return npc;
    }

    public void setNpc(String npc) {
        this.npc = npc;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public List<DialogueChoice> getChoices() {
        return choices;
    }

    public void setChoices(List<DialogueChoice> choices) {
        this.choices = choices;
    }

    public HashMap<String, String> getResponses() {  // ← CHANGÉ ICI
        return responses;
    }

    public void setResponses(HashMap<String, String> responses) {  // ← CHANGÉ ICI
        this.responses = responses;
    }

    public String getResponse(String responseId) {
        if (responses == null) return null;
        return responses.get(responseId);
    }
}
