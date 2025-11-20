package io.github.epitale.dialogues;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.utils.Json;
import java.util.HashMap;
import java.util.Map;

/**
 * Charge et gère tous les dialogues depuis le fichier JSON
 * C'est lui qui s'occupe de tout charger au démarrage
 */
public class DialogueManager {

    private static DialogueManager instance;
    private Map<String, Dialogue> dialogues;

    /**
     * Constructeur privé pour le singleton
     * On charge directement les dialogues à la création
     */
    private DialogueManager() {
        dialogues = new HashMap<>();
        loadDialogues();
    }

    /**
     * Retourne l'instance unique du DialogueManager
     * Crée l'instance si elle n'existe pas encore
     * @return l'instance du manager
     */
    public static DialogueManager getInstance() {
        if (instance == null) {
            instance = new DialogueManager();
        }
        return instance;
    }

    /**
     * Charge tous les dialogues depuis le fichier dialogues.json
     * Met tout dans la map pour pouvoir les récupérer après
     */
    private void loadDialogues() {
        try {
            Gdx.app.log("DialogueManager", "Chargement des dialogues...");

            Json json = new Json();
            DialogueData data = json.fromJson(
                DialogueData.class,
                Gdx.files.internal("dialogues.json")
            );

            if (data == null || data.getDialogues() == null) {
                Gdx.app.error("DialogueManager", "Aucun dialogue chargé !");
                return;
            }

            for (Dialogue dialogue : data.getDialogues()) {
                dialogues.put(dialogue.getId(), dialogue);
                Gdx.app.log("DialogueManager", "Dialogue chargé : " + dialogue.getId());
            }

            Gdx.app.log("DialogueManager", "Total dialogues : " + dialogues.size());

        } catch (Exception e) {
            Gdx.app.error("DialogueManager", "Erreur chargement JSON", e);
        }
    }

    /**
     * Récupère un dialogue avec son id
     * Affiche une erreur si le dialogue n'existe pas
     * @param id l'identifiant du dialogue à récupérer
     * @return le dialogue correspondant ou null si introuvable
     */
    public Dialogue getDialogue(String id) {
        Dialogue d = dialogues.get(id);
        if (d == null) {
            Gdx.app.error("DialogueManager", "Dialogue introuvable : " + id);
        } else {
            Gdx.app.log("DialogueManager", "Dialogue trouvé : " + id);
        }
        return d;
    }

    /**
     * Récupère les lignes d'un dialogue sous forme de tableau de String
     * Pratique pour l'utiliser directement avec DialogueBox
     * @param id l'identifiant du dialogue
     * @return tableau de lignes de dialogue, ou tableau vide si introuvable
     */
    public String[] getDialogueLines(String id) {
        Dialogue dialogue = getDialogue(id);
        if (dialogue != null && dialogue.getText() != null) {
            return dialogue.getText().split("\n");
        }
        return new String[0]; // retourne un tableau vide si dialogue introuvable
    }
}
