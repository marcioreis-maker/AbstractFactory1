package AbstractFactory.factory;

import AbstractFactory.products.weapon.Weapon;
import AbstractFactory.products.character.Character;

public interface GameFactory {

    Character createCharacter();
    Weapon createWeapon();
}