package io.github.epitale.dialogues;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.utils.Json;
import java.util.HashMap;
import java.util.Map;

/**
 * Charge et gère tous les dialogues depuis le fichier JSON
 */
public class DialogueManager {

    private static DialogueManager instance;
    private Map<String, Dialogue> dialogues;

    private DialogueManager() {
        dialogues = new HashMap<>();
        loadDialogues();
    }

    public static DialogueManager getInstance() {
        if (instance == null) {
            instance = new DialogueManager();
        }
        return instance;
    }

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

    public Dialogue getDialogue(String id) {
        Dialogue d = dialogues.get(id);
        if (d == null) {
            Gdx.app.error("DialogueManager", "Dialogue introuvable : " + id);
        } else {
            Gdx.app.log("DialogueManager", "Dialogue trouvé : " + id);
        }
        return d;
    }
}
