package com.worldline.interview.decorate;

public class CashContext {
    private ISale sale;
    public CashContext(int caseType) {
        CashNormal cn = new CashNormal();
        CashRebate cr8 = new CashRebate(0.8d);
        CashRebate cr7 = new CashRebate(0.7d);
        CashReturn ct300_100 = new CashReturn(300d, 100d);
        CashReturn ct200_50 = new CashReturn(200d, 50d);

        switch (caseType) {
            case 1:
                this.sale = cn;
                break;
            case 2:
                cr8.decorate(cn);
                this.sale = cr8;
                break;
            case 3:
                cr7.decorate(cn);
                this.sale = cr7;
                break;
            case 4:
                ct300_100.decorate(cn);
                this.sale = ct300_100;
                break;
            case 5:
                ct300_100.decorate(cn);
                cr8.decorate(ct300_100);
                this.sale = cr8;
                break;
            case 6:
                cr7.decorate(cn);
                ct200_50.decorate(cr7);
                this.sale = ct200_50;
                break;
            default:
                break;
        }
    }
    public double getResult(double price, int num) {
        return this.sale.acceptCash(price, num);
    }
}
