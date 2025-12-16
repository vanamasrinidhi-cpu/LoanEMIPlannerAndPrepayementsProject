package com.klu.leps.builder;

import com.klu.leps.model.Installment;

public class ReportBuilder {
    private Installment[] schedule;
    private double totalInterestNoPre;
    private double totalInterestWithPre;
    private String note = "";

    public ReportBuilder setSchedule(Installment[] schedule) {
        this.schedule = schedule; return this;
    }
    public ReportBuilder setTotalInterestNoPre(double v) { this.totalInterestNoPre = v; return this; }
    public ReportBuilder setTotalInterestWithPre(double v) { this.totalInterestWithPre = v; return this; }
    public ReportBuilder setNote(String note) { this.note = note; return this; }

    public Report build() {
        return new Report(schedule, totalInterestNoPre, totalInterestWithPre, note);
    }
}
