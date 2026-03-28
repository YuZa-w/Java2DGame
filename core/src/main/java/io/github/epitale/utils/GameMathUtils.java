package io.github.epitale.utils;

/**
 * utilitaires mathematiques partages entre les entites
 */
public final class GameMathUtils {

    private GameMathUtils() {}

    /**
     * calcule la distance euclidienne entre deux points
     */
    public static float distance(float x1, float y1, float x2, float y2) {
        float dx = x2 - x1;
        float dy = y2 - y1;
        return (float) Math.sqrt(dx * dx + dy * dy);
    }

    /**
     * normalise un vecteur de deplacement diagonal
     * evite la vitesse plus elevee en diagonale
     * @return tableau {dx, dy} normalise
     */
    public static float[] normalizeMovement(float dx, float dy) {
        if (dx != 0 && dy != 0) {
            float norm = (float) Math.sqrt(2);
            dx /= norm;
            dy /= norm;
        }
        return new float[]{dx, dy};
    }
}
