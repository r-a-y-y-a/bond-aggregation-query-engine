package com.boaproblem.query;

import com.boaproblem.history.StateHistory;
import com.boaproblem.portfolio.Portfolio;
import com.boaproblem.portfolio.PortfolioTracker;

import java.util.Scanner;

public class QueryEngine {

    private final PortfolioTracker tracker;
    private final StateHistory history;

    public QueryEngine(PortfolioTracker tracker, StateHistory history) {
        this.tracker = tracker;
        this.history = history;
    }

    public void run() {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Ready. Commands: show [at <t>] | showdesk <desk> [at <t>] | showtrader <trader> [at <t>] | showbond <bond> [at <t>] | exit");

            while (scanner.hasNextLine()) {
                String line = scanner.nextLine().trim();
                if (line.isEmpty()) continue;
                String[] parts = line.split("\\s+", 2);
                String cmd = parts[0].toLowerCase();
                String arg = parts.length > 1 ? parts[1] : "";

                switch (cmd) {
                    case "show"        -> PortfolioTableFormatter.print("Overall", resolve(cmd, arg));
                    case "showdesk"    -> PortfolioTableFormatter.print(param(arg), resolve(cmd, arg));
                    case "showtrader"  -> PortfolioTableFormatter.print(param(arg), resolve(cmd, arg));
                    case "showbond"    -> PortfolioTableFormatter.print(param(arg), resolve(cmd, arg));
                    case "exit"        -> { return; }
                    default            -> System.out.println("Unknown command: " + cmd);
                }
            }
        }
    }

    // Strips " at <t>" from the end of arg and returns the leading parameter.
    private String param(String arg) {
        int i = arg.toLowerCase().lastIndexOf(" at ");
        return (i >= 0 ? arg.substring(0, i) : arg).trim();
    }

    // Returns the PortfolioTracker to use — historical if "at <t>" is present, else current.
    private PortfolioTracker source(String arg) {
        int i = arg.toLowerCase().lastIndexOf(" at ");
        if (i < 0) return tracker;
        long t = Long.parseLong(arg.substring(i + 4).trim());
        return history.getStateAt(t);
    }

    private Portfolio resolve(String cmd, String arg) {
        String p = param(arg);
        PortfolioTracker src = source(arg);
        return switch (cmd) {
            case "show"       -> src.getOverall();
            case "showdesk"   -> src.getDeskPortfolio(p);
            case "showtrader" -> src.getTraderPortfolio(p);
            case "showbond"   -> src.getBondPortfolio(p);
            default           -> null;
        };
    }
}
