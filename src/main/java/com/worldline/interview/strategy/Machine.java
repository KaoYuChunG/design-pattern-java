package com.worldline.interview.strategy;

public class Machine {

    private Engine engine;

    public Machine(Engine engine) {
        this.engine = engine;
    }
    public double produceWidgets(int quantity) {
        engine.start();
        double cost = 0;

        if (engine.isRunning()) {
            cost = engine.produce(quantity);
        }

        engine.stop();

        return cost;
    }

}
