package com.silentstrike.missions;

import com.badlogic.gdx.math.Vector2;

public class Objective {
    public final String id;
    public final String description;
    public final Vector2 mapPosition;
    public boolean completed = false;

    public Objective(String id, String description, Vector2 mapPosition) {
        this.id = id;
        this.description = description;
        this.mapPosition = mapPosition;
    }
}