package com.silentstrike.events;

public class GuardDeathEvent {
    public final float x, y;
    public final String droppedWeaponId;

    public GuardDeathEvent(float x, float y, String droppedWeaponId) {
        this.x = x;
        this.y = y;
        this.droppedWeaponId = droppedWeaponId;
    }
}