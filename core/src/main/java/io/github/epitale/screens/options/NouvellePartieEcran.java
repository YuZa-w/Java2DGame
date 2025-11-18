package io.github.epitale.screens.options;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import io.github.epitale.GameState;
import io.github.epitale.Main;
import io.github.epitale.core.BaseScreen;
import io.github.epitale.core.IRenderer;
import io.github.epitale.utils.DrawUtils;
import io.github.epitale.utils.GameStateManager;

/**
 * Écran nouvelle partie
 */
public class NouvellePartieEcran extends BaseScreen {

    private final Main game;
    private Stage stage;
    private BitmapFont font;
    private Texture backgroundTexture;

    public NouvellePartieEcran(Main game, IRenderer renderer) {
        super(renderer);
        this.game = game;
    }

    @Override
    public void onEnter() {
        super.onEnter();

        stage = new Stage(new ScreenViewport());
        Gdx.input.setInputProcessor(stage);

        font = new BitmapFont();
        font.getData().setScale(2f);
        font.getRegion().getTexture().setFilter(
            Texture.TextureFilter.Linear,
            Texture.TextureFilter.Linear
        );

        backgroundTexture = new Texture(Gdx.files.internal("images/Spawn.png"));
        createUI();
    }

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
            }
        });

        TextButton backButton = new TextButton("RETOUR", buttonStyle);
        backButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                dispose();
                GameStateManager.getInstance(game).setState(GameState.MENU);
            }
        });

        table.add(title).padBottom(80);
        table.row();
        table.add(startButton).width(300).height(60).padBottom(20);
        table.row();
        table.add(backButton).width(300).height(60);
    }

    @Override
    public void update(float deltaTime) {
        stage.act(deltaTime);
    }

    @Override
    public void render() {
        renderer.clear(0, 0, 0, 1);

        renderer.begin();
        DrawUtils.drawFullScreen(game.batch, backgroundTexture);
        renderer.end();

        stage.draw();
    }

    @Override
    public void resize(int width, int height) {
        stage.getViewport().update(width, height, true);
    }

    @Override
    public void cleanup() {
        if (stage != null) stage.dispose();
        if (font != null) font.dispose();
        if (backgroundTexture != null) backgroundTexture.dispose();
    }
}
