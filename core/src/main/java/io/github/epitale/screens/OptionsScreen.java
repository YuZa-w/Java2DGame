package io.github.epitale.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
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
import io.github.epitale.screens.options.AudioSection;
import io.github.epitale.screens.options.ControlsSection;
import io.github.epitale.screens.options.ResolutionSection;
import io.github.epitale.GameState;
import io.github.epitale.utils.GameStateManager;
import io.github.epitale.Main;

/**
 * Écran des options de jeu
 * On peut changer la résolution, le volume et les touches du clavier
 */
public class OptionsScreen implements Screen {

    private final Main game;
    private Stage stage;
    private BitmapFont font;
    private ControlsSection controlsSection;
    private AudioSection audioSection;

    public OptionsScreen(Main game) {
        this.game = game;
    }

    /**
     * Appeler quand on arrive sur l'écran
     */
    @Override
    public void show() {
        stage = new Stage(new ScreenViewport());

        font = new BitmapFont();
        font.getData().setScale(1.8f);
        font.getRegion().getTexture().setFilter(Texture.TextureFilter.Linear, Texture.TextureFilter.Linear);

        createUI();
        setupInput();
    }

    /**
     * Crée l'interface des options avec les 3 sections + le bouton retour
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
     * Configure les inputs pour pouvoir changer les touches du clavier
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
     * Ajoute le bouton "RETOUR" qui ramène au menu
     * @param table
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
                dispose();
            }
        });

        table.add(backBtn).width(250).height(60).padBottom(30);
    }

    @Override
    public void render(float delta) {
        Gdx.gl.glClearColor(0, 0, 0, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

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
        audioSection.dispose();
    }
}
