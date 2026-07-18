package com.silentstrike.entities;

import com.badlogic.gdx.math.Vector2;
import com.silentstrike.ai.GuardState;
import com.silentstrike.ai.VisionCone;
import com.silentstrike.events.AlarmTriggeredEvent;
import com.silentstrike.events.EventBus;
import com.silentstrike.events.GuardDeathEvent;

import java.util.List;

public class Guard {

    public Vector2 position = new Vector2();
    public Vector2 facing = new Vector2(1, 0);
    public GuardState state = GuardState.PATROL;
    public String weaponId = "ak47";

    public float health = 100f;
    public float moveSpeed = 80f;
    public float chaseSpeed = 130f;

    public final VisionCone vision = new VisionCone();

    public List<Vector2> patrolPoints;
    private int currentWaypoint = 0;

    private Vector2 lastKnownPlayerPos;
    private float stateTimer = 0f;

    public Vector2 nearestAlarmConsole;

    private static final float SUSPICIOUS_CONFIRM_TIME = 2.0f;
    private static final float SEARCH_TIME = 8.0f;
    private static final float LOSE_SIGHT_CHASE_GRACE = 3.0f;

    public void update(float delta, Vector2 playerPos, boolean playerVisible) {
        stateTimer += delta;

        switch (state) {
            case PATROL:
                followPatrolRoute(delta);
                if (playerVisible) transitionTo(GuardState.SUSPICIOUS);
                break;

            case SUSPICIOUS:
                if (playerVisible) {
                    lastKnownPlayerPos = new Vector2(playerPos);
                    if (stateTimer >= SUSPICIOUS_CONFIRM_TIME) {
                        transitionTo(GuardState.ALERT);
                    }
                } else if (stateTimer >= SUSPICIOUS_CONFIRM_TIME) {
                    transitionTo(GuardState.PATROL);
                }
                break;

            case ALERT:
                lastKnownPlayerPos = new Vector2(playerPos);
                if (nearestAlarmConsole != null) {
                    transitionTo(GuardState.RUN_TO_ALARM);
                } else {
                    transitionTo(GuardState.CHASE);
                }
                break;

            case RUN_TO_ALARM:
                moveToward(nearestAlarmConsole, chaseSpeed, delta);
                if (position.dst(nearestAlarmConsole) < 10f) {
                    EventBus.get().publish(
                        new AlarmTriggeredEvent(
                            nearestAlarmConsole.x,
                            nearestAlarmConsole.y));
                    transitionTo(GuardState.SEARCHING);
                }
                break;

            case CHASE:
                if (playerVisible) {
                    lastKnownPlayerPos = new Vector2(playerPos);
                    moveToward(playerPos, chaseSpeed, delta);
                    stateTimer = 0f;
                } else if (stateTimer >= LOSE_SIGHT_CHASE_GRACE) {
                    transitionTo(GuardState.SEARCHING);
                } else if (lastKnownPlayerPos != null) {
                    moveToward(lastKnownPlayerPos, chaseSpeed, delta);
                }
                break;

            case SEARCHING:
                if (playerVisible) {
                    transitionTo(GuardState.CHASE);
                } else if (lastKnownPlayerPos != null
                        && position.dst(lastKnownPlayerPos) > 10f) {
                    moveToward(lastKnownPlayerPos, moveSpeed, delta);
                } else if (stateTimer >= SEARCH_TIME) {
                    transitionTo(GuardState.PATROL);
                }
                break;

            case COMBAT:
                if (playerVisible) lastKnownPlayerPos = new Vector2(playerPos);
                break;
        }
    }

    public void onGlobalAlarm(Vector2 alarmLocation) {
        if (state == GuardState.PATROL || state == GuardState.SUSPICIOUS) {
            lastKnownPlayerPos = alarmLocation;
            transitionTo(GuardState.SEARCHING);
        }
    }

    public void takeDamage(float amount) {
        health -= amount;
        if (health <= 0) die();
    }

    private void die() {
        EventBus.get().publish(new GuardDeathEvent(position.x, position.y, weaponId));
    }

    private void transitionTo(GuardState newState) {
        state = newState;
        stateTimer = 0f;
    }

    private void followPatrolRoute(float delta) {
        if (patrolPoints == null || patrolPoints.isEmpty()) return;
        Vector2 target = patrolPoints.get(currentWaypoint);
        moveToward(target, moveSpeed, delta);
        if (position.dst(target) < 6f) {
            currentWaypoint = (currentWaypoint + 1) % patrolPoints.size();
        }
    }

    private void moveToward(Vector2 target, float speed, float delta) {
        Vector2 dir = new Vector2(target).sub(position);
        if (dir.len() < 0.01f) return;
        dir.nor();
        facing.set(dir);
        position.mulAdd(dir, speed * delta);
    }
}