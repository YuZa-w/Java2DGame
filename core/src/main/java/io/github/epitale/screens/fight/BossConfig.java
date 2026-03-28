package io.github.epitale.screens.fight;

/**
 * configuration centralisee pour chaque boss
 * regroupe id, nom, chemin de texture, intervalle de spawn, degats et parametres de projectiles
 */
public class BossConfig {

    public static final String BOSS_ID_1 = "felipe_encounter";
    public static final String BOSS_ID_2 = "boss_ludovick_intro";

    public final String name;
    public final String texturePath;
    public final float spawnInterval;
    public final int damage;
    public final float projectileRadius;
    public final float projectileSpeedY;
    /** vitesse horizontale maximale (0 = pas de mouvement horizontal) */
    public final float projectileSpeedXMax;

    private BossConfig(String name, String texturePath, float spawnInterval, int damage,
                       float projectileRadius, float projectileSpeedY, float projectileSpeedXMax) {
        this.name               = name;
        this.texturePath        = texturePath;
        this.spawnInterval      = spawnInterval;
        this.damage             = damage;
        this.projectileRadius   = projectileRadius;
        this.projectileSpeedY   = projectileSpeedY;
        this.projectileSpeedXMax = projectileSpeedXMax;
    }

    /**
     * retourne la config du boss correspondant a l'id donne
     * retourne une config par defaut si l'id est inconnu
     */
    public static BossConfig forId(String bossId) {
        if (BOSS_ID_1.equals(bossId)) {
            return new BossConfig("Felipe", "entities/felipe_encounter.png", 0.8f, 20,
                8f, -150f, 0f);
        } else if (BOSS_ID_2.equals(bossId)) {
            return new BossConfig("Ludovick", "entities/boss2.png", 0.4f, 50,
                10f, -200f, 50f);
        }
        return new BossConfig("Boss", "entities/" + bossId + ".png", 1.0f, 10,
            8f, -150f, 0f);
    }
}
