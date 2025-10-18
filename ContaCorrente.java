public class ContaCorrente extends Conta implements Tributavel {

    private static final double TARIFA_SAQUE = 2.50;  // taxa fixa por saque

    public ContaCorrente(String agencia, String numero, double saldoInicial) {
        super(agencia, numero, saldoInicial);
    }

    @Override
    public boolean sacar(double valor) {
        double total = valor + TARIFA_SAQUE;
        return total > 0 && super.debitar(total);
    }

    // 1% do saldo como imposto (exemplo)
    @Override
    public double getValorImposto() {
        return getSaldo() * 0.01;
    }
}
