package com.silentstrike.weapons;

public abstract class Weapon {
    public final String id;
    public final String displayName;
    public final float damage;
    public final float noiseRadius;
    public final float fireRate;
    public final int clipSize;
    public int currentAmmo;
    public final int maxAmmo;
    public final boolean isHeavy;

    protected Weapon(String id, String displayName, float damage,
                     float noiseRadius, float fireRate,
                     int clipSize, int maxAmmo, boolean isHeavy) {
        this.id = id;
        this.displayName = displayName;
        this.damage = damage;
        this.noiseRadius = noiseRadius;
        this.fireRate = fireRate;
        this.clipSize = clipSize;
        this.currentAmmo = clipSize;
        this.maxAmmo = maxAmmo;
        this.isHeavy = isHeavy;
    }

    public boolean canFire() {
        return currentAmmo > 0;
    }

    public void fire() {
        if (canFire()) currentAmmo--;
    }

    public boolean needsReload() {
        return currentAmmo == 0;
    }
}