package io.github.epitale.dialogues;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;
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
            Gdx.app.log("DialogueManager", "=== DEBUT CHARGEMENT ===");

            FileHandle file = Gdx.files.internal("dialogues.json");
            Gdx.app.log("DialogueManager", "Fichier existe : " + file.exists());
            Gdx.app.log("DialogueManager", "Chemin : " + file.path());

            if (!file.exists()) {
                Gdx.app.error("DialogueManager", "ERREUR : Le fichier dialogues.json n'existe pas !");
                return;
            }

            String jsonContent = file.readString();
            Gdx.app.log("DialogueManager", "Contenu JSON : " + jsonContent.substring(0, Math.min(100, jsonContent.length())));

            Json json = new Json();
            DialogueData data = json.fromJson(DialogueData.class, jsonContent);

            if (data == null) {
                Gdx.app.error("DialogueManager", "ERREUR : data est null !");
                return;
            }

            if (data.getDialogues() == null) {
                Gdx.app.error("DialogueManager", "ERREUR : liste de dialogues est null !");
                return;
            }

            Gdx.app.log("DialogueManager", "Nombre de dialogues trouvés : " + data.getDialogues().size());

            for (Dialogue dialogue : data.getDialogues()) {
                if (dialogue != null && dialogue.getId() != null) {
                    dialogues.put(dialogue.getId(), dialogue);
                    Gdx.app.log("DialogueManager", "✓ Dialogue chargé : " + dialogue.getId() +
                        " | NPC: " + dialogue.getNpc() +
                        " | Texte: " + (dialogue.getText() != null ? dialogue.getText().substring(0, Math.min(30, dialogue.getText().length())) : "null"));
                }
            }

            Gdx.app.log("DialogueManager", "=== TOTAL : " + dialogues.size() + " dialogues chargés ===");

        } catch (Exception e) {
            Gdx.app.error("DialogueManager", "=== ERREUR CRITIQUE ===");
            Gdx.app.error("DialogueManager", "Message : " + e.getMessage());
            e.printStackTrace();
        }
    }

    public Dialogue getDialogue(String id) {
        Gdx.app.log("DialogueManager", "Recherche dialogue : " + id);
        Dialogue d = dialogues.get(id);
        if (d == null) {
            Gdx.app.error("DialogueManager", "✗ Dialogue introuvable : " + id);
            Gdx.app.log("DialogueManager", "Dialogues disponibles : " + dialogues.keySet());
        } else {
            Gdx.app.log("DialogueManager", "✓ Dialogue trouvé : " + id);
        }
        return d;
    }
}
