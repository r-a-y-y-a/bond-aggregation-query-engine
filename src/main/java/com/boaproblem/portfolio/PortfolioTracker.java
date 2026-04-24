package com.boaproblem.portfolio;

import com.boaproblem.model.Bond;
import com.boaproblem.model.TradeEvent;

import java.util.HashMap;

public class PortfolioTracker {

    private final Portfolio overall = new Portfolio();
    private final HashMap<String, Portfolio> traderPortfolios = new HashMap<>();
    private final HashMap<String, Portfolio> deskPortfolios = new HashMap<>();
    private final HashMap<String, Portfolio> bondPortfolios = new HashMap<>();

    public void applyEvent(TradeEvent event, Bond bond) {
        overall.applyEvent(event, bond);
        traderPortfolios.computeIfAbsent(event.traderId, k -> new Portfolio()).applyEvent(event, bond);
        deskPortfolios.computeIfAbsent(event.deskName, k -> new Portfolio()).applyEvent(event, bond);
        bondPortfolios.computeIfAbsent(event.bondId, k -> new Portfolio()).applyEvent(event, bond);
    }

    public Portfolio getOverall() { return overall; }
    public Portfolio getTraderPortfolio(String traderId) { return traderPortfolios.get(traderId); }
    public Portfolio getDeskPortfolio(String deskName) { return deskPortfolios.get(deskName); }
    public Portfolio getBondPortfolio(String bondId) { return bondPortfolios.get(bondId); }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Overall: ").append(overall).append("\n");
        traderPortfolios.forEach((k, v) -> sb.append("Trader ").append(k).append(": ").append(v).append("\n"));
        deskPortfolios.forEach((k, v) -> sb.append("Desk   ").append(k).append(": ").append(v).append("\n"));
        bondPortfolios.forEach((k, v) -> sb.append("Bond   ").append(k).append(": ").append(v).append("\n"));
        return sb.toString();
    }
}
