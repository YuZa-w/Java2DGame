package io.github.epitale.screens.exploration;

import io.github.epitale.dialogues.Dialogue;
import io.github.epitale.dialogues.DialogueChoice;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Base de données des dialogues
 * Créés directement en code (sans JSON)
 */
public class DialogueDatabase {

    private static Map<String, Dialogue> dialogues = new HashMap<>();

    static {
        createDialogues();
    }

    /**
     * Crée tous les dialogues du jeu
     */
    private static void createDialogues() {
        // Dialogue d'intro (sans choix)
        Dialogue intro = createDialogue(
            "intro",
            "Dasel",
            "Je... je viens de voir Valentine se faire attraper.\n" +
                "Avant que j'aie le temps de réagir, il l'a attrapée.\n" +
                "Aide-moi... je t'en supplie."
        );
        dialogues.put("intro", intro);

        // Dialogue de Dasel avec choix
        Map<String, String> daselResponses = new HashMap<>();
        daselResponses.put("response_yes", "Dasel : Super ! On y va ensemble !");
        daselResponses.put("response_no", "Dasel : Continue de chercher, je compte sur toi.");

        List<DialogueChoice> daselChoices = new ArrayList<>();
        daselChoices.add(createChoice("Oui, j'ai une piste !", "response_yes"));
        daselChoices.add(createChoice("Non, pas encore...", "response_no"));

        Dialogue daselDialogue = createDialogue(
            "dasel_intro",
            "Dasel",
            "Tu as trouvé quelque chose ?\n" +
                "Qu'est-ce que tu me réponds ?",
            daselChoices,
            daselResponses
        );
        dialogues.put("dasel_intro", daselDialogue);

        // Dialogue de boss avec choix
        Map<String, String> bossResponses = new HashMap<>();
        bossResponses.put("response_ready", "??? : Alors viens !");
        bossResponses.put("response_wait", "??? : Il est trop tard pour fuir !");

        List<DialogueChoice> bossChoices = new ArrayList<>();
        bossChoices.add(createChoice("Je suis prêt !", "response_ready"));
        bossChoices.add(createChoice("Attendez...", "response_wait"));

        Dialogue bossDialogue = createDialogue(
            "boss_intro",
            "???",
            "Tu oses me défier ?\n" +
                "Prépare-toi à souffrir !",
            bossChoices,
            bossResponses
        );
        dialogues.put("boss_intro", bossDialogue);
    }

    /**
     * Crée un dialogue simple sans choix
     */
    private static Dialogue createDialogue(String id, String npc, String text) {
        return createDialogue(id, npc, text, new ArrayList<>(), new HashMap<>());
    }

    /**
     * Crée un dialogue avec choix
     */
    private static Dialogue createDialogue(String id, String npc, String text,
                                           List<DialogueChoice> choices,
                                           Map<String, String> responses) {
        return new Dialogue(id, npc, text, choices, responses);
    }

    /**
     * Crée un choix
     */
    private static DialogueChoice createChoice(String text, String responseId) {
        return new DialogueChoice(text, responseId);
    }

    /**
     * Récupère un dialogue par son ID
     */
    public static Dialogue getDialogue(String id) {
        return dialogues.get(id);
    }
}
