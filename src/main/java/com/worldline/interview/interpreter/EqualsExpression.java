package com.worldline.interview.interpreter;

import java.util.Map;

public class EqualsExpression implements Expression{
    private String key;
    private String expectedValue;

    public EqualsExpression(String key, String expectedValue) {
        this.key = key;
        this.expectedValue = expectedValue;
    }

    @Override
    public boolean interpret(Map<String, Object> context) {
        Object value = context.get(key);
        return expectedValue.equals(String.valueOf(value));
    }
}
