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
 * Écran des options
 */
public class OptionsScreen extends BaseScreen {

    private final Main game;
    private Stage stage;
    private BitmapFont font;
    private ControlsSection controlsSection;
    private AudioSection audioSection;
    private GameState previousState; // ← AJOUTÉ

    /**
     * Constructeur avec état précédent
     */
    public OptionsScreen(Main game, IRenderer renderer, GameState previousState) {
        super(renderer);
        this.game = game;
        this.previousState = previousState; // ← AJOUTÉ
    }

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

    @Override
    protected void resumeInputProcessor() {
        Gdx.input.setInputProcessor(stage);
    }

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

    private void setupInput() {
        stage.addListener(new InputListener() {
            @Override
            public boolean keyDown(InputEvent event, int keycode) {
                return controlsSection.handleKeyInput(keycode);
            }
        });
        Gdx.input.setInputProcessor(stage);
    }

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

    public OptionsScreen(Main game, IRenderer renderer) {
        super(renderer);
        this.game = game;
    }

    @Override
    public void update(float deltaTime) {
        stage.act(deltaTime);
    }

    @Override
    public void render() {
        renderer.clear(0, 0, 0, 1);
        stage.draw();
    }

    @Override
    public void resize(int width, int height) {
        stage.getViewport().update(width, height, true);
    }

    @Override
    public void cleanup() {
        if (stage != null) stage.dispose();
        if (font != null) font.dispose();
        if (audioSection != null) audioSection.dispose();
    }
}
