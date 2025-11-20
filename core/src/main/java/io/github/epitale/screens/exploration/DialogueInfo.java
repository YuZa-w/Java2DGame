package io.github.epitale.screens.exploration;

/**
 * Informations simplifiées d'un dialogue pour l'affichage
 * Wrapper autour de io.github.epitale.dialogues.Dialogue
 */
public class DialogueInfo {

    private io.github.epitale.dialogues.Dialogue dialogue;

    public DialogueInfo(io.github.epitale.dialogues.Dialogue dialogue) {
        this.dialogue = dialogue;
    }

    public String getNpcName() {
        return dialogue.getNpc();
    }

    public String getText() {
        return dialogue.getText();
    }

    public java.util.List<io.github.epitale.dialogues.DialogueChoice> getChoices() {
        return dialogue.getChoices();
    }

    public boolean hasChoices() {
        return dialogue.getChoices() != null && !dialogue.getChoices().isEmpty();
    }

    public String getResponse(String responseId) {
        return dialogue.getResponse(responseId);
    }
}
