package com.worldline.interview.strategy;


import org.junit.Test;

import static org.junit.Assert.*;

public class MachineTest {
    
    @Test
    public void testInternalCombustionEngineWithoutFuelLevel() {
        Engine engine = new CombustionEngine(FuelType.DIESEL);
        Machine machine = new Machine(engine);
        try {
            machine.produceWidgets(16);
        } catch (IllegalStateException e) {
            assertEquals("Not able to start engine.", e.getMessage());
        }
    }
    @Test
    public void testInternalCombustionEngineWithFuelPetrolAddFuelTypeDiesel() {
        Engine engine = new CombustionEngine(FuelType.PETROL);
        try {
            engine.fill(FuelType.DIESEL, 100);
        } catch (IllegalStateException e) {
            assertEquals("Fuel type mismatch. Required: PETROL, Provided: DIESEL", e.getMessage());
        }
    }
    @Test
    public void testInternalCombustionEngineWith0FuelLevel() {
        Engine engine = new CombustionEngine(FuelType.PETROL);
        engine.fill(FuelType.PETROL, 0);
        Machine machine = new Machine(engine);
        try {
            machine.produceWidgets(16);
        } catch (IllegalStateException e) {
            assertEquals("Not able to start engine.", e.getMessage());
        }
    }
    @Test
    public void testInternalCombustionEngineAddFuelNotPetrolDiesel() {
        try {
            new CombustionEngine(FuelType.WOOD);
        } catch (IllegalStateException e) {
            assertEquals("requires PETROL or DIESEL fuel type.", e.getMessage());
        }
    }
    @Test
    public void testInternalCombustionEngineWithFuelDiesel() {
        Engine engine = new CombustionEngine(FuelType.DIESEL);
        engine.fill(FuelType.DIESEL, 50);
        Machine machine = new Machine(engine);
        assertFalse(engine.isRunning());
        double cost = machine.produceWidgets(16);
        assertFalse(engine.isRunning());
        assertEquals(24.0, cost, 0.0001);

    }
    @Test
    public void testInternalCombustionEngineWithFuelPetrol() {
        Engine engine = new CombustionEngine(FuelType.PETROL);
        engine.fill(FuelType.PETROL, 50);
        Machine machine = new Machine(engine);
        assertFalse(engine.isRunning());
        double cost = machine.produceWidgets(16);
        assertFalse(engine.isRunning());
        assertEquals(18.0, cost, 0.0001);
    }

    @Test
    public void testSteamEngineWithoutFuelLevel() {
        Engine engine = new SteamEngine(FuelType.WOOD);
        Machine machine = new Machine(engine);
        try {
            machine.produceWidgets(16);
        } catch (IllegalStateException e) {
            assertEquals("Not able to start engine.", e.getMessage());
        }
    }
    @Test
    public void testSteamEngineAddFuelNotWoodCoal() {
        try {
            new CombustionEngine(FuelType.PETROL);
        } catch (IllegalStateException e) {
            assertEquals("requires WOOD or COAL fuel type.", e.getMessage());
        }
    }
    @Test
    public void testSteamEngineWithFuelPetrolAddFuelTypeWood() {
        Engine engine = new SteamEngine(FuelType.WOOD);
        try {
            engine.fill(FuelType.COAL, 100);
        } catch (IllegalStateException e) {
            assertEquals("Fuel type mismatch. Required: WOOD, Provided: COAL", e.getMessage());
        }
    }
    @Test
    public void testSteamEngineWith0FuelLevel() {
        Engine engine = new SteamEngine(FuelType.COAL);
        engine.fill(FuelType.COAL, 0);
        Machine machine = new Machine(engine);
        try {
            machine.produceWidgets(16);
        } catch (IllegalStateException e) {
            assertEquals("Not able to start engine.", e.getMessage());
        }
    }
    @Test
    public void testSteamEngineWithFuelWood() {
        Engine engine = new SteamEngine(FuelType.WOOD);
        engine.fill(FuelType.WOOD, 100);
        Machine machine = new Machine(engine);
        assertFalse(engine.isRunning());
        double cost = machine.produceWidgets(16);
        assertFalse(engine.isRunning());
        assertEquals(34.8, cost, 0.0001);
    }
    @Test
    public void testSteamEngineWithFuelCoal() {
        Engine engine = new SteamEngine(FuelType.COAL);
        engine.fill(FuelType.COAL, 100);
        Machine machine = new Machine(engine);
        assertFalse(engine.isRunning());
        double cost = machine.produceWidgets(16);
        assertFalse(engine.isRunning());
        assertEquals(45.2, cost, 0.0001);
    }
}
