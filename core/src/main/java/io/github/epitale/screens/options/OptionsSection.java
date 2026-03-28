package io.github.epitale.screens.options;

import com.badlogic.gdx.scenes.scene2d.ui.Table;

/**
 * contrat commun pour toutes les sections de l'ecran options
 * chaque section sait se construire dans une table et liberer ses ressources
 */
public interface OptionsSection {

    /**
     * construit et ajoute les elements UI dans la table parente
     * @param parentTable table ou ajouter les elements
     */
    void build(Table parentTable);

    /**
     * libere les ressources crees par cette section (textures, fonts, etc.)
     * implementation par defaut vide pour les sections sans ressources a disposer
     */
    default void dispose() {}
}
