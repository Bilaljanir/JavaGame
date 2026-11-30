package ch.jobtrek.game.characters;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CharacterTest {

    @Test
    void takeDamageReducesHpCorrectly() {
        // Arrange
        Warrior warrior = new Warrior("TestDummy");
        int initialHp = warrior.getHp();

        // Act
        warrior.takeDamage(10);

        // Assert
        assertEquals(initialHp - 10, warrior.getHp(), "HP should be reduced by 10");
    }
    @Test
    void takeDamageDoesNotDropHpBelowZero() {
        // Arrange
        Warrior warrior = new Warrior("TestDummy");

        // Act
        warrior.takeDamage(9999);

        // Assert
        assertEquals(0, warrior.getHp(), "HP should never go below 0");
    }

    @Test
    void setHpDoesNotExceedMaxHp() {
        // Arrange
        Warrior warrior = new Warrior("TestDummy");
        warrior.takeDamage(30);

        // Act
        warrior.setHp(warrior.getHp() + 1000);

        // Assert
        assertEquals(warrior.getMaxHp(), warrior.getHp(), "HP should never exceed maxHp");
    }
}