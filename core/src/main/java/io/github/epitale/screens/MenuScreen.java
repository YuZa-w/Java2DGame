package io.github.epitale.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import io.github.epitale.GameState;
import io.github.epitale.Main;
import io.github.epitale.core.BaseScreen;
import io.github.epitale.core.IRenderer;
import io.github.epitale.screens.menu.HoverButton;
import io.github.epitale.screens.menu.MenuAssets;
import io.github.epitale.screens.menu.MenuUI;
import io.github.epitale.utils.GameStateManager;

import java.util.List;

/**
 * ecran du menu principal
 * gere l affichage des boutons, la navigation au clavier et a la souris
 * gere le curseur qui indique le bouton selectionne
 * gere la musique du menu et les actions associees aux boutons
 */
public class MenuScreen extends BaseScreen {

    private final Main game;
    private Stage stage;
    private MenuAssets assets;
    private MenuUI ui;
    private List<HoverButton> buttons;
    private int selectedIndex = 0;
    private TextureRegion cursorRegion;

    /**
     * constructeur
     * @param game instance principale du jeu
     * @param renderer moteur de rendu abstrait
     */
    public MenuScreen(Main game, IRenderer renderer) {
        super(renderer);
        this.game = game;
    }

    /**
     * initialisation de l ecran
     * charge les assets, la musique et le ui
     * configure le stage et le curseur
     */
    @Override
    public void onEnter() {
        super.onEnter();
        disablePause();
        stage = new Stage(new ScreenViewport());
        Gdx.input.setInputProcessor(stage);
        assets = new MenuAssets();
        assets.load();
        cursorRegion = new TextureRegion(assets.getCursor());
        assets.playMusic();
        ui = new MenuUI(stage, assets);
        ui.build(this::startNewGame, this::openOptions, this::quitGame);
        buttons = ui.getButtons();
        selectedIndex = 0;
        updateButtonHover();
    }

    /**
     * restaure le processeur d input pour le stage
     */
    @Override
    protected void resumeInputProcessor() {
        Gdx.input.setInputProcessor(stage);
    }

    private void startNewGame() {
        assets.stopMusic();
        GameStateManager.getInstance().startNewGame();
    }

    private void openOptions() {
        GameStateManager.getInstance().setState(GameState.OPTIONS);
    }

    private void quitGame() {
        Gdx.app.exit();
    }

    /**
     * mise a jour du menu
     * gere les mouvements du curseur et les selections
     * @param deltaTime temps ecoule depuis la derniere frame
     */
    @Override
    public void update(float deltaTime) {
        handleInput();
        stage.act(deltaTime);
    }

    /**
     * rendu du menu et du curseur
     */
    @Override
    public void render() {
        renderer.clear(0, 0, 0, 1);
        stage.draw();

        if (!buttons.isEmpty()) {
            Image selected = buttons.get(selectedIndex).getImage();
            Vector2 buttonPos = selected.localToStageCoordinates(new Vector2(0, 0));
            float cursorWidth = 64f;
            float cursorHeight = 64f;
            float cursorX = buttonPos.x - cursorWidth - 20f;
            float buttonHeight = selected.getHeight();
            float cursorY = buttonPos.y + (buttonHeight / 2f) - (cursorHeight / 2f);

            renderer.setProjectionMatrix(stage.getCamera().combined);
            renderer.begin();
            renderer.draw(cursorRegion, cursorX, cursorY, cursorWidth, cursorHeight);
            renderer.end();
        }
    }

    /**
     * met a jour l affichage du curseur selon le bouton selectionne
     */
    private void updateButtonHover() {
        for (int i = 0; i < buttons.size(); i++) {
            HoverButton hb = buttons.get(i);
            Image img = hb.getImage();
            if (i == selectedIndex) {
                img.setScale(1.05f);
                img.setColor(Color.RED);
            } else {
                img.setScale(1f);
                img.setColor(Color.WHITE);
            }
        }
    }

    /**
     * gere les inputs clavier et souris pour naviguer dans le menu
     */
    private void handleInput() {
        if (Gdx.input.isKeyJustPressed(Input.Keys.DOWN)) {
            selectedIndex = (selectedIndex + 1) % buttons.size();
            updateButtonHover();
        }
        if (Gdx.input.isKeyJustPressed(Input.Keys.UP)) {
            selectedIndex = (selectedIndex - 1 + buttons.size()) % buttons.size();
            updateButtonHover();
        }
        if (Gdx.input.isKeyJustPressed(Input.Keys.ENTER)) {
            buttons.get(selectedIndex).click();
        }

        Vector2 stageCoords = stage.screenToStageCoordinates(new Vector2(Gdx.input.getX(), Gdx.input.getY()));
        for (int i = 0; i < buttons.size(); i++) {
            Image img = buttons.get(i).getImage();
            Vector2 imgPos = img.localToStageCoordinates(new Vector2(0, 0));
            if (imgPos.x <= stageCoords.x && stageCoords.x <= imgPos.x + img.getWidth()
                && imgPos.y <= stageCoords.y && stageCoords.y <= imgPos.y + img.getHeight()) {
                selectedIndex = i;
                updateButtonHover();
            }
        }
    }

    /**
     * redimensionnement de l ecran
     * @param width largeur
     * @param height hauteur
     */
    @Override
    public void resize(int width, int height) {
        stage.clear();
        stage.getViewport().update(width, height, true);
        ui.build(this::startNewGame, this::openOptions, this::quitGame);
        buttons = ui.getButtons();
        selectedIndex = 0;
        updateButtonHover();
    }

    /**
     * nettoyage des ressources utilisees par le menu
     */
    @Override
    public void cleanup() {
        if (stage != null) stage.dispose();
        if (assets != null) assets.dispose();
    }
}

