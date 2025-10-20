package com.worldline.interview.strategy;

public class SteamEngine extends Engine{
    public SteamEngine(FuelType requiredFuelType) {
        super(requiredFuelType);
        if(requiredFuelType != FuelType.WOOD && requiredFuelType != FuelType.COAL) {
            throw new IllegalStateException("SteamEngine requires WOOD or COAL fuel type.");
        }
    }

    @Override
    double produce(int quantity) {
        int batch = 0;
        double batchCount = 0;
        double costPerBatch = 0;

        if (fuelType == FuelType.WOOD) {
            costPerBatch = 4.35;
        } else if (fuelType == FuelType.COAL) {
            costPerBatch = 5.65;
        }

        while (batch < quantity) {
            batch = batch + 2;
            batchCount++;
        }

        return batchCount * costPerBatch;
    }
}
