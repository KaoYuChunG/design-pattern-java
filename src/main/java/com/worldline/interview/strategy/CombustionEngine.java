package com.worldline.interview.strategy;

public class CombustionEngine extends Engine {
    public CombustionEngine(FuelType requiredFuelType) {
        super(requiredFuelType);
        if(requiredFuelType != FuelType.PETROL && requiredFuelType != FuelType.DIESEL) {
            throw new IllegalStateException("requires PETROL or DIESEL fuel type.");
        }
    }

    @Override
    double produce(int quantity) {
        int batch = 0;
        int batchCount = 0;
        int costPerBatch = 0;

        if (fuelType == FuelType.PETROL) {
            costPerBatch = 9;
        } else if (fuelType == FuelType.DIESEL) {
            costPerBatch = 12;
        }

        while (batch < quantity) {
            batch = batch + 8;
            batchCount++;
        }

        return batchCount * costPerBatch;
    }
}
