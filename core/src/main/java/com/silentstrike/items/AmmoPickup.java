package com.silentstrike.items;

import com.badlogic.gdx.math.Vector2;
import com.silentstrike.entities.Player;

public class AmmoPickup extends Pickup {
    public final String weaponId;
    public final int amount;

    public AmmoPickup(Vector2 position, String weaponId, int amount) {
        super(position);
        this.weaponId = weaponId;
        this.amount = amount;
    }

    @Override
    public void onCollect(Player player) {
        player.inventory.addAmmo(weaponId, amount);
        collected = true;
    }
}