package com.silentstrike.items;

import com.badlogic.gdx.math.Vector2;
import com.silentstrike.entities.Player;

public class MedkitPickup extends Pickup {

    public MedkitPickup(Vector2 position) {
        super(position);
    }

    @Override
    public void onCollect(Player player) {
        if (player.inventory.medkitCount < player.inventory.maxMedkits) {
            player.inventory.medkitCount++;
            collected = true;
        }
    }
}