package com.worldline.interview.visitor.visitors;

import com.worldline.interview.visitor.exception.InvalidEmployeeDataException;
import com.worldline.interview.visitor.models.Engineer;
import com.worldline.interview.visitor.models.Manager;

import java.util.HashMap;
import java.util.Map;

public class TaxCalculatorVisitor implements EmployeeVisitor {

    private Map<String, Double> taxMap = new HashMap<>();

    @Override
    public void visit(Engineer engineer) {
        if (engineer.getBaseSalary() < 0) {
            throw new InvalidEmployeeDataException("工程師薪資為負：" + engineer.getName());
        }
        double tax = engineer.getBaseSalary() * 0.2;
        taxMap.put(engineer.getName(), tax);
    }

    @Override
    public void visit(Manager manager) {
        if (manager.getBaseSalary() < 0) {
            throw new InvalidEmployeeDataException("經理薪資為負：" + manager.getName());
        }
        double tax = manager.getBaseSalary() * 0.3;
        taxMap.put(manager.getName(), tax);
    }

    public Map<String, Double> getTaxMap() {
        return taxMap;
    }
}
