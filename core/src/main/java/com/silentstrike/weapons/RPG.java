package com.silentstrike.weapons;

public class RPG extends Weapon {
    public static final float BLAST_RADIUS = 150f;

    public RPG() {
        super("rpg", "RPG", 250f, 350f, 0.3f, 1, 3, true);
    }
}