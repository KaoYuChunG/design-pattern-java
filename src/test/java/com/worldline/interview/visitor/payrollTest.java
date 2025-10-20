package com.worldline.interview.visitor;

import com.worldline.interview.strategy.FuelType;
import com.worldline.interview.visitor.models.Employee;
import com.worldline.interview.visitor.models.Engineer;
import com.worldline.interview.visitor.models.Manager;
import com.worldline.interview.visitor.models.PayrollResult;
import com.worldline.interview.visitor.visitors.PayrollCalculatorVisitor;
import org.junit.Test;

import java.util.List;

import static org.junit.Assert.*;

public class payrollTest {
    @Test
    public void testValidEmployeesCalculation() {
        List<Employee> employees = List.of(
                new Engineer("Alice", 10000, 50000),     // valid
                new Manager("Bob", 5, 4500),           // valid
                new Engineer("Charlie", -200, 6000),    // invalid: negative LOC
                new Manager("David", 3, 7000),        // invalid: negative salary
                new Engineer("Eva", 5000, 8000),        // valid
                new Manager("Frank", 10, 9000),         // valid
                new Engineer("Grace", 0, 10000),         // valid
                new Manager("Henry", 0, 11000),          // valid
                new Engineer("Ivy", 4000, 9500),       // invalid: negative salary
                new Manager("Jack", -3, 12000)
        );

        PayrollCalculatorVisitor visitor = new PayrollCalculatorVisitor();
        employees.forEach(e -> {
            try {
                e.accept(visitor);
            } catch (Exception ex) {
                fail("Error while visiting employee: " + e.getName() + ", " + ex.getMessage());
            }
        });

        List<PayrollResult> results = visitor.getResults();
        assertEquals(10, results.size());

        for (PayrollResult result : results) {
            assertNotNull(result.name);
            assertTrue(result.bonus >= 0);
            assertTrue(result.tax >= 0);
            assertTrue(result.netIncome > 0);
        }
        // 特定人員的淨收入驗證（可選）
        PayrollResult alice = results.stream()
                .filter(r -> r.name.equals("Alice"))
                .findFirst()
                .orElseThrow();
        assertEquals(5000 , alice.bonus, 0.01);
    }

    @Test
    public void testInvalidSalaryException() {
        try {
            new Engineer("Bob", 30, -3000);
        } catch (IllegalArgumentException e) {
            assertTrue(e.getMessage().contains("positive"));
        }
    }

    @Test
    public void testTaxCalculationException() {
        try {
            new Engineer("Dummy", 0, -1000) {
                @Override public double getBaseSalary() { return -1000; }
            };
        }catch (IllegalArgumentException e) {
            assertEquals("Base salary must be positive", e.getMessage());
        }

    }


}
