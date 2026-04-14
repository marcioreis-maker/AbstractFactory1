package AbstractFactory.products.character;

public class Android implements Character {

    @Override
    public void atacar() {
        System.out.println("Androide ataca disparando seu Laser!");
    }

    @Override
    public void defender() {
        System.out.println("Androide ativa seu escudo de energia!");
    }

    @Override
    public void exibirInfo() {
        System.out.println("Personagem: Androide | Tema: Futurista");
    }
}