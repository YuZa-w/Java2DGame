package io.github.epitale.screens.fight;

import java.util.List;

/**
 * genere des patterns de projectiles selon le boss
 * boss1 (Kevin) = intervalle 0.8s, boss2 (Ludovaik) = intervalle 0.4s
 */
public class ProjectilePattern {

    private String bossId;
    private BattleBox box;
    private float timer;
    private float spawnInterval;

    /**
     * cree le generateur de pattern
     * @param bossId id du boss
     * @param box battle box pour les limites
     */
    public ProjectilePattern(String bossId, BattleBox box) {
        this.bossId = bossId;
        this.box = box;
        this.timer = 0f;

        // Définir l'intervalle selon le boss
        if (bossId.equals("boss1")) {
            this.spawnInterval = 0.8f; // Kevin - 0.8s
        } else if (bossId.equals("boss2")) {
            this.spawnInterval = 0.4f; // Ludovaik - 0.4s
        } else {
            this.spawnInterval = 1.0f; // Par défaut
        }
    }

    /**
     * met a jour et genere les projectiles
     * @param delta temps ecoule
     * @param projectiles liste des projectiles actifs
     */
    public void update(float delta, List<Projectile> projectiles) {
        timer += delta;

        if (timer >= spawnInterval) {
            timer = 0f;
            spawnProjectiles(projectiles);
        }
    }

    /**
     * cree les projectiles selon le boss
     * @param projectiles liste ou ajouter les projectiles
     */
    private void spawnProjectiles(List<Projectile> projectiles) {
        if (bossId.equals("boss1")) {
            // Boss 1 (Kevin) : projectiles simples qui tombent
            float x = box.getX() + (float) (Math.random() * box.getWidth());
            float y = box.getY() + box.getHeight() + 20;
            projectiles.add(new Projectile(x, y, 8f, 0f, -150f));
        } else if (bossId.equals("boss2")) {
            // Boss 2 (Ludovaik) : plus rapide + parfois en diagonale
            float x = box.getX() + (float) (Math.random() * box.getWidth());
            float y = box.getY() + box.getHeight() + 20;
            float speedX = (Math.random() < 0.5) ? -50f : 50f;
            projectiles.add(new Projectile(x, y, 10f, speedX, -200f));
        }
    }
}
