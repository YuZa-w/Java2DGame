package io.github.epitale.screens.exploration;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import io.github.epitale.entity.Enemy;
import io.github.epitale.entity.NPC;
import io.github.epitale.maps.MapEnum;
import io.github.epitale.screens.fight.BossConfig;
import io.github.epitale.utils.DialogueIds;
import io.github.epitale.utils.GameStateManager;

import java.util.List;

/**
 * charge les entites (ennemis et PNJ) pour une map donnee
 * separee de ExplorationScreen pour isoler la logique de chargement
 */
public final class EntityLoader {

    private EntityLoader() {}

    /**
     * charge les entites correspondant a la map et les ajoute dans les listes fournies.
     * les textures creees sont ajoutees dans managedTextures pour pouvoir etre disposees ensuite.
     *
     * @param map             map dont on veut charger les entites
     * @param enemies         liste cible pour les ennemis
     * @param npcs            liste cible pour les PNJ
     * @param managedTextures liste de textures a remplir pour gestion du cycle de vie
     */
    public static void load(MapEnum map,
                            List<Enemy> enemies,
                            List<NPC> npcs,
                            List<Texture> managedTextures) {
        try {
            switch (map) {
                case SPAWN:
                    loadSpawn(npcs, managedTextures);
                    break;
                case UNDERGROUND:
                    loadUnderground(enemies, managedTextures);
                    break;
                case VILLAGE:
                    loadVillage(npcs, managedTextures);
                    break;
                case HOUSE1:
                    loadHouse1(npcs, managedTextures);
                    break;
                case HOUSE2:
                    loadHouse2(npcs, managedTextures);
                    break;
                case BOSS_FIGHT:
                    loadBossFight(enemies, managedTextures);
                    break;
                default:
                    break;
            }
        } catch (Exception e) {
            Gdx.app.error("EntityLoader", "Erreur chargement entites pour map " + map + " : " + e.getMessage());
        }
    }

    private static void loadSpawn(List<NPC> npcs, List<Texture> textures) {
        Texture t = new Texture("images/dasel/dasel de devant qui bouge pas.png");
        textures.add(t);
        npcs.add(new NPC(800, 535, t, DialogueIds.MEET_DASEL, 1.4f));
    }

    private static void loadUnderground(List<Enemy> enemies, List<Texture> textures) {
        if (!GameStateManager.getInstance().isBossDefeated(BossConfig.BOSS_ID_1)) {
            Texture t = new Texture("entities/boss1_face.png");
            textures.add(t);
            enemies.add(new Enemy(878, 404, t, 50, BossConfig.BOSS_ID_1, 0.5f));
        }
    }

    private static void loadVillage(List<NPC> npcs, List<Texture> textures) {
        Texture t = new Texture("images/npc/guy.png");
        textures.add(t);
        npcs.add(new NPC(800, 450, t, DialogueIds.NPC_VILLAGE, 0.15f));
    }

    private static void loadHouse1(List<NPC> npcs, List<Texture> textures) {
        Texture t = new Texture("images/npc/cat.png");
        textures.add(t);
        npcs.add(new NPC(613, 156, t, DialogueIds.NPC_HOUSE1, 0.08f));
    }

    private static void loadHouse2(List<NPC> npcs, List<Texture> textures) {
        Texture t = new Texture("images/npc/fantom.png");
        textures.add(t);
        npcs.add(new NPC(665, 190, t, DialogueIds.NPC_HOUSE2, 0.08f));
    }

    private static void loadBossFight(List<Enemy> enemies, List<Texture> textures) {
        if (!GameStateManager.getInstance().isBossDefeated(BossConfig.BOSS_ID_2)) {
            Texture t = new Texture("entities/boss2_face.png");
            textures.add(t);
            enemies.add(new Enemy(775, 500, t, 75, BossConfig.BOSS_ID_2, 0.6f));
        }
    }
}
