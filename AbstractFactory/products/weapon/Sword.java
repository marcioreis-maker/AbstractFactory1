package AbstractFactory.products.weapon;

public class Sword implements Weapon {

    @Override
    public void usar() {
        System.out.println("Espada corta o inimigo com precisão!");
    }

    @Override
    public void guardar() {
        System.out.println("Cavaleiro guarda Espada.");
    }

    @Override
    public void exibirInfo() {
        System.out.println("Arma: Espada | Tipo: Corpo a Corpo");
    }
}