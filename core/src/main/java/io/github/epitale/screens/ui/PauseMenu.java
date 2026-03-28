package io.github.epitale.screens.ui;

import com.badlogic.gdx.Gdx;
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
 * composant UI de pause
 * gere l affichage du menu pause avec options pour reprendre le jeu ou retourner au menu principal
 */
public class PauseMenu {

    private Stage stage;
    private BitmapFont font;
    private Table menuTable;
    private boolean visible;
    private Runnable onResume;
    private Texture backgroundTexture;

    /**
     * constructeur
     * @param game     instance principale du jeu
     * @param onResume action a executer quand le menu est ferme
     */
    public PauseMenu(Main game, Runnable onResume) {
        this.onResume = onResume;
        this.visible  = false;
        stage = new Stage(new ScreenViewport());
        font  = new BitmapFont();
        font.getData().setScale(2f);
        font.getRegion().getTexture().setFilter(Texture.TextureFilter.Linear, Texture.TextureFilter.Linear);
        createUI();
    }

    /**
     * cree l interface du menu pause avec titre et boutons
     */
    private void createUI() {
        menuTable = new Table();
        menuTable.setFillParent(true);
        menuTable.setBackground(createBackground());

        TextButton.TextButtonStyle btnStyle   = UiStyles.button(font);
        TextButton.TextButtonStyle titleStyle = UiStyles.title(font);

        TextButton pauseTitle = new TextButton("PAUSE", titleStyle);
        menuTable.add(pauseTitle).padBottom(50);
        menuTable.row();

        TextButton resumeBtn = new TextButton("Reprendre", btnStyle);
        resumeBtn.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) { hide(); }
        });
        menuTable.add(resumeBtn).width(300).height(60).padBottom(20);
        menuTable.row();

        TextButton quitBtn = new TextButton("Menu Principal", btnStyle);
        quitBtn.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                GameStateManager.getInstance().setState(GameState.MENU);
            }
        });
        menuTable.add(quitBtn).width(300).height(60);

        menuTable.setVisible(false);
        stage.addActor(menuTable);
    }

    /**
     * cree un fond semi-transparent pour le menu
     */
    private TextureRegionDrawable createBackground() {
        Pixmap pixmap = new Pixmap(1, 1, Pixmap.Format.RGBA8888);
        pixmap.setColor(0, 0, 0, 0.7f);
        pixmap.fill();
        backgroundTexture = new Texture(pixmap);
        pixmap.dispose();
        return new TextureRegionDrawable(new TextureRegion(backgroundTexture));
    }

    /** affiche le menu et active le stage */
    public void show() {
        visible = true;
        menuTable.setVisible(true);
        Gdx.input.setInputProcessor(stage);
    }

    /** masque le menu et execute l action onResume */
    public void hide() {
        visible = false;
        menuTable.setVisible(false);
        if (onResume != null) onResume.run();
    }

    /** bascule la visibilite du menu */
    public void toggle() {
        if (visible) hide();
        else show();
    }

    /** met a jour le menu si visible */
    public void update(float delta) {
        if (visible) stage.act(delta);
    }

    /** rend le menu si visible */
    public void render() {
        if (visible) stage.draw();
    }

    /** redimensionne le menu */
    public void resize(int width, int height) {
        stage.getViewport().update(width, height, true);
    }

    /** @return true si le menu est visible */
    public boolean isVisible() { return visible; }

    /** libere les ressources */
    public void dispose() {
        stage.dispose();
        font.dispose();
        if (backgroundTexture != null) backgroundTexture.dispose();
    }
}
