package com.silentstrike.missions;

import com.silentstrike.events.EventBus;
import com.silentstrike.events.ObjectiveCompletedEvent;

import java.util.ArrayList;
import java.util.List;

public class MissionManager {

    public final List<Objective> objectives = new ArrayList<>();
    public boolean extractionUnlocked = false;

    public void addObjective(Objective o) {
        objectives.add(o);
    }

    public void completeObjective(String id) {
        for (Objective o : objectives) {
            if (o.id.equals(id) && !o.completed) {
                o.completed = true;
                EventBus.get().publish(new ObjectiveCompletedEvent(id));
            }
        }
        checkExtractionUnlock();
    }

    private void checkExtractionUnlock() {
        extractionUnlocked = objectives.stream().allMatch(o -> o.completed);
    }

    public boolean tryExtract() {
        return extractionUnlocked;
    }

    public int completedCount() {
        return (int) objectives.stream().filter(o -> o.completed).count();
    }

    public int totalCount() {
        return objectives.size();
    }
}