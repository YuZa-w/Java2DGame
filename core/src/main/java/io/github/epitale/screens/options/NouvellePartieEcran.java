package io.github.epitale.screens.options;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import io.github.epitale.Main;
import org.w3c.dom.Text;
import io.github.epitale.GameState;
import io.github.epitale.utils.GameStateManager;

public class NouvellePartieEcran implements Screen {

    private final Main game;
    private Stage stage;
    private BitmapFont font;
    private Texture backgroundTexture;

    /**
     * Écran de création de nouvelle partie
     *
     * @param game
     */
    public NouvellePartieEcran(Main game) {//en gros on dit qu on va passer le jeu dans l ecran
        this.game = game;
    }

    /**
     * Appeler quand on arrive sur cet écran
     * On crée l'interface avec les boutons
     */
    @Override
    public void show() {
        stage = new Stage(new ScreenViewport());
        Gdx.input.setInputProcessor(stage);

        font = new BitmapFont();
        font.getData().setScale(2f);
        font.getRegion().getTexture().setFilter(Texture.TextureFilter.Linear, Texture.TextureFilter.Linear);

        backgroundTexture = new Texture(Gdx.files.internal("images/Spawn.png"));

        createUI();
    }

    /**
     * Crée l'interface : titre + 2 boutons
     */
    private void createUI() {
        Table table = new Table();
        table.setFillParent(true);
        stage.addActor(table);

        Label.LabelStyle labelStyle = new Label.LabelStyle(font, Color.WHITE);
        Label title = new Label("Nouvelle Partie", labelStyle);

        TextButton.TextButtonStyle buttonStyle = new TextButton.TextButtonStyle();
        buttonStyle.font = font;
        buttonStyle.fontColor = Color.WHITE;
        buttonStyle.overFontColor = Color.RED;

        TextButton startButton = new TextButton("Commencer l'aventure", buttonStyle);
        startButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                GameStateManager.getInstance(game).setState(GameState.EXPLORATION);
                dispose();
            }
        });

        TextButton backButton = new TextButton("RETOUR", buttonStyle);
        backButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                GameStateManager.getInstance(game).setState(GameState.MENU);
                dispose();
            }
        });


        table.add(title).padBottom(80);
        table.row();
        table.add(backButton).width(300).height(60);
    }

    @Override
    public void render(float delta) {
        Gdx.gl.glClearColor(0, 0, 0, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        game.batch.begin();
        DrawUtils.drawFullScreen(game.batch, backgroundTexture);
        game.batch.end();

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

