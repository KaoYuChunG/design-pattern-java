package com.worldline.interview.memento;

import com.worldline.interview.memento.model.CharacterMemento;
import com.worldline.interview.memento.model.GameCharacter;
import com.worldline.interview.memento.service.SaveManager;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class GameCharacterTest {
    private GameCharacter knight;
    private GameCharacter mage;
    private SaveManager saveManager;

    @Before
    public void setUp() {
        knight = new GameCharacter("Knight");
        mage = new GameCharacter("Mage");
        saveManager = new SaveManager();
    }

    @Test
    public void testSaveAndRestoreKnight() {
        knight.changeEquipment("Iron Sword", "Chainmail");
        knight.gainExp(120); // Should level up

        CharacterMemento savedState = knight.saveState();
        saveManager.save("Knight", savedState);

        knight.takeDamage(70);
        assertEquals(80, knight.toString().contains("HP: 80") ? 80 : knight.toString()); // before restore
        assertEquals("Knight [Level: 2, HP: 80, EXP: 20, Weapon: Iron Sword, Armor: Chainmail]", knight.toString());

        CharacterMemento restored = saveManager.load("Knight");
        knight.restoreState(restored);

        assertEquals("Knight [Level: 2, HP: 150, EXP: 20, Weapon: Iron Sword, Armor: Chainmail]", knight.toString());
    }

    @Test
    public void testSaveAndRestoreMage() {
        mage.changeEquipment("Magic Wand", "Robe");
        mage.gainExp(90);

        saveManager.save("Mage", mage.saveState());

        mage.takeDamage(50);
        assertTrue(mage.toString().contains("HP: 50"));

        mage.restoreState(saveManager.load("Mage"));

        assertEquals("Mage [Level: 1, HP: 100, EXP: 90, Weapon: Magic Wand, Armor: Robe]", mage.toString());
    }

    @Test
    public void testMultipleCharactersSaveIndependently() {
        knight.gainExp(100); // Level up to 2
        knight.changeEquipment("Steel Sword", "Plate Armor");
        saveManager.save("Knight", knight.saveState());

        mage.gainExp(50);
        mage.changeEquipment("Fire Wand", "Silk Robe");
        saveManager.save("Mage", mage.saveState());

        knight.takeDamage(90);
        mage.takeDamage(70);

        knight.restoreState(saveManager.load("Knight"));
        mage.restoreState(saveManager.load("Mage"));

        assertEquals("Knight [Level: 2, HP: 150, EXP: 0, Weapon: Steel Sword, Armor: Plate Armor]", knight.toString());
        assertEquals("Mage [Level: 1, HP: 100, EXP: 50, Weapon: Fire Wand, Armor: Silk Robe]", mage.toString());
    }
}
