public abstract class Conta {
    private final String agencia;
    private final String numero;
    private double saldo;

    public Conta(String agencia, String numero, double saldoInicial) {
        if (agencia == null || agencia.isBlank()) throw new IllegalArgumentException("Agência inválida");
        if (numero == null || numero.isBlank())   throw new IllegalArgumentException("Número inválido");
        if (saldoInicial < 0)                     throw new IllegalArgumentException("Saldo inicial negativo");
        this.agencia = agencia;
        this.numero = numero;
        this.saldo = saldoInicial;
    }

    public String getAgencia() { return agencia; }
    public String getNumero()  { return numero;  }
    public double getSaldo()   { return saldo;   }

    // Encapsulamento: saldo só muda por métodos da própria classe
    protected boolean debitar(double valor) {
        if (valor <= 0 || valor > saldo) return false;
        this.saldo -= valor;
        return true;
    }

    protected void creditar(double valor) {
        if (valor <= 0) throw new IllegalArgumentException("Depósito inválido");
        this.saldo += valor;
    }

    public void depositar(double valor) { creditar(valor); }

    public abstract boolean sacar(double valor);

    public boolean transferir(Conta destino, double valor) {
        if (destino == null) return false;
        if (this.sacar(valor)) {
            destino.creditar(valor);
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return "%s/%s - Saldo: %.2f".formatted(agencia, numero, saldo);
    }
}
