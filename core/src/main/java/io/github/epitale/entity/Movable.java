package io.github.epitale.entity;

public interface Movable {

    void move(float deltaTime);

    void setSpeed(float speed);

    float getSpeed();
}
