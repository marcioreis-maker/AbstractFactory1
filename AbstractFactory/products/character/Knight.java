package AbstractFactory.products.character;

public class Knight implements Character {

    @Override
    public void atacar() {
        System.out.println("Cavaleiro ataca brandindo sua Espada!");
    }

    @Override
    public void defender() {
        System.out.println("Cavaleiro levanta seu escudo!");
    }

    @Override
    public void exibirInfo() {
        System.out.println("Personagem: Cavaleiro | Tema: Medieval");
    }
}