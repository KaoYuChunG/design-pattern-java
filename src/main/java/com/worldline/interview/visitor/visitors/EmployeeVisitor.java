package com.worldline.interview.visitor.visitors;

import com.worldline.interview.visitor.models.Engineer;
import com.worldline.interview.visitor.models.Manager;

public interface EmployeeVisitor {
    void visit(Engineer engineer);
    void visit(Manager manager);
}
