package com.klu.leps.loan;

import com.klu.leps.model.Prepayment;
import com.klu.leps.strategy.RatePolicy;

public class EduLoan extends HomeLoan {
    public EduLoan(double principal, RatePolicy ratePolicy, int months, Prepayment[] prepayments) {
        super(principal, ratePolicy, months, prepayments);
    }
}
