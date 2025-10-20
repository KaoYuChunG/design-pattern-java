package com.worldline.interview.interpreter;

import java.util.Map;

public class GreaterThanExpression implements Expression{
    private String key;
    private double threshold;

    public GreaterThanExpression(String key, double threshold) {
        this.key = key;
        this.threshold = threshold;
    }

    @Override
    public boolean interpret(Map<String, Object> context) {
        Object value = context.getOrDefault(key, 0);
        if (value instanceof Number) {
            return ((Number) value).doubleValue() > threshold;
        }
        return false;
    }
}
