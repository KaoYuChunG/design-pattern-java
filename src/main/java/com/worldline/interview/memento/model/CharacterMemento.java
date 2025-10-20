package com.worldline.interview.memento.model;

public class CharacterMemento {
    private final String name;
    private final int level;
    private final int hp;
    private final int exp;
    private final Equipment equipment;

    public CharacterMemento(String name, int level, int hp, int exp, Equipment equipment) {
        this.name = name;
        this.level = level;
        this.hp = hp;
        this.exp = exp;
        this.equipment = new Equipment(equipment.getWeapon(), equipment.getArmor()); // deep copy
    }

    public String getName() {
        return name;
    }

    public int getLevel() {
        return level;
    }

    public int getHp() {
        return hp;
    }

    public int getExp() {
        return exp;
    }

    public Equipment getEquipment() {
        return equipment;
    }
}
