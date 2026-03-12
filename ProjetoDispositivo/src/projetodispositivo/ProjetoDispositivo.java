package projetodispositivo;

public class ProjetoDispositivo {

    public static void main(String[] args) {

        Celular celular = new Celular();
        celular.setMarca("Samsung");
        celular.setModelo("S23");
        celular.setMemoria(256);

        Notebook notebook = new Notebook();
        notebook.setMarca("Dell");
        notebook.setModelo("Inspiron");
        notebook.setProcessador("Intel i7");

        System.out.println("Celular");
        System.out.println("Marca: " + celular.getMarca());
        System.out.println("Modelo: " + celular.getModelo());
        System.out.println("Memoria: " + celular.getMemoria());

        System.out.println();

        System.out.println("Notebook");
        System.out.println("Marca: " + notebook.getMarca());
        System.out.println("Modelo: " + notebook.getModelo());
        System.out.println("Processador: " + notebook.getProcessador());
    }
}