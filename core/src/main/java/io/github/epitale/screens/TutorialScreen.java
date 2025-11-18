package io.github.epitale.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import io.github.epitale.GameState;
import io.github.epitale.Main;
import io.github.epitale.core.BaseScreen;
import io.github.epitale.core.IRenderer;
import io.github.epitale.screens.options.NouvellePartieEcran;
import io.github.epitale.utils.GameStateManager;

/**
 * Écran du tutoriel
 */
public class TutorialScreen extends BaseScreen {

    private final Main game;
    private Stage stage;
    private Label dialogueLabel;
    private String fullText;
    private int currentIndex = 0;
    private float timer = 0f;
    private Texture background;
    private Texture character;
    private BitmapFont font;
    private OrthographicCamera camera;

    public TutorialScreen(Main game, IRenderer renderer) {
        super(renderer);
        this.game = game;
    }

    @Override
    public void onEnter() {
        super.onEnter();

        stage = new Stage(new ScreenViewport());
        Gdx.input.setInputProcessor(stage);

        background = new Texture(Gdx.files.internal("images/Spawn.png"));
        character = new Texture(Gdx.files.internal("images/dasel.png"));

        font = new BitmapFont();
        font.getData().setScale(2f);

        fullText = "Je… je viens de voir Valentine se faire attraper. ...";
        camera = new OrthographicCamera();
        camera.setToOrtho(false, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());

        Label.LabelStyle style = new Label.LabelStyle(font, null);
        dialogueLabel = new Label("", style);

        Table table = new Table();
        table.setFillParent(true);
        table.bottom().padBottom(30);
        table.add(dialogueLabel).width(800);
        stage.addActor(table);
    }

    @Override
    public void update(float deltaTime) {
        final float charSpeed = 0.05f;

        timer += deltaTime;
        if (timer >= charSpeed && currentIndex < fullText.length()) {
            currentIndex++;
            dialogueLabel.setText(fullText.substring(0, currentIndex));
            timer = 0f;
        }

        if (currentIndex >= fullText.length() && Gdx.input.justTouched()) {
            GameStateManager.getInstance(game).setState(GameState.NOUVELLE_PARTIE);
        }

        stage.act(deltaTime);
    }

    @Override
    public void render() {
        renderer.clear(0, 0, 0, 1);

        camera.update();

        renderer.begin();
        renderer.draw(background, 0, 0,
            Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        renderer.draw(character, 50, 100,
            character.getWidth() * 2f, character.getHeight() * 2f);
        renderer.end();

        stage.draw();
    }

    @Override
    public void resize(int width, int height) {
        stage.getViewport().update(width, height, true);
        camera.setToOrtho(false, width, height);
    }

    @Override
    public void cleanup() {
        if (stage != null) stage.dispose();
        if (font != null) font.dispose();
        if (background != null) background.dispose();
        if (character != null) character.dispose();
    }
}
