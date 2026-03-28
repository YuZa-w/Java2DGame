package io.github.epitale.screens.fight;

import com.badlogic.gdx.math.MathUtils;
import java.util.List;

/**
 * genere des patterns de projectiles selon la config du boss
 */
public class ProjectilePattern {

    private final BossConfig config;
    private final BattleBox box;
    private float timer;

    /**
     * cree le generateur de pattern
     * @param bossId id du boss
     * @param box    battle box pour les limites
     */
    public ProjectilePattern(String bossId, BattleBox box) {
        this.config = BossConfig.forId(bossId);
        this.box    = box;
        this.timer  = 0f;
    }

    /**
     * met a jour et genere les projectiles
     * @param delta       temps ecoule
     * @param projectiles liste des projectiles actifs
     */
    public void update(float delta, List<Projectile> projectiles) {
        timer += delta;
        if (timer >= config.spawnInterval) {
            timer = 0f;
            spawnProjectiles(projectiles);
        }
    }

    /**
     * cree un projectile selon les parametres du boss courant
     */
    private void spawnProjectiles(List<Projectile> projectiles) {
        float x = box.getX() + MathUtils.random(box.getWidth());
        float y = box.getY() + box.getHeight() + 20f;
        float speedX = config.projectileSpeedXMax > 0f
            ? (MathUtils.randomBoolean() ? -config.projectileSpeedXMax : config.projectileSpeedXMax)
            : 0f;
        projectiles.add(new Projectile(x, y, config.projectileRadius, speedX, config.projectileSpeedY));
    }
}
