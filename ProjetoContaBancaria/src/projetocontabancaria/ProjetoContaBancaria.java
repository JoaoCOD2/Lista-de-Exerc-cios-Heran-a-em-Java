package projetocontabancaria;

public class ProjetoContaBancaria {

    public static void main(String[] args) {

        ContaCorrente corrente = new ContaCorrente();
        corrente.setNumeroConta("12345");
        corrente.setSaldo(2000);
        corrente.setLimite(1000);

        ContaPoupanca poupanca = new ContaPoupanca();
        poupanca.setNumeroConta("67890");
        poupanca.setSaldo(5000);
        poupanca.setTaxaRendimento(0.05);

        System.out.println("Conta Corrente");
        System.out.println("Numero: " + corrente.getNumeroConta());
        System.out.println("Saldo: " + corrente.getSaldo());
        System.out.println("Limite: " + corrente.getLimite());

        System.out.println();

        System.out.println("Conta Poupanca");
        System.out.println("Numero: " + poupanca.getNumeroConta());
        System.out.println("Saldo: " + poupanca.getSaldo());
        System.out.println("Taxa de Rendimento: " + poupanca.getTaxaRendimento());
    }
}