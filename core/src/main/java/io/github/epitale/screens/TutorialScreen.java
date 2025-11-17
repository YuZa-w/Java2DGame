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

public class TutorialScreen implements Screen {

    private final Main game;
    private Stage stage;
    private Label dialogueLabel;
    private String fullText;
    private int currentIndex;
    private float timer = 0f;
    private final float charSpeed = 0.05f;
    private Texture character;
    private final BitmapFont font = new BitmapFont();
    private Texture background;
    private OrthographicCamera camera;

    public TutorialScreen(Main game) {
        this.game = game;
    }

    @Override
    public void show() {
        stage = new Stage(new ScreenViewport());
        Gdx.input.setInputProcessor(stage);

        background = new Texture(Gdx.files.internal("images/spawnflou.png"));
        character = new Texture(Gdx.files.internal("images/dasel.png"));

        float screenWidth = Gdx.graphics.getWidth();
        float screenHeight = Gdx.graphics.getHeight();
        float mapWidth = background.getWidth();
        float mapHeight = background.getHeight();

        float scaleX = screenWidth / mapWidth;
        float scaleY = screenHeight / mapHeight;
        float zoom = Math.max(scaleX, scaleY);

        camera = new OrthographicCamera();
        camera.setToOrtho(false, screenWidth / zoom, screenHeight / zoom);
        camera.position.set(mapWidth / 2f, mapHeight / 2f, 0);
        camera.update();


        font.getData().setScale(2);
        fullText = "Je… je viens de voir Valentine se faire attraper. Ça s’est passé tellement vite… J’ai rien pu faire. On était juste en train de parler, et d’un coup, l’ombre derrière elle s’est mise à bouger. Il l’a tirée vers lui, et avant que je comprenne ce qui se passait, il l’emmenait déjà vers le sous-sol. Aide-moi… je t’en supplie.";

        Label.LabelStyle style = new Label.LabelStyle(font, null);
        dialogueLabel = new Label("", style);


        Table table = new Table();
        table.setFillParent(true);
        table.bottom().pad(30);
        table.add(dialogueLabel).width(800);
        stage.addActor(table);
    }

    @Override
    public void render(float delta) {

        camera.update();
        game.batch.setProjectionMatrix(camera.combined);

        Gdx.gl.glClearColor(0f, 0f, 0f, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        game.batch.begin();

        game.batch.draw(background, 0, 0, background.getWidth(), background.getHeight());

        game.batch.draw(character,
            50,                      // X
            100,                     // Y
            character.getWidth() * 2f,
            character.getHeight() * 2f
        );
        game.batch.end();

        timer += delta;
        if (timer >= charSpeed && currentIndex < fullText.length()) {
            currentIndex++;
            dialogueLabel.setText(fullText.substring(0, currentIndex));
            timer = 0f;
        }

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
        background.dispose();
        character.dispose();
        font.dispose();
    }
}
