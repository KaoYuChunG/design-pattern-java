package com.worldline.interview.visitor.visitors;

import com.worldline.interview.visitor.exception.InvalidEmployeeDataException;
import com.worldline.interview.visitor.models.Engineer;
import com.worldline.interview.visitor.models.Manager;

import java.util.HashMap;
import java.util.Map;

public class BonusCalculatorVisitor implements EmployeeVisitor {
    private Map<String, Double> bonusMap = new HashMap<>();

    @Override
    public void visit(Engineer engineer) {
        // 每行程式碼 0.1 元獎金
        double bonus = engineer.getLinesOfCode() * 0.1;
        bonusMap.put(engineer.getName(), bonus);
    }

    @Override
    public void visit(Manager manager) {
        if (manager.getTeamSize() < 0) {
            throw new InvalidEmployeeDataException("經理團隊人數不得為負：" + manager.getName());
        }
        // 每位成員貢獻 100 元獎金
        double bonus = manager.getTeamSize() * 100;
        bonusMap.put(manager.getName(), bonus);
    }

    public Map<String, Double> getBonusMap() {
        return bonusMap;
    }
}
