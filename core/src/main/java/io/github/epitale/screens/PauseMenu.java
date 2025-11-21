package io.github.epitale.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import io.github.epitale.GameState;
import io.github.epitale.Main;
import io.github.epitale.utils.GameStateManager;

/**
 * Menu pause
 */
public class PauseMenu {

    private Main game;
    private Stage stage;
    private BitmapFont font;
    private Table menuTable;
    private boolean visible;
    private Runnable onResume;
    private Runnable onOptionsRequest;

    public PauseMenu(Main game, Runnable onResume, Runnable onOptionsRequest) {
        this.game = game;
        this.onResume = onResume;
        this.onOptionsRequest = onOptionsRequest;
        this.visible = false;

        stage = new Stage(new ScreenViewport());

        font = new BitmapFont();
        font.getData().setScale(2f);
        font.getRegion().getTexture().setFilter(
            Texture.TextureFilter.Linear,
            Texture.TextureFilter.Linear
        );

        createUI();
    }

    private void createUI() {
        menuTable = new Table();
        menuTable.setFillParent(true);
        menuTable.setBackground(createBackground());

        TextButton.TextButtonStyle btnStyle = new TextButton.TextButtonStyle();
        btnStyle.font = font;
        btnStyle.fontColor = Color.WHITE;
        btnStyle.overFontColor = Color.YELLOW;

        TextButton.TextButtonStyle titleStyle = new TextButton.TextButtonStyle();
        titleStyle.font = font;
        titleStyle.fontColor = Color.YELLOW;

        TextButton pauseTitle = new TextButton("PAUSE", titleStyle);
        menuTable.add(pauseTitle).padBottom(50);
        menuTable.row();

        TextButton resumeBtn = new TextButton("Reprendre", btnStyle);
        resumeBtn.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                hide();
            }
        });
        menuTable.add(resumeBtn).width(300).height(60).padBottom(20);
        menuTable.row();

        TextButton optionsBtn = new TextButton("Options", btnStyle);
        optionsBtn.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                if (onOptionsRequest != null) {
                    hideWithoutCallback();
                    onOptionsRequest.run();
                }
            }
        });
        menuTable.add(optionsBtn).width(300).height(60).padBottom(20);
        menuTable.row();

        TextButton quitBtn = new TextButton("Menu Principal", btnStyle);
        quitBtn.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                GameStateManager.getInstance(game).setState(GameState.MENU);
            }
        });
        menuTable.add(quitBtn).width(300).height(60);

        menuTable.setVisible(false);
        stage.addActor(menuTable);
    }

    private TextureRegionDrawable createBackground() {
        Pixmap pixmap = new Pixmap(1, 1, Pixmap.Format.RGBA8888);
        pixmap.setColor(0, 0, 0, 0.7f);
        pixmap.fill();
        Texture texture = new Texture(pixmap);
        pixmap.dispose();
        return new TextureRegionDrawable(new TextureRegion(texture));
    }

    public void show() {
        visible = true;
        menuTable.setVisible(true);
        Gdx.input.setInputProcessor(stage);
    }

    public void hide() {
        visible = false;
        menuTable.setVisible(false);
        if (onResume != null) {
            onResume.run();
        }
    }

    public void hideWithoutCallback() {
        visible = false;
        menuTable.setVisible(false);
    }

    public void toggle() {
        if (visible) {
            hide();
        } else {
            show();
        }
    }

    public void update(float delta) {
        if (visible) {
            stage.act(delta);
        }
    }

    public void render() {
        if (visible) {
            stage.draw();
        }
    }

    public void resize(int width, int height) {
        stage.getViewport().update(width, height, true);
    }

    public boolean isVisible() {
        return visible;
    }

    public void dispose() {
        stage.dispose();
        font.dispose();
    }
}
