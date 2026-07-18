package com.silentstrike;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Vector2;
import com.silentstrike.ai.GuardState;
import com.silentstrike.ai.VisionCone;
import com.silentstrike.entities.Guard;
import com.silentstrike.entities.Player;

import java.util.ArrayList;
import java.util.List;

public class GameScreen implements Screen {

    private final SilentStrike game;
    private final Player player;
    private final Guard guard;
    private final ShapeRenderer shapeRenderer;

    public GameScreen(SilentStrike game) {
        this.game = game;
        this.player = new Player();
        this.player.position.set(400, 300);

        // set up one guard with a patrol route
        this.guard = new Guard();
        this.guard.position.set(200, 200);
        List<Vector2> waypoints = new ArrayList<>();
        waypoints.add(new Vector2(200, 200));
        waypoints.add(new Vector2(500, 200));
        waypoints.add(new Vector2(500, 400));
        waypoints.add(new Vector2(200, 400));
        guard.patrolPoints = waypoints;

        this.shapeRenderer = new ShapeRenderer();
    }

    @Override
    public void render(float delta) {
        Gdx.gl.glClearColor(0.1f, 0.1f, 0.1f, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        handleInput(delta);
        updateGuard(delta);

        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);

        // draw guard — color changes by state
        if (guard.state == GuardState.PATROL) {
            shapeRenderer.setColor(1, 0, 0, 1); // red
        } else if (guard.state == GuardState.SUSPICIOUS) {
            shapeRenderer.setColor(1, 0.5f, 0, 1); // orange
        } else if (guard.state == GuardState.CHASE ||
                   guard.state == GuardState.ALERT) {
            shapeRenderer.setColor(1, 1, 0, 1); // yellow
        } else {
            shapeRenderer.setColor(0.8f, 0, 0.8f, 1); // purple = searching
        }
        shapeRenderer.circle(guard.position.x, guard.position.y, 16);

        // draw player — green
        shapeRenderer.setColor(0, 1, 0, 1);
        shapeRenderer.circle(player.position.x, player.position.y, 16);

        shapeRenderer.end();

        // draw vision cone outline
        shapeRenderer.begin(ShapeRenderer.ShapeType.Line);
        shapeRenderer.setColor(1, 1, 0, 0.5f);
        shapeRenderer.arc(
            guard.position.x,
            guard.position.y,
            guard.vision.viewDistance,
            guard.facing.angleDeg() - guard.vision.fieldOfViewDegrees / 2f,
            guard.vision.fieldOfViewDegrees,
            16
        );
        shapeRenderer.end();
    }

    private void updateGuard(float delta) {
        boolean playerVisible = guard.vision.canSee(
            guard.position,
            guard.facing,
            player.position,
            (from, to) -> false // no walls yet - vision always unblocked
        );
        guard.update(delta, player.position, playerVisible);
    }

    private void handleInput(float delta) {
        float speed = player.isCrouching ? player.crouchSpeed : player.walkSpeed;

        if (Gdx.input.isKeyPressed(Input.Keys.W) ||
            Gdx.input.isKeyPressed(Input.Keys.UP)) {
            player.position.y += speed * delta;
        }
        if (Gdx.input.isKeyPressed(Input.Keys.S) ||
            Gdx.input.isKeyPressed(Input.Keys.DOWN)) {
            player.position.y -= speed * delta;
        }
        if (Gdx.input.isKeyPressed(Input.Keys.A) ||
            Gdx.input.isKeyPressed(Input.Keys.LEFT)) {
            player.position.x -= speed * delta;
        }
        if (Gdx.input.isKeyPressed(Input.Keys.D) ||
            Gdx.input.isKeyPressed(Input.Keys.RIGHT)) {
            player.position.x += speed * delta;
        }

        if (Gdx.input.isKeyJustPressed(Input.Keys.C)) {
            player.isCrouching = !player.isCrouching;
        }
    }

    @Override public void show() {}
    @Override public void resize(int width, int height) {}
    @Override public void pause() {}
    @Override public void resume() {}
    @Override public void hide() {}

    @Override
    public void dispose() {
        shapeRenderer.dispose();
    }
}