package io.github.epitale.screens.menu;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Table;

/**
 * Construit l'interface du menu principal
 * Place le logo, les 4 boutons, et gère leur taille/position
 */
public class MenuUI {

    private final Stage stage;
    private final MenuAssets assets;

    public MenuUI(Stage stage, MenuAssets assets) {
        this.stage = stage;
        this.assets = assets;
    }

    /**
     * Construit l'interface avec les boutons et leurs actions
     * @param onNewGame
     * @param onLoadGame
     * @param onOptions
     * @param onQuit
     */
    public void build(Runnable onNewGame, Runnable onLoadGame, Runnable onOptions, Runnable onQuit) {
        Table mainTable = new Table();
        mainTable.setFillParent(true);

        float screenWidth = Gdx.graphics.getWidth();
        float screenHeight = Gdx.graphics.getHeight();

        addLogo(mainTable, screenWidth, screenHeight);
        addNewGameButton(mainTable, screenWidth, screenHeight, onNewGame);
        addLoadGameButton(mainTable, screenWidth, screenHeight, onLoadGame);
        addOptionsButton(mainTable, screenWidth, screenHeight, onOptions);  // NOUVEAU
        addQuitButton(mainTable, screenWidth, screenHeight, onQuit);

        stage.addActor(mainTable);
    }

    private void addLogo(Table table, float screenWidth, float screenHeight) {
        Image logo = new Image(assets.getLogo());
        table.add(logo)
            .width(screenWidth * 0.5f)
            .height(screenHeight * 0.25f)
            .padTop(screenHeight * 0.05f)
            .padBottom(screenHeight * 0.08f);
        table.row();
    }

    private void addNewGameButton(Table table, float screenWidth, float screenHeight, Runnable action) {
        HoverButton button = new HoverButton(assets.getButtonNewGame(), action);
        table.add(button.getImage())
            .width(screenWidth * 0.3f)
            .height(screenHeight * 0.1f)
            .padBottom(screenHeight * 0.025f);
        table.row();
    }

    private void addLoadGameButton(Table table, float screenWidth, float screenHeight, Runnable action) {
        HoverButton button = new HoverButton(assets.getButtonLoadGame(), action);
        table.add(button.getImage())
            .width(screenWidth * 0.3f)
            .height(screenHeight * 0.1f)
            .padBottom(screenHeight * 0.025f);
        table.row();
    }

    private void addOptionsButton(Table table, float screenWidth, float screenHeight, Runnable action) {
        HoverButton button = new HoverButton(assets.getButtonOptions(), action);
        table.add(button.getImage())
            .width(screenWidth * 0.3f)
            .height(screenHeight * 0.1f)
            .padBottom(screenHeight * 0.025f);
        table.row();
    }

    private void addQuitButton(Table table, float screenWidth, float screenHeight, Runnable action) {
        HoverButton button = new HoverButton(assets.getButtonQuit(), action);
        table.add(button.getImage())
            .width(screenWidth * 0.3f)
            .height(screenHeight * 0.1f);
    }
}
