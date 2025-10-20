package com.worldline.interview.memento.model;

public class GameCharacter {
    private String name;
    private int level;
    private int hp;
    private int exp;
    private Equipment equipment;

    public GameCharacter(String name) {
        this.name = name;
        this.level = 1;
        this.hp = 100;
        this.exp = 0;
        this.equipment = new Equipment("Wooden Sword", "Cloth Armor");
    }

    public void gainExp(int amount) {
        exp += amount;
        if (exp >= 100) {
            exp -= 100;
            level++;
            hp += 50;
            System.out.println(name + " leveled up! Level: " + level + ", HP: " + hp);
        } else {
            System.out.println(name + " gained exp! Current EXP: " + exp);
        }
    }

    public void takeDamage(int damage) {
        hp -= damage;
        if (hp < 0) hp = 0;
        System.out.println(name + " took damage! HP: " + hp);
    }

    public void changeEquipment(String weapon, String armor) {
        this.equipment = new Equipment(weapon, armor);
        System.out.println(name + " changed equipment: " + equipment);
    }

    public CharacterMemento saveState() {
        System.out.println("Saving state for " + name);
        return new CharacterMemento(name, level, hp, exp, equipment);
    }

    public void restoreState(CharacterMemento memento) {
        this.name = memento.getName();
        this.level = memento.getLevel();
        this.hp = memento.getHp();
        this.exp = memento.getExp();
        this.equipment = memento.getEquipment();
        System.out.println("State restored for " + name);
    }

    @Override
    public String toString() {
        return name + " [Level: " + level + ", HP: " + hp + ", EXP: " + exp + ", " + equipment + "]";
    }
}
