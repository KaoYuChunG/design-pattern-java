package com.worldline.interview.interpreter;

import java.util.Map;

public interface Expression {
    boolean interpret(Map<String, Object> context);
}
