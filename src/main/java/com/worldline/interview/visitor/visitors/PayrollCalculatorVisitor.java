package com.worldline.interview.visitor.visitors;

import com.worldline.interview.visitor.models.Engineer;
import com.worldline.interview.visitor.models.Manager;
import com.worldline.interview.visitor.models.PayrollResult;

import java.util.ArrayList;
import java.util.List;

public class PayrollCalculatorVisitor implements EmployeeVisitor {
    private final List<PayrollResult> results = new ArrayList<>();

    public List<PayrollResult> getResults() {
        return results;
    }
    @Override
    public void visit(Engineer engineer) {
        double base = engineer.getBaseSalary();
        double bonus = base * 0.10;
        double tax = calculateTax(base + bonus);
        double net = base + bonus - tax;

        results.add(new PayrollResult(engineer.getName(), bonus, tax, net));
    }

    @Override
    public void visit(Manager manager) {
        double base = manager.getBaseSalary();
        double bonus = base * 0.25;
        double tax = calculateTax(base + bonus);
        double net = base + bonus - tax;

        results.add(new PayrollResult(manager.getName(), bonus, tax, net));
    }

    private double calculateTax(double grossIncome) {
        if (grossIncome < 0) throw new IllegalArgumentException("Gross income cannot be negative");
        if (grossIncome < 5000) return grossIncome * 0.1;
        if (grossIncome < 10000) return grossIncome * 0.2;
        return grossIncome * 0.3;
    }
}
