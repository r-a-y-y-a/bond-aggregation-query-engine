package com.boaproblem.history;

import com.boaproblem.portfolio.PortfolioTracker;

import java.util.LinkedHashMap;

public class StateHistory {

    private final LinkedHashMap<Long, PortfolioTracker> history = new LinkedHashMap<>();

    public void record(long eventId, PortfolioTracker tracker) {
        history.put(eventId, tracker);
    }

    public PortfolioTracker getStateAt(long eventId) {
        PortfolioTracker tracker = history.get(eventId);
        if (tracker == null) throw new IllegalArgumentException("Invalid event ID: " + eventId);
        return tracker;
    }
}
