package io.github.epitale.screens.fight;

import io.github.epitale.entity.Enemy;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * logique du combat : projectiles, degats, timers, detection victoire/defaite
 * separee du rendu qui reste dans FightScreen
 */
public class CombatManager {

    private static final int    PLAYER_MAX_HP      = 100;
    private static final float  SURVIVAL_REQUIRED  = 5f;
    private static final int    SURVIVAL_DAMAGE    = 10;

    private final Enemy boss;
    private final BattleBox battleBox;
    private final PlayerHeart playerHeart;
    private final ProjectilePattern pattern;
    private final List<Projectile> projectiles = new ArrayList<>();

    private int   playerHp     = PLAYER_MAX_HP;
    private float survivalTimer = 0f;
    private boolean gameOver   = false;
    private boolean victory    = false;

    /**
     * initialise le gestionnaire de combat
     * @param boss  enemy a combattre
     * @param battleBox zone de jeu (pour limites et spawn des projectiles)
     */
    public CombatManager(Enemy boss, BattleBox battleBox) {
        this.boss = boss;
        this.battleBox = battleBox;

        float heartX = battleBox.getX() + battleBox.getWidth()  / 2f - 8f;
        float heartY = battleBox.getY() + battleBox.getHeight() / 2f - 8f;
        this.playerHeart = new PlayerHeart(heartX, heartY);
        this.pattern = new ProjectilePattern(boss.getBossId(), battleBox);
    }

    /**
     * met a jour la logique de combat pour la frame courante
     * @param delta temps ecoule
     */
    public void update(float delta) {
        if (gameOver || victory) return;

        playerHeart.update(delta, battleBox);
        pattern.update(delta, projectiles);

        survivalTimer += delta;
        if (survivalTimer >= SURVIVAL_REQUIRED) {
            boss.takeDamage(SURVIVAL_DAMAGE);
            survivalTimer = 0f;
        }

        int projectileDamage = BossConfig.forId(boss.getBossId()).damage;
        Iterator<Projectile> iter = projectiles.iterator();
        while (iter.hasNext()) {
            Projectile proj = iter.next();
            proj.update(delta);

            if (proj.collidesWith(playerHeart)) {
                playerHp = Math.max(0, playerHp - projectileDamage);
                survivalTimer = 0f;
                iter.remove();
                continue;
            }
            if (proj.getY() < battleBox.getY() - 50) {
                iter.remove();
            }
        }

        if (playerHp <= 0)            gameOver = true;
        if (boss.getCurrentHp() <= 0) victory  = true;
    }

    // --- etat ---

    public boolean isGameOver() { return gameOver; }
    public boolean isVictory()  { return victory;  }

    // --- donnees pour le rendu ---

    public int   getPlayerHp()      { return playerHp;       }
    public int   getPlayerMaxHp()   { return PLAYER_MAX_HP;  }
    public int   getBossHp()        { return boss.getCurrentHp(); }
    public int   getBossMaxHp()     { return boss.getMaxHp();     }
    public float getSurvivalTimer() { return survivalTimer;   }
    public float getSurvivalRequired() { return SURVIVAL_REQUIRED; }

    public PlayerHeart      getPlayerHeart() { return playerHeart; }
    public BattleBox        getBattleBox()   { return battleBox;   }
    public List<Projectile> getProjectiles() { return projectiles; }
}
