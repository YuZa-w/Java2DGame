package io.github.epitale.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import io.github.epitale.Main;
import io.github.epitale.core.BaseScreen;
import io.github.epitale.core.IRenderer;
import io.github.epitale.utils.DisplayConstants;
import io.github.epitale.utils.GameStateManager;

/**
 * ecran de fin de jeu affiche apres la defaite du dernier boss
 * attend quelques secondes puis retourne au menu principal
 */
public class EndScreen extends BaseScreen {

    private final Main game;
    private BitmapFont font;
    private BitmapFont smallFont;
    private final GlyphLayout layout = new GlyphLayout();
    private OrthographicCamera camera;
    private Viewport viewport;
    private float timer = 0f;
    private static final float DURATION = 5f;
    private boolean returned = false;

    private static final float VIRTUAL_WIDTH  = DisplayConstants.VIRTUAL_WIDTH;
    private static final float VIRTUAL_HEIGHT = DisplayConstants.VIRTUAL_HEIGHT;

    public EndScreen(Main game, IRenderer renderer) {
        super(renderer);
        this.game = game;
        disablePause();
    }

    @Override
    public void onEnter() {
        super.onEnter();
        camera = new OrthographicCamera();
        viewport = new FitViewport(VIRTUAL_WIDTH, VIRTUAL_HEIGHT, camera);
        camera.position.set(VIRTUAL_WIDTH / 2f, VIRTUAL_HEIGHT / 2f, 0);
        camera.update();

        font = new BitmapFont();
        font.getData().setScale(3f);
        smallFont = new BitmapFont();
        smallFont.getData().setScale(1.5f);
    }

    @Override
    protected void resumeInputProcessor() {}

    @Override
    public void update(float deltaTime) {
        if (returned) return;
        timer += deltaTime;
        if (timer >= DURATION) {
            returned = true;
            Gdx.app.postRunnable(() ->
                GameStateManager.getInstance().setState(io.github.epitale.GameState.MENU)
            );
        }
    }

    @Override
    public void render() {
        renderer.clear(0, 0, 0, 1);

        viewport.apply();
        renderer.setProjectionMatrix(camera.combined);
        renderer.begin();

        String title = "FIN";
        font.setColor(Color.GOLD);
        layout.setText(font, title);
        font.draw(renderer.getSpriteBatch(), title,
            (VIRTUAL_WIDTH - layout.width) / 2f,
            VIRTUAL_HEIGHT / 2f + 60f + layout.height);

        String sub = "Valentine est libre. Merci d'avoir joué.";
        smallFont.setColor(Color.WHITE);
        layout.setText(smallFont, sub);
        smallFont.draw(renderer.getSpriteBatch(), sub,
            (VIRTUAL_WIDTH - layout.width) / 2f,
            VIRTUAL_HEIGHT / 2f);

        float remaining = Math.max(0f, DURATION - timer);
        String hint = String.format("Retour au menu dans %.0fs...", remaining);
        smallFont.setColor(Color.GRAY);
        layout.setText(smallFont, hint);
        smallFont.draw(renderer.getSpriteBatch(), hint,
            (VIRTUAL_WIDTH - layout.width) / 2f,
            VIRTUAL_HEIGHT / 2f - 60f);

        renderer.end();
    }

    @Override
    public void resize(int width, int height) {
        if (viewport != null) {
            viewport.update(width, height, true);
            camera.update();
        }
    }

    @Override
    public void cleanup() {
        if (font != null)      { font.dispose();      font      = null; }
        if (smallFont != null) { smallFont.dispose(); smallFont = null; }
    }
}
