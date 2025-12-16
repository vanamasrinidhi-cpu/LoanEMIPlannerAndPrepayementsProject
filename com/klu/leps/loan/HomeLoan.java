package com.klu.leps.loan;

import com.klu.leps.model.Installment;
import com.klu.leps.model.Prepayment;
import com.klu.leps.strategy.RatePolicy;
import com.klu.leps.exception.InvalidTenorException;
import com.klu.leps.exception.PrepaymentExceedsBalanceException;

public class HomeLoan extends Loan {

    public HomeLoan(double principal, RatePolicy ratePolicy, int months, Prepayment[] prepayments) {
        super(principal, ratePolicy, months, prepayments);
    }

    @Override
    public Installment[] schedule() throws Exception {
        if (months <= 0) throw new InvalidTenorException("Tenor must be > 0");

        double r = ratePolicy.getMonthlyRate();
        double pow = Math.pow(1 + r, months);
        double emi = (principal * r * pow) / (pow - 1);

        Installment[] arr = new Installment[months];
        double balance = principal;

        for (int m = 1; m <= months; m++) {
            double interest = balance * r;
            double principalPart = emi - interest;

            if (principalPart > balance) {
                principalPart = balance;
                emi = interest + principalPart;
            }

            balance -= principalPart;

            double prepay = getPrepaymentForMonth(m);
            if (prepay > 0) {
                if (prepay > balance + 1e-9) {
                    // if prepay nearly equal allow close else throw
                    if (Math.abs(prepay - balance) < 1e-6) {
                        prepay = balance;
                    } else {
                        throw new PrepaymentExceedsBalanceException("Prepayment exceeds outstanding balance at month " + m);
                    }
                }
                balance -= prepay;
            }

            if (balance < 0) balance = 0.0;
            arr[m - 1] = new Installment(m, emi, interest, principalPart, balance);

            if (Math.abs(balance) < 1e-6) {
                Installment[] trimmed = new Installment[m];
                for (int i = 0; i < m; i++) trimmed[i] = arr[i];
                return trimmed;
            }
        }
        return arr;
    }
}
