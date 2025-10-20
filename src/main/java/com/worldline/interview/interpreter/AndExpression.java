package com.worldline.interview.interpreter;

import java.util.Map;

public class AndExpression implements Expression{
    private Expression left, right;

    public AndExpression(Expression left, Expression right) {
        this.left = left;
        this.right = right;
    }

    @Override
    public boolean interpret(Map<String, Object> context) {
        return left.interpret(context) && right.interpret(context);
    }
}
