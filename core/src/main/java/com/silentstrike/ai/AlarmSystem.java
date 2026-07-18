package com.silentstrike.ai;

import com.badlogic.gdx.math.Vector2;
import com.silentstrike.entities.Guard;
import com.silentstrike.events.AlarmTriggeredEvent;
import com.silentstrike.events.EventBus;

import java.util.List;

public class AlarmSystem {

    private final List<Guard> allGuards;
    private float heightenedAlertTimer = 0f;
    public static final float ALERT_DURATION = 75f;

    public AlarmSystem(List<Guard> allGuards) {
        this.allGuards = allGuards;
        EventBus.get().subscribe(AlarmTriggeredEvent.class, this::onAlarmTriggered);
    }

    private void onAlarmTriggered(AlarmTriggeredEvent event) {
        Vector2 location = new Vector2(event.x, event.y);
        for (Guard g : allGuards) {
            g.onGlobalAlarm(location);
        }
        heightenedAlertTimer = ALERT_DURATION;
    }

    public void update(float delta) {
        if (heightenedAlertTimer > 0) {
            heightenedAlertTimer -= delta;
        }
    }

    public boolean isHeightenedAlert() {
        return heightenedAlertTimer > 0;
    }
}