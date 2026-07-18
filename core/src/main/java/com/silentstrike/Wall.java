package com.silentstrike;

import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;

public class Wall {
    public final Rectangle bounds;

    public Wall(float x, float y, float width, float height) {
        this.bounds = new Rectangle(x, y, width, height);
    }

    /**
     * Check if a line segment from point A to point B intersects this wall.
     * Used by vision cone occlusion check.
     */
    public boolean intersectsLine(Vector2 from, Vector2 to) {
        float x1 = from.x, y1 = from.y;
        float x2 = to.x,   y2 = to.y;
        float rx = bounds.x, ry = bounds.y;
        float rw = bounds.width, rh = bounds.height;

        // check all 4 edges of the rectangle
        return lineIntersects(x1, y1, x2, y2, rx,      ry,      rx + rw, ry) ||
               lineIntersects(x1, y1, x2, y2, rx + rw, ry,      rx + rw, ry + rh) ||
               lineIntersects(x1, y1, x2, y2, rx,      ry + rh, rx + rw, ry + rh) ||
               lineIntersects(x1, y1, x2, y2, rx,      ry,      rx,      ry + rh);
    }

    private boolean lineIntersects(float x1, float y1, float x2, float y2,
                                    float x3, float y3, float x4, float y4) {
        float denom = (x1 - x2) * (y3 - y4) - (y1 - y2) * (x3 - x4);
        if (Math.abs(denom) < 0.0001f) return false;

        float t = ((x1 - x3) * (y3 - y4) - (y1 - y3) * (x3 - x4)) / denom;
        float u = -((x1 - x2) * (y1 - y3) - (y1 - y2) * (x1 - x3)) / denom;

        return t >= 0 && t <= 1 && u >= 0 && u <= 1;
    }
}