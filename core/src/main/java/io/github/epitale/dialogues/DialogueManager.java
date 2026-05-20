package io.github.epitale.dialogues;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.utils.Json;
import java.util.HashMap;
import java.util.Map;

/**
 * Gestionnaire central des dialogues
 * Charge les dialogues depuis dialogues.json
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

    /**
     * Charge tous les dialogues depuis le JSON
     */
    private void loadDialogues() {
        try {
            FileHandle file = Gdx.files.internal("dialogues.json");
            Json json = new Json();
            DialogueData data = json.fromJson(DialogueData.class, file);

            for (Dialogue dialogue : data.getDialogues()) {
                dialogues.put(dialogue.getId(), dialogue);
            }

            System.out.println(dialogues.size() + " dialogues chargés");
        } catch (Exception e) {
            System.err.println("Erreur chargement dialogues : " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Récupère un dialogue par son ID
     */
    public Dialogue getDialogue(String id) {
        return dialogues.get(id);
    }
}
