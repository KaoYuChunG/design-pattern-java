package com.worldline.interview.memento.model;

public class Equipment {
    private String weapon;
    private String armor;

    public Equipment(String weapon, String armor) {
        this.weapon = weapon;
        this.armor = armor;
    }

    public String getWeapon() {
        return weapon;
    }

    public String getArmor() {
        return armor;
    }

    @Override
    public String toString() {
        return "Weapon: " + weapon + ", Armor: " + armor;
    }
}
