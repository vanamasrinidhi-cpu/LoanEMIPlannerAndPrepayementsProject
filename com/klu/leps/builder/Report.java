package com.klu.leps.builder;

import com.klu.leps.model.Installment;

public class Report {
    private Installment[] schedule;
    private double totalInterestNoPre;
    private double totalInterestWithPre;
    private String note;

    public Report(Installment[] schedule, double totalInterestNoPre, double totalInterestWithPre, String note) {
        this.schedule = schedule;
        this.totalInterestNoPre = totalInterestNoPre;
        this.totalInterestWithPre = totalInterestWithPre;
        this.note = note;
    }

    public Installment[] getSchedule() { return schedule; }
    public double getTotalInterestNoPre() { return totalInterestNoPre; }
    public double getTotalInterestWithPre() { return totalInterestWithPre; }
    public String getNote() { return note; }
}
