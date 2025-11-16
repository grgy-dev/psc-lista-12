public class TesteEncapsulamento {
    public static void main(String[] args) {

        ContaBancaria conta = new ContaBancaria();

        conta.setNumeroConta("12345-6");
        conta.setTitular("Maria Oliveira");

        conta.depositar(1000);
        conta.sacar(300);

        conta.depositar(-50);
        conta.sacar(2000);

        System.out.println("Saldo final: R$ " + conta.getSaldo());
    }
}
