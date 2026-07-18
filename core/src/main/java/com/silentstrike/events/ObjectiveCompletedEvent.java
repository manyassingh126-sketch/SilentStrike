package com.silentstrike.events;

public class ObjectiveCompletedEvent {
    public final String objectiveId;

    public ObjectiveCompletedEvent(String objectiveId) {
        this.objectiveId = objectiveId;
    }
}