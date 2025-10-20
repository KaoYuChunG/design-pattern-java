package com.worldline.interview.visitor.models;

import com.worldline.interview.visitor.visitors.EmployeeVisitor;

public interface Employee {
    String getName();
    String getDepartment();
    void accept(EmployeeVisitor visitor); // 接受訪問者
    double getBaseSalary();
}
