import java.util.List;

public class Main {
    public static void main(String[] args) {
        Cliente cliente = new Cliente("Ana Silva", "111.222.333-44");
        ContaCorrente cc = new ContaCorrente("0001", "12345-6", 1000.00);
        ContaPoupanca cp = new ContaPoupanca("0001", "65432-1", 500.00);

        cliente.adicionarConta(cc);
        cliente.adicionarConta(cp);

        cc.depositar(200.00);
        cp.depositar(100.00);
        cc.sacar(100.00);
        cp.sacar(50.00);
        cc.transferir(cp, 300.00);

        System.out.println("--- Saldos Finais ---");
        for (Conta c : List.of(cc, cp)) {
            System.out.println(c);
        }

        System.out.println("--- Cálculo de Impostos (Conta Corrente) ---");
        CalculadorDeImpostos calc = new CalculadorDeImpostos();
        calc.mostrarImposto(cc);
    }
}
