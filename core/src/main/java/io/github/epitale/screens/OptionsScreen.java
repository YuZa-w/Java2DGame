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
 * Permet de régler le son, les contrôles et la résolution
 */
public class OptionsScreen extends BaseScreen {

    private final Main game;
    private Stage stage;
    private BitmapFont font;
    private ControlsSection controlsSection;
    private AudioSection audioSection;

    /**
     * Crée l'écran des options
     * @param game l'instance du jeu
     * @param renderer le renderer pour dessiner
     */
    public OptionsScreen(Main game, IRenderer renderer) {
        super(renderer);
        this.game = game;
    }

    /**
     * Initialise tout au début
     * Crée la font, l'interface et configure les inputs
     */
    @Override
    public void onEnter() {
        super.onEnter();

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
     * Construit toute l'interface des options
     * Met les 3 sections dans une table avec scroll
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
     * Configure les inputs pour le remapping des touches
     * Écoute les touches du clavier pour changer les contrôles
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
     * Ajoute le bouton retour en bas de l'écran
     * @param table la table où ajouter le bouton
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
     * Met à jour le stage chaque frame
     * @param deltaTime temps écoulé
     */
    @Override
    public void update(float deltaTime) {
        stage.act(deltaTime);
    }

    /**
     * Dessine l'écran des options
     */
    @Override
    public void render() {
        renderer.clear(0, 0, 0, 1);
        stage.draw();
    }

    /**
     * Gère le redimensionnement
     * @param width nouvelle largeur
     * @param height nouvelle hauteur
     */
    @Override
    public void resize(int width, int height) {
        stage.getViewport().update(width, height, true);
    }

    /**
     * Libère les ressources
     */
    @Override
    public void cleanup() {
        if (stage != null) stage.dispose();
        if (font != null) font.dispose();
        if (audioSection != null) audioSection.dispose();
    }
}
