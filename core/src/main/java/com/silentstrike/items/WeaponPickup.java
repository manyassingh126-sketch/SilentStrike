package com.silentstrike.items;

import com.badlogic.gdx.math.Vector2;
import com.silentstrike.entities.Player;

public class WeaponPickup extends Pickup {
    public final String weaponId;
    public final int ammoIncluded;

    public WeaponPickup(Vector2 position, String weaponId, int ammoIncluded) {
        super(position);
        this.weaponId = weaponId;
        this.ammoIncluded = ammoIncluded;
    }

    @Override
    public void onCollect(Player player) {
        player.inventory.swapWeapon(weaponId, ammoIncluded);
        collected = true;
    }
}