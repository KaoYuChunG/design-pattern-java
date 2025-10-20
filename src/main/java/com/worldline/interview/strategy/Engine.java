package com.worldline.interview.strategy;

public abstract class Engine {
    private boolean running;
    private int fuelLevel;
    private FuelType requiredFuelType;
    protected FuelType fuelType;

    public Engine(FuelType requiredFuelType) {
        this.requiredFuelType = requiredFuelType;
        running = false;
        fuelLevel = 0;
    }

    abstract double produce(int quantity);

    void start(){
        if (fuelLevel > 0 && requiredFuelType.equals(fuelType)) {
            running = true;
        } else {
            throw new IllegalStateException("Not able to start engine.");
        }
    };
    void stop(){
        running = false;
    };
    boolean isRunning(){
        return running;
    };
    void fill(FuelType fuelType, int fuelLevel){
        if(!requiredFuelType.equals(fuelType)) {
            throw new IllegalStateException("Fuel type mismatch. Required: " + requiredFuelType + ", Provided: " + fuelType);

        }
        if (fuelLevel >= 0 && fuelLevel <= 100) {
            this.fuelLevel = fuelLevel;
        }
        else if (fuelLevel > 100) {
            this.fuelLevel = 100;
        }
        else {
            this.fuelLevel = 0;
        }

        this.fuelType = fuelType;
    };
}
