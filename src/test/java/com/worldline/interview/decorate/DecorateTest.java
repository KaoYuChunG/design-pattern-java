package com.worldline.interview.decorate;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class DecorateTest {

    @Test
    public void testdiscount1_price200_num3() {
        CashContext context = new CashContext(1);
        double total = context.getResult(200d, 3);
        assertEquals(600, total, 0.00001);
    }
    @Test
    public void testdiscount2_price500_num4() {
        CashContext context = new CashContext(2);
        double total = context.getResult(500d, 4);
        assertEquals(1600, total, 0.00001);
    }
    @Test
    public void testdiscount3_price500_num4() {
        CashContext context = new CashContext(3);
        double total = context.getResult(500d, 4);
        assertEquals(1400, total, 0.00001);
    }
    @Test
    public void testdiscount4_price500_num4() {
        CashContext context = new CashContext(4);
        double total = context.getResult(500d, 4);
        assertEquals(1400, total, 0.00001);
    }
    @Test
    public void testdiscount5_price500_num4() {
        CashContext context = new CashContext(5);
        double total = context.getResult(500d, 4);
        assertEquals(1100, total, 0.00001);
    }

    @Test
    public void testdiscount6_price500_num4() {
        CashContext context = new CashContext(6);
        double total = context.getResult(500d, 4);
        assertEquals(1050, total, 0.00001);
    }
}
