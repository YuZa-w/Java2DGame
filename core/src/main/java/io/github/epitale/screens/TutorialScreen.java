package io.github.epitale.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import io.github.epitale.Main;
import io.github.epitale.screens.options.NouvellePartieEcran;

public class TutorialScreen implements Screen {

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

    public TutorialScreen(Main game) {
        this.game = game;
    }

    @Override
    public void show() {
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
    public void render(float delta) {
        final float charSpeed = 0.05f;

        Gdx.gl.glClearColor(0, 0, 0, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        camera.update();
        game.batch.setProjectionMatrix(camera.combined);

        game.batch.begin();
        game.batch.draw(background, 0, 0, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        game.batch.draw(character, 50, 100, character.getWidth() * 2f, character.getHeight() * 2f);
        game.batch.end();

        timer += delta;
        if (timer >= charSpeed && currentIndex < fullText.length()) {
            currentIndex++;
            dialogueLabel.setText(fullText.substring(0, currentIndex));
            timer = 0f;
        }

        stage.act(delta);
        stage.draw();

        // À la fin du tutoriel → NouvellePartieEcran
        if (currentIndex >= fullText.length() && Gdx.input.justTouched()) {
            game.setScreen(new NouvellePartieEcran(game));
            dispose();
        }
    }

    @Override
    public void resize(int width, int height) {
        stage.getViewport().update(width, height, true);
        camera.setToOrtho(false, width, height);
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
        background.dispose();
        character.dispose();
    }
}
