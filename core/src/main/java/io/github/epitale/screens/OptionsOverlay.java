package io.github.epitale.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.InputListener;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.ScrollPane;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import io.github.epitale.screens.options.AudioSection;
import io.github.epitale.screens.options.ControlsSection;
import io.github.epitale.screens.options.ResolutionSection;

/**
 * Overlay des options qui s'affiche par-dessus le jeu
 */
public class OptionsOverlay {

    private Stage stage;
    private BitmapFont font;
    private Table mainTable;
    private ControlsSection controlsSection;
    private AudioSection audioSection;
    private boolean visible;
    private Runnable onClose;

    public OptionsOverlay(Runnable onClose) {
        this.onClose = onClose;
        this.visible = false;

        stage = new Stage(new ScreenViewport());

        font = new BitmapFont();
        font.getData().setScale(1.8f);
        font.getRegion().getTexture().setFilter(
            Texture.TextureFilter.Linear,
            Texture.TextureFilter.Linear
        );

        createUI();
        setupInput();
    }

    private void createUI() {
        mainTable = new Table();
        mainTable.setFillParent(true);
        mainTable.setBackground(createBackground());

        Table contentTable = new Table();

        Label.LabelStyle titleStyle = new Label.LabelStyle(font, Color.YELLOW);
        Label titleLabel = new Label("OPTIONS", titleStyle);
        contentTable.add(titleLabel).padTop(20).padBottom(30);
        contentTable.row();

        Table sectionsTable = new Table();

        ResolutionSection resolutionSection = new ResolutionSection(font);
        audioSection = new AudioSection(font);
        controlsSection = new ControlsSection(font, stage);

        resolutionSection.build(sectionsTable);
        audioSection.build(sectionsTable);
        controlsSection.build(sectionsTable);

        ScrollPane scrollPane = new ScrollPane(sectionsTable);
        scrollPane.setFadeScrollBars(false);

        contentTable.add(scrollPane).expand().fill().pad(20);
        contentTable.row();

        addBackButton(contentTable);

        mainTable.add(contentTable).expand().fill();
        mainTable.setVisible(false);
        stage.addActor(mainTable);
    }

    private void setupInput() {
        stage.addListener(new InputListener() {
            @Override
            public boolean keyDown(InputEvent event, int keycode) {
                return controlsSection.handleKeyInput(keycode);
            }
        });
    }

    private void addBackButton(Table table) {
        TextButton.TextButtonStyle style = new TextButton.TextButtonStyle();
        style.font = font;
        style.fontColor = Color.WHITE;
        style.overFontColor = Color.RED;

        TextButton backBtn = new TextButton("RETOUR", style);
        backBtn.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                hide();
            }
        });

        table.add(backBtn).width(250).height(60).padBottom(30).padTop(20);
    }

    private TextureRegionDrawable createBackground() {
        Pixmap pixmap = new Pixmap(1, 1, Pixmap.Format.RGBA8888);
        pixmap.setColor(0, 0, 0, 0.85f);
        pixmap.fill();
        Texture texture = new Texture(pixmap);
        pixmap.dispose();
        return new TextureRegionDrawable(new TextureRegion(texture));
    }

    public void show() {
        visible = true;
        mainTable.setVisible(true);
        Gdx.input.setInputProcessor(stage);
    }

    public void hide() {
        visible = false;
        mainTable.setVisible(false);
        if (onClose != null) {
            onClose.run();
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
        if (audioSection != null) {
            audioSection.dispose();
        }
    }
}
