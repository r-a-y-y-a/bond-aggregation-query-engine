package com.boaproblem.io;

import com.boaproblem.model.TradeEvent;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public final class EventCsvReader {

    private EventCsvReader() {}

    public static List<TradeEvent> read(Path path) throws IOException {
        List<TradeEvent> events = new ArrayList<>();
        List<String> lines = Files.readAllLines(path);
        for (int i = 1; i < lines.size(); i++) {
            String line = lines.get(i).trim();
            if (line.isEmpty()) continue;
            String[] cols = line.split(",", -1);
            Long eventId      = Long.parseLong(cols[0].trim());
            String deskName   = cols[1].trim();
            String traderId   = cols[2].trim();
            String bondId     = cols[3].trim();
            String buySell    = cols[4].trim();
            long quantity     = Long.parseLong(cols[5].trim());
            double cleanPrice = Double.parseDouble(cols[6].trim());
            events.add(new TradeEvent(eventId, deskName, traderId, bondId, buySell, quantity, cleanPrice));
        }
        return events;
    }
}
