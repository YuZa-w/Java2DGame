package io.github.epitale.entity;

public interface IMovable {

    void move(float deltaTime);

    void setSpeed(float speed);

    float getSpeed();
}
