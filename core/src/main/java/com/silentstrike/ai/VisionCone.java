package com.silentstrike.ai;

import com.badlogic.gdx.math.Vector2;

public class VisionCone {

    public float viewDistance = 220f;
    public float fieldOfViewDegrees = 90f;

    public boolean canSee(Vector2 guardPos, Vector2 guardFacing, Vector2 targetPos,
                           OcclusionCheck wallsBlockSight) {

        Vector2 toTarget = new Vector2(targetPos).sub(guardPos);
        float distance = toTarget.len();
        if (distance > viewDistance) return false;

        float angleBetween = guardFacing.angleDeg(toTarget);
        if (angleBetween > 180) angleBetween -= 360;
        if (Math.abs(angleBetween) > fieldOfViewDegrees / 2f) return false;

        return !wallsBlockSight.isBlocked(guardPos, targetPos);
    }

    public interface OcclusionCheck {
        boolean isBlocked(Vector2 from, Vector2 to);
    }
}