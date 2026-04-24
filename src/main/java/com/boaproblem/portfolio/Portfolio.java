package com.boaproblem.portfolio;

import com.boaproblem.model.Bond;
import com.boaproblem.model.TradeEvent;

import java.util.ArrayList;
import java.util.HashMap;

public class Portfolio {

    private double totalPV = 0.0;
    HashMap<String, ArrayList<Double>> bondPrices = new HashMap<>();
    // Stores bond -> [cleanPrice, DirtyPrice]
    HashMap<String, Long> bondQuantities = new HashMap<>();

    public void applyEvent(TradeEvent event, Bond bond) {
        int type = event.buySell; // 0 for buy, 1 for sell
        int sign = type == 0 ? 1 : -1;
        double currentValue = bondPrices.getOrDefault(bond.bondId, new ArrayList<Double>() {{
            add(0.0);
            add(0.0);
        }}).get(1) * bondQuantities.getOrDefault(bond.bondId, 0L); // Current PV contribution of this bond
        double accruedPerHundred = accruedInterestPerHundred(bond);
        totalPV -= currentValue; // Remove old value from total PV
        double dirtyPrice = event.cleanPrice + accruedPerHundred;
        System.out.println("Direct dirty price for " + bond.bondId + ": " + dirtyPrice);
        bondQuantities.put(bond.bondId, bondQuantities.getOrDefault(bond.bondId, 0L) + event.quantity * (sign == 1 ? 1 : -1));
        bondPrices.put(bond.bondId, new ArrayList<Double>() {{
            add(event.cleanPrice);
            add(dirtyPrice);
        }});
        double changePV = bondQuantities.getOrDefault(bond.bondId, 0L) * dirtyPrice; // Calculate change in PV
        totalPV += changePV;
    }

    // AI per 100 face = couponRate * (monthsSinceCoupon / monthsInPeriod) * 100
    private double accruedInterestPerHundred(Bond bond) {
        double coupon_rate = bond.couponRate;
        int couponFrequency = bond.couponFrequency;
        double accruedFraction = bond.monthsSinceCoupon / (12.0 / couponFrequency);
        return (coupon_rate / couponFrequency) * (accruedFraction) * 100.0;
    }

    public double getTotalPV() {
        return totalPV;
    }

    public long getTotalNetQuantity() {
        return bondQuantities.values().stream().mapToLong(Long::longValue).sum();
    }

    public double getCleanPrice() {
        double weightedClean = 0.0;
        long totalQty = 0;
        for (String bondId : bondPrices.keySet()) {
            long qty = bondQuantities.getOrDefault(bondId, 0L);
            weightedClean += bondPrices.get(bondId).get(0) * qty;
            totalQty += qty;
        }
        return totalQty == 0 ? 0.0 : weightedClean / totalQty;
    }

    public double getDirtyPrice() {
        double weightedDirty = 0.0;
        long totalQty = 0;
        for (String bondId : bondPrices.keySet()) {
            long qty = bondQuantities.getOrDefault(bondId, 0L);
            weightedDirty += bondPrices.get(bondId).get(1) * qty;
            totalQty += qty;
        }
        return totalQty == 0 ? 0.0 : weightedDirty / totalQty;
    }

    @Override
    public String toString() {
        return String.format("Portfolio{totalPV=%.2f}", totalPV);
    }
}
