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
     * @param onOptions action pour les options
     * @param onQuit action pour quitter
     */
    public void build(Runnable onNewGame, Runnable onOptions, Runnable onQuit) {
        buttons.clear(); // éviter duplication si resize

        Table mainTable = new Table();
        mainTable.setFillParent(true);

        float screenWidth = Gdx.graphics.getWidth();
        float screenHeight = Gdx.graphics.getHeight();

        addLogo(mainTable, screenWidth, screenHeight);
        addNewGameButton(mainTable, screenWidth, screenHeight, onNewGame);
        // Le bouton "Charger" est retire car la fonctionnalite n'est pas implementee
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
     * Helper pour ajouter un bouton a la table
     * @param table la table ou ajouter
     * @param texture la texture du bouton
     * @param screenWidth largeur de l ecran
     * @param screenHeight hauteur de l ecran
     * @param action ce qui se passe au clic
     * @param addRow true si on ajoute une nouvelle ligne apres le bouton
     */
    private void addButton(Table table, com.badlogic.gdx.graphics.Texture texture, float screenWidth, float screenHeight, Runnable action, boolean addRow) {
        HoverButton button = new HoverButton(texture, action);
        buttons.add(button);
        table.add(button.getImage())
            .width(screenWidth * 0.3f)
            .height(screenHeight * 0.1f)
            .padBottom(addRow ? screenHeight * 0.025f : 0f);
        if (addRow) table.row();
    }

    /**
     * Ajoute le bouton nouvelle partie
     * @param table la table où ajouter
     * @param screenWidth largeur de l'écran
     * @param screenHeight hauteur de l'écran
     * @param action ce qui se passe au clic
     */
    private void addNewGameButton(Table table, float screenWidth, float screenHeight, Runnable action) {
        addButton(table, assets.getButtonNewGame(), screenWidth, screenHeight, action, true);
    }

    /**
     * Ajoute le bouton options
     * @param table la table où ajouter
     * @param screenWidth largeur de l'écran
     * @param screenHeight hauteur de l'écran
     * @param action ce qui se passe au clic
     */
    private void addOptionsButton(Table table, float screenWidth, float screenHeight, Runnable action) {
        addButton(table, assets.getButtonOptions(), screenWidth, screenHeight, action, true);
    }

    /**
     * Ajoute le bouton quitter
     * @param table la table où ajouter
     * @param screenWidth largeur de l'écran
     * @param screenHeight hauteur de l'écran
     * @param action ce qui se passe au clic
     */
    private void addQuitButton(Table table, float screenWidth, float screenHeight, Runnable action) {
        addButton(table, assets.getButtonQuit(), screenWidth, screenHeight, action, false);
    }
}
