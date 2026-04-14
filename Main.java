import AbstractFactory.factory.*;
import AbstractFactory.products.weapon.Weapon;
import AbstractFactory.products.character.Character;

public class Main {

    public static void main(String[] args) {

        System.out.println("=== Tema Medieval ===");

        GameFactory medievalFactory = new MedievalFactory();

        Character medievalCharacter = medievalFactory.createCharacter();
        Weapon medievalWeapon = medievalFactory.createWeapon();

        medievalCharacter.exibirInfo();
        medievalWeapon.exibirInfo();
        medievalCharacter.atacar();
        medievalWeapon.usar();
        medievalWeapon.guardar();

        System.out.println("\n=== Tema Futurista ===");

        GameFactory futuristicFactory = new FuturisticFactory();

        Character futuristicCharacter = futuristicFactory.createCharacter();
        Weapon futuristicWeapon = futuristicFactory.createWeapon();

        futuristicCharacter.exibirInfo();
        futuristicWeapon.exibirInfo();
        futuristicCharacter.atacar();
        futuristicWeapon.usar();
        futuristicWeapon.guardar();
    }
}