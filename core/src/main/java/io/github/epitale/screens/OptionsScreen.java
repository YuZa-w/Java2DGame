package io.github.epitale.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.InputListener;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.ScrollPane;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import io.github.epitale.GameState;
import io.github.epitale.Main;
import io.github.epitale.core.BaseScreen;
import io.github.epitale.core.IRenderer;
import io.github.epitale.screens.options.AudioSection;
import io.github.epitale.screens.options.ControlsSection;
import io.github.epitale.screens.options.ResolutionSection;
import io.github.epitale.utils.GameStateManager;

/**
 * ecran des options
 * permet de gerer les parametres du jeu comme la resolution, le son et les controles
 */
public class OptionsScreen extends BaseScreen {

    private final Main game;
    private Stage stage;
    private BitmapFont font;
    private ControlsSection controlsSection;
    private AudioSection audioSection;

    /**
     * constructeur
     * @param game instance principale du jeu
     * @param renderer moteur de rendu abstrait
     */
    public OptionsScreen(Main game, IRenderer renderer) {
        super(renderer);
        this.game = game;
    }

    /**
     * initialise l ecran, cree l interface et configure l input
     */
    @Override
    public void onEnter() {
        super.onEnter();

        disablePause();

        stage = new Stage(new ScreenViewport());
        font = new BitmapFont();
        font.getData().setScale(1.8f);
        font.getRegion().getTexture().setFilter(
            Texture.TextureFilter.Linear,
            Texture.TextureFilter.Linear
        );

        createUI();
        setupInput();
    }

    /**
     * restaure le processeur d input
     */
    @Override
    protected void resumeInputProcessor() {
        Gdx.input.setInputProcessor(stage);
    }

    /**
     * cree l interface graphique des options
     */
    private void createUI() {
        Table mainTable = new Table();
        mainTable.setFillParent(true);

        Table contentTable = new Table();

        ResolutionSection resolutionSection = new ResolutionSection(font);
        audioSection = new AudioSection(font);
        controlsSection = new ControlsSection(font, stage);

        resolutionSection.build(contentTable);
        audioSection.build(contentTable);
        controlsSection.build(contentTable);

        ScrollPane scrollPane = new ScrollPane(contentTable);
        scrollPane.setFadeScrollBars(false);

        mainTable.add(scrollPane).expand().fill().pad(50);
        mainTable.row();

        addBackButton(mainTable);
        stage.addActor(mainTable);
    }

    /**
     * configure l input clavier pour les controles
     */
    private void setupInput() {
        stage.addListener(new InputListener() {
            @Override
            public boolean keyDown(InputEvent event, int keycode) {
                return controlsSection.handleKeyInput(keycode);
            }
        });
        Gdx.input.setInputProcessor(stage);
    }

    /**
     * ajoute le bouton retour vers le menu principal
     * @param table table principale de l interface
     */
    private void addBackButton(Table table) {
        TextButton.TextButtonStyle style = new TextButton.TextButtonStyle();
        style.font = font;
        style.fontColor = Color.WHITE;
        style.overFontColor = Color.RED;

        TextButton backBtn = new TextButton("RETOUR", style);
        backBtn.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                GameStateManager.getInstance(game).setState(GameState.MENU);
            }
        });

        table.add(backBtn).width(250).height(60).padBottom(30);
    }

    /**
     * met a jour l ecran
     * @param deltaTime temps ecoule depuis la derniere frame
     */
    @Override
    public void update(float deltaTime) {
        stage.act(deltaTime);
    }

    /**
     * rend l ecran
     */
    @Override
    public void render() {
        renderer.clear(0, 0, 0, 1);
        stage.draw();
    }

    /**
     * redimensionne l ecran
     * @param width nouvelle largeur
     * @param height nouvelle hauteur
     */
    @Override
    public void resize(int width, int height) {
        stage.getViewport().update(width, height, true);
    }

    /**
     * libere les ressources utilisees
     */
    @Override
    public void cleanup() {
        if (stage != null) stage.dispose();
        if (font != null) font.dispose();
        if (audioSection != null) audioSection.dispose();
    }
}
