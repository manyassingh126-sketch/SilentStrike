package com.silentstrike.events;

public class AlarmTriggeredEvent {
    public final float x , y ;
    public AlarmTriggeredEvent(float x, float y) {
        this.x = x;
        this.y = y;
    }
}
