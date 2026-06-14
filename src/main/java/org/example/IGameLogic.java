package org.example;

public interface IGameLogic {
    void init(Window window) throws Exception; // Changed this line
    void input(Window window);
    void update(float interval);
    void render(Window window);
    void cleanup();
}