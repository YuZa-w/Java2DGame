package io.github.epitale.screens.menu;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Table;

import java.util.ArrayList;
import java.util.List;

/**
 * Construit l'interface du menu principal
 * Place le logo, les 4 boutons, et gère leur taille/position
 */
public class MenuUI {

    private final Stage stage;
    private final MenuAssets assets;

    // Liste des boutons pour la navigation au clavier
    private final List<HoverButton> buttons = new ArrayList<>();

    /**
     * Constructeur
     * @param stage le stage où on ajoute les éléments
     * @param assets les ressources du menu (textures)
     */
    public MenuUI(Stage stage, MenuAssets assets) {
        this.stage = stage;
        this.assets = assets;
    }

    /**
     * Construit l'interface avec les boutons et leurs actions
     * @param onNewGame action pour nouvelle partie
     * @param onLoadGame action pour charger
     * @param onOptions action pour les options
     * @param onQuit action pour quitter
     */
    public void build(Runnable onNewGame, Runnable onLoadGame, Runnable onOptions, Runnable onQuit) {
        buttons.clear(); // éviter duplication si resize

        Table mainTable = new Table();
        mainTable.setFillParent(true);

        float screenWidth = Gdx.graphics.getWidth();
        float screenHeight = Gdx.graphics.getHeight();

        addLogo(mainTable, screenWidth, screenHeight);
        addNewGameButton(mainTable, screenWidth, screenHeight, onNewGame);
        addLoadGameButton(mainTable, screenWidth, screenHeight, onLoadGame);
        addOptionsButton(mainTable, screenWidth, screenHeight, onOptions);
        addQuitButton(mainTable, screenWidth, screenHeight, onQuit);

        stage.addActor(mainTable);
    }

    /**
     * Retourne la liste des boutons
     * Utilisé pour la navigation au clavier
     * @return la liste de tous les boutons
     */
    public List<HoverButton> getButtons() {
        return buttons;
    }

    /**
     * Ajoute le logo en haut du menu
     * @param table la table où ajouter
     * @param screenWidth largeur de l'écran
     * @param screenHeight hauteur de l'écran
     */
    private void addLogo(Table table, float screenWidth, float screenHeight) {
        Image logo = new Image(assets.getLogo());

        table.add(logo)
            .width(screenWidth * 0.5f)
            .height(screenHeight * 0.25f)
            .padTop(screenHeight * 0.05f)
            .padBottom(screenHeight * 0.08f);

        table.row();
    }

    /**
     * Ajoute le bouton nouvelle partie
     * @param table la table où ajouter
     * @param screenWidth largeur de l'écran
     * @param screenHeight hauteur de l'écran
     * @param action ce qui se passe au clic
     */
    private void addNewGameButton(Table table, float screenWidth, float screenHeight, Runnable action) {
        HoverButton button = new HoverButton(assets.getButtonNewGame(), action);
        buttons.add(button);
        table.add(button.getImage())
            .width(screenWidth * 0.3f)
            .height(screenHeight * 0.1f)
            .padBottom(screenHeight * 0.025f);
        table.row();
    }

    /**
     * Ajoute le bouton charger partie
     * @param table la table où ajouter
     * @param screenWidth largeur de l'écran
     * @param screenHeight hauteur de l'écran
     * @param action ce qui se passe au clic
     */
    private void addLoadGameButton(Table table, float screenWidth, float screenHeight, Runnable action) {
        HoverButton button = new HoverButton(assets.getButtonLoadGame(), action);
        buttons.add(button);
        table.add(button.getImage())
            .width(screenWidth * 0.3f)
            .height(screenHeight * 0.1f)
            .padBottom(screenHeight * 0.025f);
        table.row();
    }

    /**
     * Ajoute le bouton options
     * @param table la table où ajouter
     * @param screenWidth largeur de l'écran
     * @param screenHeight hauteur de l'écran
     * @param action ce qui se passe au clic
     */
    private void addOptionsButton(Table table, float screenWidth, float screenHeight, Runnable action) {
        HoverButton button = new HoverButton(assets.getButtonOptions(), action);
        buttons.add(button);
        table.add(button.getImage())
            .width(screenWidth * 0.3f)
            .height(screenHeight * 0.1f)
            .padBottom(screenHeight * 0.025f);
        table.row();
    }

    /**
     * Ajoute le bouton quitter
     * @param table la table où ajouter
     * @param screenWidth largeur de l'écran
     * @param screenHeight hauteur de l'écran
     * @param action ce qui se passe au clic
     */
    private void addQuitButton(Table table, float screenWidth, float screenHeight, Runnable action) {
        HoverButton button = new HoverButton(assets.getButtonQuit(), action);
        buttons.add(button);
        table.add(button.getImage())
            .width(screenWidth * 0.3f)
            .height(screenHeight * 0.1f);
    }
}
