package com.klu.leps.loan;

import com.klu.leps.model.Installment;
import com.klu.leps.model.Prepayment;
import com.klu.leps.strategy.RatePolicy;

public abstract class Loan {
    protected double principal;
    protected RatePolicy ratePolicy;
    protected int months;
    protected Prepayment[] prepayments;

    public Loan(double principal, RatePolicy ratePolicy, int months, Prepayment[] prepayments) {
        this.principal = principal;
        this.ratePolicy = ratePolicy;
        this.months = months;
        this.prepayments = (prepayments == null) ? new Prepayment[0] : prepayments;
    }

    public abstract Installment[] schedule() throws Exception;

    protected double getPrepaymentForMonth(int m) {
        double sum = 0.0;
        for (int i = 0; i < prepayments.length; i++) {
            if (prepayments[i].getMonth() == m) sum += prepayments[i].getAmount();
        }
        return sum;
    }
}

