package com.silentstrike.items;

import com.badlogic.gdx.math.Vector2;
import com.silentstrike.entities.Player;

public abstract class Pickup {
    public Vector2 position;
    public boolean collected = false;

    protected Pickup(Vector2 position) {
        this.position = position;
    }

    public abstract void onCollect(Player player);
}