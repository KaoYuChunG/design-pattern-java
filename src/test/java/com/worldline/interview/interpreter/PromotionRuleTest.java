package com.worldline.interview.interpreter;

import org.junit.Before;
import org.junit.Test;

import java.util.Map;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class PromotionRuleTest {

    Expression finalRule;

    private Expression complexRule;

    @Before
    public void setup() {
        // 條件一: amount > 1000 AND level == VIP
        Expression cond1 = new AndExpression(
                new GreaterThanExpression("amount", 1000),
                new EqualsExpression("level", "VIP")
        );

        // 條件二: quantity > 5 AND amount > 500
        Expression cond2 = new AndExpression(
                new GreaterThanExpression("quantity", 5),
                new GreaterThanExpression("amount", 500)
        );

        // 總規則: cond1 OR cond2
        complexRule = new OrExpression(cond1, cond2);
    }

    @Test
    public void testVipHighAmountShouldPass() {
        Map<String, Object> customer = Map.of(
                "amount", 1500.0,
                "level", "VIP",
                "quantity", 2
        );
        assertTrue(complexRule.interpret(customer));
    }

    @Test
    public void testRegularButHighQuantityShouldPass() {
        Map<String, Object> customer = Map.of(
                "amount", 600.0,
                "level", "REGULAR",
                "quantity", 6
        );
        assertTrue(complexRule.interpret(customer));
    }

    @Test
    public void testNotVipLowAmountShouldFail() {
        Map<String, Object> customer = Map.of(
                "amount", 800.0,
                "level", "REGULAR",
                "quantity", 2
        );
        assertFalse(complexRule.interpret(customer));
    }

    @Test
    public void testVipButLowAmountShouldFail() {
        Map<String, Object> customer = Map.of(
                "amount", 500.0,
                "level", "VIP",
                "quantity", 1
        );
        assertFalse(complexRule.interpret(customer));
    }

    @Test
    public void testHighAmountHighQuantityButRegularUserShouldPass() {
        Map<String, Object> customer = Map.of(
                "amount", 1200.0,
                "level", "REGULAR",
                "quantity", 10
        );
        assertTrue(complexRule.interpret(customer));
    }

    @Test
    public void testMissingFieldsShouldHandleGracefully() {
        Map<String, Object> customer = Map.of(); // empty map
        assertFalse(complexRule.interpret(customer));
    }
}
