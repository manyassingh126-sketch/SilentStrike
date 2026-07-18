package com.silentstrike.entities;

import com.silentstrike.weapons.*;

public class PlayerInventory {

    public Weapon lightWeapon = new SilencedPistol();
    public Weapon heavyWeapon = new AK47();
    public int grenadeCount = 2;
    public static final int MAX_GRENADES = 3;

    public int medkitCount = 1;
    public final int maxMedkits = 3;
    public static final float MEDKIT_HEAL_AMOUNT = 50f;

    // Knife is permanent - always carried, no count needed
    public final Knife knife = new Knife();

    public void addAmmo(String weaponId, int amount) {
        if (lightWeapon.id.equals(weaponId)) {
            lightWeapon.currentAmmo = Math.min(lightWeapon.maxAmmo,
                lightWeapon.currentAmmo + amount);
        } else if (heavyWeapon.id.equals(weaponId)) {
            heavyWeapon.currentAmmo = Math.min(heavyWeapon.maxAmmo,
                heavyWeapon.currentAmmo + amount);
        }
    }

    public void addGrenade() {
        if (grenadeCount < MAX_GRENADES) {
            grenadeCount++;
        }
    }

    public boolean useGrenade() {
        if (grenadeCount > 0) {
            grenadeCount--;
            return true;
        }
        return false;
    }

    public void swapWeapon(String weaponId, int ammoIncluded) {
        Weapon newWeapon = createWeapon(weaponId);
        if (newWeapon == null) return;
        newWeapon.currentAmmo = ammoIncluded;
        if (newWeapon.isHeavy) {
            heavyWeapon = newWeapon;
        } else {
            lightWeapon = newWeapon;
        }
    }

    public Weapon createWeapon(String id) {
        switch (id) {
            case "silenced_pistol": return new SilencedPistol();
            case "glock": return new Glock();
            case "desert_eagle": return new DesertEagle();
            case "ak47": return new AK47();
            case "m16": return new M16();
            case "dragunov": return new Dragunov();
            case "uzi": return new Uzi();
            case "minimi": return new Minimi();
            case "rpg": return new RPG();
            default: return null;
        }
    }
}