package com.silentstrike.ui;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Vector2;
import com.silentstrike.entities.Guard;
import com.silentstrike.entities.Player;
import com.silentstrike.missions.MissionManager;
import com.silentstrike.missions.Objective;

import java.util.List;

public class TacMapOverlay {

    public boolean visible = false;
    private final ShapeRenderer shapeRenderer = new ShapeRenderer();

    // position and size of map panel on screen
    private final float panelX = 20f;
    private final float panelY = 20f;
    private final float panelWidth = 200f;
    private final float panelHeight = 200f;
    private final float mapScale = 0.12f;

    public void toggle() {
        visible = !visible;
    }

    public void render(Player player, List<Guard> guards,
                       MissionManager missions, Vector2 worldSize) {

        if (!visible) return;

        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);

        // panel background — dark grey
        shapeRenderer.setColor(0.1f, 0.1f, 0.1f, 0.85f);
        shapeRenderer.rect(panelX, panelY, panelWidth, panelHeight);

        // player marker — green dot
        shapeRenderer.setColor(Color.GREEN);
        Vector2 playerMap = worldToMap(player.position);
        shapeRenderer.circle(playerMap.x, playerMap.y, 5f);

        // guard markers — red dots
        shapeRenderer.setColor(Color.RED);
        for (Guard g : guards) {
            Vector2 guardMap = worldToMap(g.position);
            shapeRenderer.circle(guardMap.x, guardMap.y, 4f);
        }

        // objective markers — yellow = incomplete, grey = complete
        for (Objective o : missions.objectives) {
            if (o.completed) {
                shapeRenderer.setColor(Color.GRAY);
            } else {
                shapeRenderer.setColor(Color.YELLOW);
            }
            Vector2 objMap = worldToMap(o.mapPosition);
            shapeRenderer.rect(objMap.x - 4f, objMap.y - 4f, 8f, 8f);
        }

        shapeRenderer.end();
    }

    private Vector2 worldToMap(Vector2 worldPos) {
        return new Vector2(
            panelX + worldPos.x * mapScale,
            panelY + worldPos.y * mapScale
        );
    }

    public void dispose() {
        shapeRenderer.dispose();
    }
}