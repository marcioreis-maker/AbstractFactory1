package AbstractFactory.factory;

import AbstractFactory.products.character.Character;
import AbstractFactory.products.character.Android;
import AbstractFactory.products.weapon.Laser;
import AbstractFactory.products.weapon.Weapon;

public class FuturisticFactory implements GameFactory {

    @Override
    public Character createCharacter() {
        return new Android();
    }

    @Override
    public Weapon createWeapon() {
        return new Laser();
    }
}