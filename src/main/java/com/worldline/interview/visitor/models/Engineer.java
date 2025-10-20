package com.worldline.interview.visitor.models;

import com.worldline.interview.visitor.visitors.EmployeeVisitor;

public class Engineer implements Employee {
    private String name;
    private int linesOfCode;
    private double baseSalary;

    public Engineer(String name, int linesOfCode, double baseSalary) {
        if (baseSalary <= 0) throw new IllegalArgumentException("Base salary must be positive");
        this.name = name;
        this.linesOfCode = linesOfCode;
        this.baseSalary = baseSalary;
    }

    public int getLinesOfCode() { return linesOfCode; }

    @Override
    public String getName() { return name; }

    @Override
    public String getDepartment() {
        return "Engineering";
    }

    @Override
    public void accept(EmployeeVisitor visitor) {
        visitor.visit(this);
    }

    @Override
    public double getBaseSalary() {
        return baseSalary;
    }
}
