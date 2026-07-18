package com.silentstrike.entities;

import com.badlogic.gdx.math.Vector2;

public class Player {
    public Vector2 position = new Vector2();
    public Vector2 facing = new Vector2(1, 0);
    public float health = 100f;
    public final float maxHealth = 100f;

    public boolean isCrouching = false;
    public float walkSpeed = 100f;
    public float runSpeed = 160f;
    public float crouchSpeed = 50f;

    public PlayerInventory inventory = new PlayerInventory();

    public void useMedkit() {
        if (inventory.medkitCount > 0 && health < maxHealth) {
            inventory.medkitCount--;
            health = Math.min(maxHealth, health + PlayerInventory.MEDKIT_HEAL_AMOUNT);
        }
    }

    public void throwGrenade() {
        inventory.useGrenade();
        // grenade projectile entity spawned by GameWorld
    }

    public void takeDamage(float amount) {
        health -= amount;
        if (health < 0) health = 0;
    }

    public boolean isAlive() {
        return health > 0;
    }
}