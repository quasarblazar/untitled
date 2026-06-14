package org.example;

public class DummyGame implements IGameLogic {

    private final Renderer renderer;
    private Mesh mesh;
    private GameItem[] gameItems;

    public DummyGame() {
        renderer = new Renderer();
    }

    @Override
    public void init(Window window) throws Exception {
        renderer.init(window);

        // Local model geometry centered at origin 0,0,0
        float[] positions = new float[]{
                -0.5f,  0.5f, 0.0f, // Top-left  (V0)
                -0.5f, -0.5f, 0.0f, // Bottom-left (V1)
                0.5f, -0.5f, 0.0f, // Bottom-right (V2)
                0.5f,  0.5f, 0.0f, // Top-right (V3)
        };

        float[] colours = new float[]{
                0.5f, 0.0f, 0.0f,
                0.0f, 0.5f, 0.0f,
                0.0f, 0.0f, 0.5f,
                0.0f, 0.5f, 0.5f,
        };

        int[] indices = new int[]{
                0, 1, 3,
                3, 1, 2
        };

        mesh = new Mesh(positions, colours, indices);

        // Wrap our structural mesh model inside an actual world item
        GameItem gameItem = new GameItem(mesh);

        // Push the item back 2 units on the negative Z axis so it sits neatly within view
        gameItem.setPosition(0.0f, 0.0f, -2.0f);

        // Populate the game rendering manifest list array
        gameItems = new GameItem[]{ gameItem };
    }

    @Override
    public void input(Window window) {}

    @Override
    public void update(float interval) {
        // Continuous rotation over time across all three dimensions!
        for (GameItem gameItem : gameItems) {
            float currentRotationX = gameItem.getRotation().x + 1.0f;
            float currentRotationY = gameItem.getRotation().y + 1.5f;
            float currentRotationZ = gameItem.getRotation().z + 0.5f;

            gameItem.setRotation(currentRotationX, currentRotationY, currentRotationZ);
        }
    }

    @Override
    public void render(Window window) {
        window.setClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        renderer.render(window, gameItems);
    }

    @Override
    public void cleanup() {
        renderer.cleanup();
        if (mesh != null) {
            mesh.cleanUp();
        }
    }
}