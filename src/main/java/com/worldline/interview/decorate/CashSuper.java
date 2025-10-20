package com.worldline.interview.decorate;

public class CashSuper implements ISale {
    protected ISale component;
    public void decorate(ISale component) {
        this.component = component;
    }
    @Override
    public double acceptCash(double price, int num) {
        double result = 0d;
        if(this.component != null) {
            result = this.component.acceptCash(price, num);
        }
        return result;
    }
}
