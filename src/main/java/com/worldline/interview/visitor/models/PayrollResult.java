package com.worldline.interview.visitor.models;

public class PayrollResult {
    public String name;
    public double bonus;
    public double tax;
    public double netIncome;

    public PayrollResult(String name, double bonus, double tax, double netIncome) {
        this.name = name;
        this.bonus = bonus;
        this.tax = tax;
        this.netIncome = netIncome;
    }
}
