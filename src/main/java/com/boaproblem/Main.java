package com.boaproblem;

import com.boaproblem.history.StateHistory;
import com.boaproblem.io.BondCsvReader;
import com.boaproblem.io.EventCsvReader;
import com.boaproblem.model.Bond;
import com.boaproblem.model.TradeEvent;
import com.boaproblem.portfolio.PortfolioTracker;
import com.boaproblem.query.QueryEngine;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Main {

    public static void main(String[] args) throws IOException {
        if (args.length < 2) {
            System.err.println("Usage: java Main <bonds.csv> <events.csv>");
            System.exit(1);
        }

        HashMap<String, Bond> bonds = BondCsvReader.read(Path.of(args[0]));
        List<TradeEvent> events = EventCsvReader.read(Path.of(args[1]));

        System.out.println("=== Bonds ===");
        bonds.values().forEach(System.out::println);

        System.out.println("\n=== Trade Events ===");
        events.forEach(System.out::println);

        StateHistory history = new StateHistory();
        List<TradeEvent> applied = new ArrayList<>();
        for (TradeEvent event : events) {
            Bond bond = bonds.get(event.bondId);
            if (bond == null) {
                System.err.println("Warning: No bond found for event " + event.eventId + " with bondId " + event.bondId);
                continue;
            }
            applied.add(event);
            PortfolioTracker snapshot = new PortfolioTracker();
            for (TradeEvent e : applied) snapshot.applyEvent(e, bonds.get(e.bondId));
            history.record(event.eventId, snapshot);
        }
        PortfolioTracker tracker = history.getStateAt(applied.get(applied.size() - 1).eventId);

        System.out.println("\n=== Final Portfolio ===");
        System.out.println(tracker);

        new QueryEngine(tracker, history).run();
    }
}
