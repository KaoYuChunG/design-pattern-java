package com.worldline.interview.visitor.models;

import com.worldline.interview.visitor.visitors.EmployeeVisitor;

public class Manager implements Employee {

    private String name;
    private int teamSize;
    private double baseSalary;

    public Manager(String name, int teamSize, double baseSalary) {
        if (baseSalary <= 0) throw new IllegalArgumentException("Base salary must be positive");
        this.name = name;
        this.teamSize = teamSize;
        this.baseSalary = baseSalary;
    }

    public int getTeamSize() { return teamSize; }

    @Override
    public String getName() { return name; }

    @Override
    public String getDepartment() {
        return "Management";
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
