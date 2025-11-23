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
 * Écran du menu principal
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

        disablePause();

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

    @Override
    protected void resumeInputProcessor() {
        Gdx.input.setInputProcessor(stage);
    }

    private void startNewGame() {
        assets.stopMusic();
        GameStateManager.getInstance(game).setState(GameState.TUTORIAL);
    }

    private void loadGame() {
        // TODO
    }

    private void openOptions() {
        GameStateManager.getInstance(game).setState(GameState.OPTIONS);
    }

    private void quitGame() {
        Gdx.app.exit();
    }

    @Override
    public void update(float deltaTime) {
        handleInput();
        stage.act(deltaTime);
    }

    @Override
    public void render() {
        renderer.clear(0, 0, 0, 1);

        // Dessiner le stage d'abord (boutons)
        stage.draw();

        // Puis dessiner le curseur PAR-DESSUS avec la bonne projection
        if (!buttons.isEmpty()) {
            Image selected = buttons.get(selectedIndex).getImage();

            // Récupérer la position du bouton dans le stage
            Vector2 buttonPos = selected.localToStageCoordinates(new Vector2(0, 0));

            float cursorWidth = 64f;
            float cursorHeight = 64f;

            // Position du curseur
            float cursorX = buttonPos.x - cursorWidth - 20f;
            float buttonHeight = selected.getHeight();
            float cursorY = buttonPos.y + (buttonHeight / 2f) - (cursorHeight / 2f);

            // Dessiner le curseur avec la projection du stage
            renderer.setProjectionMatrix(stage.getCamera().combined);
            renderer.begin();

            TextureRegion cursorTex = new TextureRegion(assets.getCursor());
            renderer.draw(cursorTex, cursorX, cursorY, cursorWidth, cursorHeight);

            renderer.end();
        }
    }

    private void updateButtonHover() {
        for (int i = 0; i < buttons.size(); i++) {
            HoverButton hb = buttons.get(i);
            Image img = hb.getImage();
            if (i == selectedIndex) {
                img.setScale(1.05f);
                img.setColor(Color.RED);
            } else {
                img.setScale(1.0f);
                img.setColor(Color.WHITE);
            }
        }
    }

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
        updateButtonHover();
    }

    @Override
    public void cleanup() {
        if (stage != null) stage.dispose();
        if (assets != null) assets.dispose();
    }
}
