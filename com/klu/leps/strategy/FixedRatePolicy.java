package com.klu.leps.strategy;

public class FixedRatePolicy implements RatePolicy {
    private double annualRate;

    public FixedRatePolicy(double annualRate) {
        this.annualRate = annualRate;
    }

    @Override
    public double getMonthlyRate() {
        return (annualRate / 100.0) / 12.0;
    }
}

