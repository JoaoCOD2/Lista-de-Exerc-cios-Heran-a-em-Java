package projetoanimal;

public class ProjetoAnimal {

    public static void main(String[] args) {

        Cachorro cachorro = new Cachorro();
        cachorro.setNome("Thor");
        cachorro.setIdade(3);

        Gato gato = new Gato();
        gato.setNome("Poly");
        gato.setIdade(2);

        cachorro.emitirSom();
        gato.emitirSom();

    }

}
