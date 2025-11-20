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
 * Écran du menu principal avec curseur façon Undertale
 * Utilise IRenderer au lieu de SpriteBatch directement
 */
public class MenuScreen extends BaseScreen {

    private final Main game;
    private Stage stage;
    private MenuAssets assets;
    private MenuUI ui;

    private List<HoverButton> buttons;
    private int selectedIndex = 0;

    public MenuScreen(Main game, IRenderer renderer) {
        super(renderer);
        this.game = game;
    }

    @Override
    public void onEnter() {
        super.onEnter();

        stage = new Stage(new ScreenViewport());
        Gdx.input.setInputProcessor(stage);

        assets = new MenuAssets();
        assets.load();
        assets.playMusic();

        ui = new MenuUI(stage, assets);
        ui.build(this::startNewGame, this::loadGame, this::openOptions, this::quitGame);

        buttons = ui.getButtons();

        selectedIndex = 0;
        updateButtonHover();
    }

    private void startNewGame() {
        assets.stopMusic();
        GameStateManager.getInstance(game).setState(GameState.TUTORIAL);
    }

    private void loadGame() {
        // TODO: Chargement des sauvegardes
    }

    private void openOptions() {
        assets.stopMusic();
        GameStateManager.getInstance(game).setState(GameState.OPTIONS);
    }

    private void quitGame() {
        Gdx.app.exit();
    }

    @Override
    public void update(float deltaTime) {
        assets.update(deltaTime);
        handleInput();
        stage.act(deltaTime);
    }

    @Override
    public void render() {
        renderer.clear(0, 0, 0, 1);

        TextureRegion frame1 = assets.getCharacter1Frame();
        TextureRegion frame2 = assets.getCharacter2Frame();

        // Dessiner tous les éléments du renderer en une seule fois
        renderer.begin();

        // Personnages
        renderer.draw(frame1, 100, 80, 128, 128);
        renderer.draw(frame2, 600, 80, 128, 128);

        // Curseur
        if (!buttons.isEmpty()) {
            Image selected = buttons.get(selectedIndex).getImage();
            TextureRegion cursorTex = new TextureRegion(assets.getCursor());

            float cursorWidth = 64f;
            float cursorHeight = 64f;

            Vector2 buttonPos = new Vector2(0, 0);
            selected.localToStageCoordinates(buttonPos);

            float cursorX = buttonPos.x - cursorWidth - 20f;
            float buttonHeight = selected.getHeight() * selected.getScaleY();
            float cursorY = buttonPos.y + (buttonHeight / 2f) - (cursorHeight / 2f);

            renderer.draw(cursorTex, cursorX, cursorY, cursorWidth, cursorHeight);
        }

        renderer.end();
        stage.draw();
    }

    /**
     * Applique le hover sur le bouton sélectionné par le curseur
     */
    private void updateButtonHover() {
        for (int i = 0; i < buttons.size(); i++) {
            HoverButton hb = buttons.get(i);
            Image img = hb.getImage();
            if (i == selectedIndex) {
                img.setScale(1.05f);
                img.setColor(Color.YELLOW);
            } else {
                img.setScale(1.0f);
                img.setColor(Color.WHITE);
            }
        }
    }

    private void handleInput() {
        // Clavier ↑ ↓
        if (Gdx.input.isKeyJustPressed(Input.Keys.DOWN)) {
            selectedIndex = (selectedIndex + 1) % buttons.size();
            updateButtonHover();
        }
        if (Gdx.input.isKeyJustPressed(Input.Keys.UP)) {
            selectedIndex = (selectedIndex - 1 + buttons.size()) % buttons.size();
            updateButtonHover();
        }

        // Validation ENTER
        if (Gdx.input.isKeyJustPressed(Input.Keys.ENTER)) {
            buttons.get(selectedIndex).click();
        }

        // Survol souris
        float mouseX = Gdx.input.getX();
        float mouseY = Gdx.graphics.getHeight() - Gdx.input.getY();

        for (int i = 0; i < buttons.size(); i++) {
            Image img = buttons.get(i).getImage();
            if (img.getX() <= mouseX && mouseX <= img.getX() + img.getWidth()
                && img.getY() <= mouseY && mouseY <= img.getY() + img.getHeight()) {
                selectedIndex = i;
                updateButtonHover();
            }
        }
    }

    @Override
    public void resize(int width, int height) {
        stage.getViewport().update(width, height, true);
        stage.clear();
        ui.build(this::startNewGame, this::loadGame, this::openOptions, this::quitGame);
        buttons = ui.getButtons();
        selectedIndex = 0;
    }

    @Override
    public void cleanup() {
        if (stage != null) stage.dispose();
        if (assets != null) assets.dispose();
    }
}
