package io.github.epitale.dialogues;

import java.util.List;

/**
 * Conteneur pour la liste de tous les dialogues
 * Correspond à la structure du fichier JSON
 * C'est juste pour charger le JSON correctement
 */
public class DialogueData {

    private List<Dialogue> dialogues;

    /**
     * Constructeur vide pour le JSON
     */
    public DialogueData() {
    }

    /**
     * Retourne la liste de tous les dialogues
     * @return la liste complète des dialogues chargés
     */
    public List<Dialogue> getDialogues() {
        return dialogues;
    }

    /**
     * Définit la liste des dialogues
     * @param dialogues la liste à définir
     */
    public void setDialogues(List<Dialogue> dialogues) {
        this.dialogues = dialogues;
    }
}
