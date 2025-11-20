package io.github.epitale.entity;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import io.github.epitale.core.IRenderer;

public class Player extends Entity {

    private float speed = 120;
    private float lastX, lastY;

    public Player(float x, float y) {
        super(x, y, 16, 16); // dimensions du joueur
    }

    @Override
    public void update(float delta) {
        lastX = x;
        lastY = y;

        if (Gdx.input.isKeyPressed(Input.Keys.UP)) y += speed * delta;
        if (Gdx.input.isKeyPressed(Input.Keys.DOWN)) y -= speed * delta;
        if (Gdx.input.isKeyPressed(Input.Keys.LEFT)) x -= speed * delta;
        if (Gdx.input.isKeyPressed(Input.Keys.RIGHT)) x += speed * delta;

        bounds.setPosition(x, y);
    }

    public void undoMovement() {
        super.undoMovement(lastX, lastY);
    }

    @Override
    public void render(IRenderer renderer) {
        renderer.drawRect(x, y, width, height);
    }
}
