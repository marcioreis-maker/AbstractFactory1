package AbstractFactory.factory;

import AbstractFactory.products.character.Character;
import AbstractFactory.products.character.Knight;
import AbstractFactory.products.weapon.Sword;
import AbstractFactory.products.weapon.Weapon;

public class MedievalFactory implements GameFactory {

    @Override
    public Character createCharacter() {
        return new Knight();
    }

    @Override
    public Weapon createWeapon() {
        return new Sword();
    }
}