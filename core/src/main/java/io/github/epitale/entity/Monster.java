package io.github.epitale.entity;

import io.github.epitale.core.IRenderer;

public class Monster extends Entity {

    private float speed = 50;
    private float direction = 1;
    private float traveled = 0;
    private float patrolDistance = 100;

    public Monster(float x, float y) {
        super(x, y, 16, 16);
    }

    @Override
    public void update(float delta) {
        float lastX = x;
        float dx = direction * speed * delta;
        x += dx;
        bounds.setPosition(x, y);

        traveled += Math.abs(dx);
        if (traveled >= patrolDistance) {
            direction *= -1;
            traveled = 0;
        }
    }

    @Override
    public void render(IRenderer renderer) {
        renderer.drawRect(x, y, width, height);
    }
}
