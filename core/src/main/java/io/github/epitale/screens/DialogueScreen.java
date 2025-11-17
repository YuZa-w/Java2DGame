package io.github.epitale.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import io.github.epitale.Main;
import io.github.epitale.dialogues.Dialogue;
import io.github.epitale.dialogues.DialogueChoice;

/**
 * Écran qui affiche un dialogue avec choix
 */
public class DialogueScreen implements Screen {

    private final Main game;
    private Stage stage;
    private BitmapFont font;
    private Texture backgroundTexture;

    private Dialogue currentDialogue;
    private Label dialogueLabel;
    private Table choicesTable;
    private boolean showingResponse;

    public DialogueScreen(Main game, Dialogue dialogue) {
        this.game = game;
        this.currentDialogue = dialogue;
        this.showingResponse = false;
    }

    @Override
    public void show() {
        stage = new Stage(new ScreenViewport());
        Gdx.input.setInputProcessor(stage);

        font = new BitmapFont();
        font.getData().setScale(2f);
        font.getRegion().getTexture().setFilter(
            Texture.TextureFilter.Linear,
            Texture.TextureFilter.Linear
        );

        backgroundTexture = new Texture(
            Gdx.files.internal("images/Spawn.png")
        );

        createUI();
    }

    /**
     * Crée l'interface du dialogue : nom PNJ + texte + choix
     */
    private void createUI() {
        Table mainTable = new Table();
        mainTable.setFillParent(true);
        stage.addActor(mainTable);

        Label.LabelStyle labelStyle = new Label.LabelStyle(font, Color.WHITE);

        // Nom du PNJ
        Label npcLabel = new Label(currentDialogue.getNpc(), labelStyle);
        mainTable.add(npcLabel).padBottom(20);
        mainTable.row();

        // Texte du dialogue
        dialogueLabel = new Label(currentDialogue.getText(), labelStyle);
        dialogueLabel.setWrap(true);
        mainTable.add(dialogueLabel).width(700).padBottom(40);
        mainTable.row();

        // Table pour les choix
        choicesTable = new Table();
        mainTable.add(choicesTable);

        buildChoices();
    }

    /**
     * Crée les boutons pour chaque choix disponible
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
     * Gère le choix du joueur et affiche la réponse
     */
    private void handleChoice(DialogueChoice choice) {
        String response = currentDialogue.getResponse(choice.getResponseId());
        dialogueLabel.setText(response);

        choicesTable.clear();
        showingResponse = true;

        // Bouton pour continuer / sortir
        TextButton.TextButtonStyle btnStyle = new TextButton.TextButtonStyle();
        btnStyle.font = font;
        btnStyle.fontColor = Color.WHITE;
        btnStyle.overFontColor = Color.YELLOW;

        TextButton continueBtn = new TextButton("Continuer", btnStyle);
        continueBtn.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                // Retour au jeu
                game.setScreen(new GameScreen(game));
                dispose();
            }
        });

        choicesTable.add(continueBtn).width(300).height(60);
    }

    @Override
    public void render(float delta) {
        Gdx.gl.glClearColor(0, 0, 0, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        game.batch.begin();
        game.batch.draw(
            backgroundTexture,
            0, 0,
            Gdx.graphics.getWidth(),
            Gdx.graphics.getHeight()
        );
        game.batch.end();

        stage.act(delta);
        stage.draw();
    }

    @Override
    public void resize(int width, int height) {
        stage.getViewport().update(width, height, true);
    }

    @Override
    public void pause() {}
    @Override
    public void resume() {}
    @Override
    public void hide() {}

    @Override
    public void dispose() {
        stage.dispose();
        font.dispose();
        backgroundTexture.dispose();
    }
}
