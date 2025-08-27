public class ContaCorrente extends ContaBancaria {
    private double limiteCredito;

    public void definirLimiteCredito(double valor) {
        this.limiteCredito = valor;
    }

    @Override
    public void sacar(double valor) {
        System.out.println("Sacar da conta corrente");
        if ((saldo + limiteCredito) >= valor ) {
            saldo = saldo - valor;
        } else {
            System.out.println("Saldo indisponivel");
        }
    }
}
