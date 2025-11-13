package io.github.epitale.screens.options;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import io.github.epitale.Main;

public class NouvellePartieEcran implements Screen {

    private final Main game;
    private Stage stage;
    private BitmapFont font;
    private Texture backgroundTexture;
    private OrthographicCamera camera;


    public NouvellePartieEcran(Main game) {
        this.game = game;
    }

    @Override
    public void show() {
        stage = new Stage(new ScreenViewport());
        Gdx.input.setInputProcessor(stage);

        font = new BitmapFont();
        font.getData().setScale(2);
        font.getRegion().getTexture().setFilter(Texture.TextureFilter.Linear, Texture.TextureFilter.Linear);

        // Charger la map
        backgroundTexture = new Texture(Gdx.files.internal("images/Spawn.png"));

        float screenWidth = Gdx.graphics.getWidth();
        float screenHeight = Gdx.graphics.getHeight();
        float mapWidth = backgroundTexture.getWidth();
        float mapHeight = backgroundTexture.getHeight();

        float scale = Math.max(screenWidth / mapWidth, screenHeight / mapHeight);

        camera = new OrthographicCamera();
        camera.setToOrtho(false, screenWidth / scale, screenHeight / scale);
        camera.position.set(mapWidth / 2f, mapHeight / 2f, 0);
        camera.update();

        createUI();
    }

    private void createUI() {
        Table table = new Table();
        table.setFillParent(true);
        stage.addActor(table);

        Label.LabelStyle labelStyle = new Label.LabelStyle(font, Color.WHITE);
        Label title = new Label("TUTO", labelStyle);

        TextButton.TextButtonStyle buttonStyle = new TextButton.TextButtonStyle();
        buttonStyle.font = font;
        buttonStyle.fontColor = Color.WHITE;
        buttonStyle.overFontColor = Color.YELLOW;

        TextButton startButton = new TextButton("Commencer l'aventure", buttonStyle);
        TextButton backButton = new TextButton("<- Retour", buttonStyle);

        table.add(title).padBottom(80);
        table.row();
        table.add(startButton).width(400).height(80).padBottom(40);
        table.row();
        table.add(backButton).width(300).height(60);
    }

    @Override
    public void render(float delta) {
        // Nettoyer l'écran
        Gdx.gl.glClearColor(0.1f, 0.1f, 0.1f, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        // Mise à jour de la caméra
        camera.update();
        game.batch.setProjectionMatrix(camera.combined);

        // Dessin de la map à sa taille originale
        game.batch.begin();
        game.batch.draw(backgroundTexture, 0, 0);
        game.batch.end();

        // Dessin de l’UI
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
        backgroundTexture.dispose();
    }
}
