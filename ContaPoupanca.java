public class ContaPoupanca extends Conta {

    public ContaPoupanca(String agencia, String numero, double saldoInicial) {
        super(agencia, numero, saldoInicial);
    }

    @Override
    public boolean sacar(double valor) {
        return super.debitar(valor); // sem tarifa
    }
}
