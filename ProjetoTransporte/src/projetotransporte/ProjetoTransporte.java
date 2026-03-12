package projetotransporte;

public class ProjetoTransporte {

    public static void main(String[] args) {

        Aviao aviao = new Aviao();
        aviao.setCapacidade(180);
        aviao.setVelocidade(850);
        aviao.setCompanhiaAerea("LATAM");

        Onibus onibus = new Onibus();
        onibus.setCapacidade(50);
        onibus.setVelocidade(80);
        onibus.setNumeroLinha("T1");

        System.out.println("Aviao");
        System.out.println("Capacidade: " + aviao.getCapacidade());
        System.out.println("Velocidade: " + aviao.getVelocidade());
        System.out.println("Companhia Aerea: " + aviao.getCompanhiaAerea());

        System.out.println();

        System.out.println("Onibus");
        System.out.println("Capacidade: " + onibus.getCapacidade());
        System.out.println("Velocidade: " + onibus.getVelocidade());
        System.out.println("Numero da Linha: " + onibus.getNumeroLinha());
    }
}