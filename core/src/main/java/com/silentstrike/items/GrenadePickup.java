package com.silentstrike.items;
import com.silentstrike.entities.PlayerInventory;

import com.badlogic.gdx.math.Vector2;
import com.silentstrike.entities.Player;

public class GrenadePickup extends Pickup {

    public GrenadePickup(Vector2 position) {
        super(position);
    }

    @Override
    public void onCollect(Player player) {
        if (player.inventory.grenadeCount < PlayerInventory.MAX_GRENADES) {
            player.inventory.addGrenade();
            collected = true;
        }
    }
}