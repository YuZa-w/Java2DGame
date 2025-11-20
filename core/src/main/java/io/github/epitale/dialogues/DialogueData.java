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
     * Retourne la liste de tous les dialogues
     * @return la liste complète des dialogues chargés
     */
    public List<Dialogue> getDialogues() {
        return dialogues;
    }
}
