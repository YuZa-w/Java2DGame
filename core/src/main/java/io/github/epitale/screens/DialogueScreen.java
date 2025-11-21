package io.github.epitale.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import io.github.epitale.GameState;
import io.github.epitale.Main;
import io.github.epitale.core.BaseScreen;
import io.github.epitale.core.IRenderer;
import io.github.epitale.dialogues.Dialogue;
import io.github.epitale.dialogues.DialogueChoice;
import io.github.epitale.utils.GameStateManager;

/**
 * Écran des dialogues
 * C'est là qu'on parle avec les PNJ et qu'on fait nos choix
 */
public class DialogueScreen extends BaseScreen {

    private final Main game;
    private Stage stage;
    private BitmapFont font;
    private Texture backgroundTexture;
    private Dialogue currentDialogue;
    private Label dialogueLabel;
    private Table choicesTable;

    /**
     * Crée l'écran de dialogue
     * @param game l'instance principale du jeu
     * @param dialogue le dialogue à afficher
     * @param renderer le renderer pour dessiner
     */
    public DialogueScreen(Main game, Dialogue dialogue, IRenderer renderer) {
        super(renderer);
        this.game = game;
        this.currentDialogue = dialogue;
    }

    @Override
    protected void resumeInputProcessor() {

    }

    /**
     * S'exécute quand on arrive sur l'écran
     * Initialise le stage, la font et crée l'interface
     */
    @Override
    public void onEnter() {
        super.onEnter();

        stage = new Stage(new ScreenViewport());
        Gdx.input.setInputProcessor(stage);

        font = new BitmapFont();
        font.getData().setScale(2f);
        font.getRegion().getTexture().setFilter(
            Texture.TextureFilter.Linear,
            Texture.TextureFilter.Linear
        );

        backgroundTexture = new Texture(Gdx.files.internal("images/Spawn.png"));
        createUI();
    }

    /**
     * Construit toute l'interface du dialogue
     * Crée le nom du PNJ, son texte et les boutons de choix
     */
    private void createUI() {
        Table mainTable = new Table();
        mainTable.setFillParent(true);
        stage.addActor(mainTable);

        Label.LabelStyle labelStyle = new Label.LabelStyle(font, Color.WHITE);

        Label npcLabel = new Label(currentDialogue.getNpc(), labelStyle);
        mainTable.add(npcLabel).padBottom(20);
        mainTable.row();

        dialogueLabel = new Label(currentDialogue.getText(), labelStyle);
        dialogueLabel.setWrap(true);
        mainTable.add(dialogueLabel).width(700).padBottom(40);
        mainTable.row();

        choicesTable = new Table();
        mainTable.add(choicesTable);

        buildChoices();
    }

    /**
     * Crée tous les boutons de choix
     * Un bouton par choix possible dans le dialogue
     */
    private void buildChoices() {
        choicesTable.clear();

        TextButton.TextButtonStyle btnStyle = new TextButton.TextButtonStyle();
        btnStyle.font = font;
        btnStyle.fontColor = Color.WHITE;
        btnStyle.overFontColor = Color.YELLOW;

        for (DialogueChoice choice : currentDialogue.getChoices()) {
            TextButton btn = new TextButton(choice.getText(), btnStyle);
            btn.addListener(new ClickListener() {
                @Override
                public void clicked(InputEvent event, float x, float y) {
                    handleChoice(choice);
                }
            });

            choicesTable.add(btn).width(400).height(60).padBottom(15);
            choicesTable.row();
        }
    }

    /**
     * Gère ce qui se passe quand on clique sur un choix
     * Affiche la réponse du PNJ et met un bouton Continuer
     * @param choice le choix qu'on a fait
     */
    private void handleChoice(DialogueChoice choice) {
        String response = currentDialogue.getResponse(choice.getResponseId());
        dialogueLabel.setText(response);
        choicesTable.clear();

        TextButton.TextButtonStyle btnStyle = new TextButton.TextButtonStyle();
        btnStyle.font = font;
        btnStyle.fontColor = Color.WHITE;
        btnStyle.overFontColor = Color.YELLOW;

        TextButton continueBtn = new TextButton("Continuer", btnStyle);
        continueBtn.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                GameStateManager.getInstance(game).setState(GameState.EXPLORATION);
            }
        });

        choicesTable.add(continueBtn).width(300).height(60);
    }

    /**
     * Met à jour l'écran à chaque frame
     * @param deltaTime le temps écoulé depuis la dernière frame
     */
    @Override
    public void update(float deltaTime) {
        stage.act(deltaTime);
    }

    /**
     * Dessine tout à l'écran
     * Le fond d'abord puis le stage avec les textes
     */
    @Override
    public void render() {
        renderer.clear(0, 0, 0, 1);

        renderer.begin();
        renderer.draw(backgroundTexture, 0, 0,
            Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        renderer.end();

        stage.draw();
    }

    /**
     * Appeler quand on redimensionne la fenêtre
     * @param width nouvelle largeur
     * @param height nouvelle hauteur
     */
    @Override
    public void resize(int width, int height) {
        stage.getViewport().update(width, height, true);
    }

    /**
     * Libère toutes les ressources
     */
    @Override
    public void cleanup() {
        if (stage != null) stage.dispose();
        if (font != null) font.dispose();
        if (backgroundTexture != null) backgroundTexture.dispose();
    }
}
