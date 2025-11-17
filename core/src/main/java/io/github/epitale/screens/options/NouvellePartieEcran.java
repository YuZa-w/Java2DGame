package io.github.epitale.screens.options;


import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import io.github.epitale.Main;
import org.w3c.dom.Text;
import io.github.epitale.GameState;
import io.github.epitale.utils.GameStateManager;

public class NouvellePartieEcran  implements Screen {
    private final Main game;//permet de changer d'écran
    private Stage stage;// gere l interface, il contient les boutons, labels et tout
    private BitmapFont font;//police d'écriture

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
    public void show(){
        stage = new Stage(new ScreenViewport());//on fait en sorte que la fenetre soit adapte a l ecran
        Gdx.input.setInputProcessor(stage);

        font = new BitmapFont();//on cree et utilise la police par default
        font.getData().setScale(2);
        font.getRegion().getTexture().setFilter(Texture.TextureFilter.Linear, Texture.TextureFilter.Linear);

        createUI();
    }

    /**
     * Crée l'interface : titre + 2 boutons
     */
    private void createUI() {
        Table table = new Table();
        table.setFillParent(true);
        stage.addActor(table);//fait en sorte que ca soit interactive

        Label.LabelStyle labelStyle = new Label.LabelStyle(font, Color.WHITE);
        Label title = new Label("TUTO", labelStyle);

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
        table.add(startButton).width(400).height(80).padBottom(40);
        table.row();
        table.add(backButton).width(300).height(60);
    }

    @Override
    public void render(float delta) {
        Gdx.gl.glClearColor(0.1f, 0.1f, 0.1f, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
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
    }
}
