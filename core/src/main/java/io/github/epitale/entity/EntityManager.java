package io.github.epitale.entity;

import io.github.epitale.core.IRenderer;
import io.github.epitale.utils.GameMathUtils;
import java.util.ArrayList;
import java.util.List;

/**
 * Gère toutes les entités de la map
 */
public class EntityManager {

    private List<Entity> entities;
    private Player player;

    public EntityManager(Player player) {
        this.entities = new ArrayList<>();
        this.player = player;
    }

    /**
     * Ajoute une entité
     * @param entity l'entité à ajouter
     */
    public void addEntity(Entity entity) {
        entities.add(entity);
    }

    /**
     * Met à jour toutes les entités
     * @param delta le temps écoulé
     */
    public void update(float delta) {
        for (Entity entity : entities) {
            entity.update(delta);
        }
    }

    /**
     * Affiche toutes les entités
     * @param renderer le renderer
     */
    public void render(IRenderer renderer) {
        for (Entity entity : entities) {
            entity.render(renderer);
        }
    }

    /**
     * Trouve l'entité interactable la plus proche dans le rayon d'interaction
     * @return l'entité la plus proche, ou null si aucune dans le rayon
     */
    public Interactable getNearestInteractable() {
        Interactable nearest = null;
        float minDistance = Float.MAX_VALUE;

        for (Entity entity : entities) {
            if (entity instanceof Interactable) {
                Interactable interactable = (Interactable) entity;
                if (interactable.isInRange(player.getX(), player.getY())) {
                    float distance = GameMathUtils.distance(player.getX(), player.getY(), entity.getX(), entity.getY());
                    if (distance < minDistance) {
                        minDistance = distance;
                        nearest = interactable;
                    }
                }
            }
        }
        return nearest;
    }

    public void clear() {
        entities.clear();
    }
}
