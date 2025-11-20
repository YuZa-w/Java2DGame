package io.github.epitale.dialogues;

import java.util.List;
import java.util.Map;

/**
 * Représente un dialogue complet avec un PNJ
 * C'est ici qu'on stocke tout ce qu'un PNJ peut dire
 */
public class Dialogue {

    private String id;
    private String npc;
    private String text;
    private List<DialogueChoice> choices;
    private Map<String, String> responses;

    /**
     * Constructeur pour créer un dialogue
     */
    public Dialogue(String id, String npc, String text,
                    List<DialogueChoice> choices,
                    Map<String, String> responses) {
        this.id = id;
        this.npc = npc;
        this.text = text;
        this.choices = choices;
        this.responses = responses;
    }

    /**
     * Récupère l'id du dialogue
     * @return l'identifiant unique du dialogue
     */
    public String getId() {
        return id;
    }

    /**
     * Donne le nom du PNJ
     * @return le nom du PNJ qui parle
     */
    public String getNpc() {
        return npc;
    }

    /**
     * Retourne ce que le PNJ dit au début
     * @return le texte initial du dialogue
     */
    public String getText() {
        return text;
    }

    /**
     * Retourne tous les choix qu'on peut faire
     * @return la liste des choix possibles
     */
    public List<DialogueChoice> getChoices() {
        return choices;
    }

    /**
     * Cherche la réponse qui correspond au choix qu'on a fait
     * @param responseId l'id de la réponse qu'on veut
     * @return le texte de la réponse
     */
    public String getResponse(String responseId) {
        return responses.get(responseId);
    }
}
