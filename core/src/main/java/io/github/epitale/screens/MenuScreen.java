package io.github.epitale.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import io.github.epitale.screens.menu.MenuAssets;
import io.github.epitale.screens.menu.MenuUI;
import io.github.epitale.screens.menu.HoverButton;
import io.github.epitale.GameState;
import io.github.epitale.utils.GameStateManager;
import io.github.epitale.Main;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.graphics.Color;

import java.util.List;

/**
 * Écran du menu principal avec curseur façon Undertale.
 */
public class MenuScreen implements Screen {

    private final Main game;
    private Stage stage;
    private MenuAssets assets;
    private MenuUI ui;
    private SpriteBatch batch;

    // Curseur
    private List<HoverButton> buttons;
    private int selectedIndex = 0;

    public MenuScreen(Main game) {
        this.game = game;
    }

    @Override
    public void show() {
        stage = new Stage(new ScreenViewport());
        Gdx.input.setInputProcessor(stage);

        assets = new MenuAssets();
        assets.load();
        assets.playMusic();

        ui = new MenuUI(stage, assets);
        ui.build(this::startNewGame, this::loadGame, this::openOptions, this::quitGame);

        batch = new SpriteBatch();

        // Récupère les boutons créés dans MenuUI
        buttons = ui.getButtons();

        // Sélectionne le premier bouton dès le lancement et applique le hover
        selectedIndex = 0;
        updateButtonHover(); // ← IMPORTANT : applique le hover sur le premier bouton
    }

    private void startNewGame() {
        assets.stopMusic();
        GameStateManager.getInstance(game).setState(GameState.NOUVELLE_PARTIE);
        dispose();
    }

    private void loadGame() {
        // TODO : chargement plus tard
    }

    private void openOptions() {
        assets.stopMusic();
        GameStateManager.getInstance(game).setState(GameState.OPTIONS);
        dispose();
    }

    private void quitGame() {
        Gdx.app.exit();
    }

    @Override
    public void render(float delta) {
        Gdx.gl.glClearColor(0, 0, 0, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        assets.update(delta);

        // Animation des persos
        TextureRegion frame1 = assets.getCharacter1Frame();
        TextureRegion frame2 = assets.getCharacter2Frame();

        batch.begin();
        batch.draw(frame1, 100, 80, 128, 128);
        batch.draw(frame2, 600, 80, 128, 128);
        batch.end();

        handleInput();
        drawCursor();

        stage.act(delta);
        stage.draw();
    }

    /**
     * Applique le hover sur le bouton sélectionné par le curseur clavier
     */
    private void updateButtonHover() {
        for (int i = 0; i < buttons.size(); i++) {
            HoverButton hb = buttons.get(i);
            Image img = hb.getImage();
            if (i == selectedIndex) {
                img.setScale(1.05f);       // zoom
                img.setColor(Color.YELLOW); // couleur jaune
            } else {
                img.setScale(1.0f);        // taille normale
                img.setColor(Color.WHITE);  // couleur normale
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
                updateButtonHover(); // met à jour l'effet hover clavier + souris
            }
        }
    }


    private void drawCursor() {
        if (buttons.isEmpty()) return;

        Image selected = buttons.get(selectedIndex).getImage();

        Vector2 pos = new Vector2(0, selected.getHeight() / 2f);
        selected.localToStageCoordinates(pos);

        float cursorWidth = 64f;   // ajuste la taille du curseur
        float cursorHeight = 64f;

        batch.begin();
        batch.draw(assets.getCursor(), pos.x - cursorWidth - 10, pos.y - cursorHeight / 2f, cursorWidth, cursorHeight);
        batch.end();
    }

    @Override
    public void resize(int width, int height) {
        stage.getViewport().update(width, height, true);
        stage.clear();
        ui.build(this::startNewGame, this::loadGame, this::openOptions, this::quitGame);
        buttons = ui.getButtons();
        selectedIndex = 0;
    }

    @Override public void pause() {}
    @Override public void resume() {}
    @Override
    public void hide() {
        assets.stopMusic();
    }

    @Override
    public void dispose() {
        stage.dispose();
        batch.dispose();
        assets.dispose();
    }
}
