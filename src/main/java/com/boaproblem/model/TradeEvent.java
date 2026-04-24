package com.boaproblem.model;

public class TradeEvent {
    public final Long eventId;
    public final String deskName;
    public final String traderId;
    public final String bondId;
    public final int buySell;
    // 0 for buy, 1 for sell
    public final long quantity;
    public final double cleanPrice;

    public TradeEvent(Long eventId, String deskName, String traderId, String bondId,
                      String buySell, long quantity, double cleanPrice) {
        this.eventId = eventId;
        this.deskName = deskName;
        this.traderId = traderId;
        this.bondId = bondId;
        this.buySell = "BUY".equalsIgnoreCase(buySell) ? 0 : 1;
        this.quantity = quantity;
        this.cleanPrice = cleanPrice;
    }

    @Override
    public String toString() {
        return String.format("TradeEvent{id=%s, desk=%s, trader=%s, bondId=%s, buySell=%s, qty=%d, cleanPrice=%.4f}",
                eventId, deskName, traderId, bondId, buySell == 0 ? "BUY" : "SELL", quantity, cleanPrice);
    }
}
