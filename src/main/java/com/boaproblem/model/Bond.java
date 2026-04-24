package com.boaproblem.model;

public class Bond {
    public final String bondId;
    public final double couponRate;
    public final int couponFrequency;
    public final int monthsSinceCoupon;

    public Bond(String bondId, double couponRate, int couponFrequency, int monthsSinceCoupon) {
        this.bondId = bondId;
        this.couponRate = couponRate;
        this.couponFrequency = couponFrequency;
        this.monthsSinceCoupon = monthsSinceCoupon;
    }

    @Override
    public String toString() {
        return String.format("Bond{id=%s, couponRate=%.4f, frequency=%d, monthsSinceCoupon=%d}",
                bondId, couponRate, couponFrequency, monthsSinceCoupon);
    }
}
