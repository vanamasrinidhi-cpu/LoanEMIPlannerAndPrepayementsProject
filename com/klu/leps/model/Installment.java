package com.klu.leps.model;

public class Installment {
    private int month;
    private double emi;
    private double interest;
    private double principalPart;
    private double balance;

    public Installment(int month, double emi, double interest, double principalPart, double balance) {
        this.month = month;
        this.emi = emi;
        this.interest = interest;
        this.principalPart = principalPart;
        this.balance = balance;
    }

    public int getMonth() { return month; }
    public double getEmi() { return emi; }
    public double getInterest() { return interest; }
    public double getPrincipalPart() { return principalPart; }
    public double getBalance() { return balance; }

    @Override
    public String toString() {
        return month + "," + String.format("%.2f", emi) + "," + String.format("%.2f", interest) + ","
                + String.format("%.2f", principalPart) + "," + String.format("%.2f", balance);
    }
}
