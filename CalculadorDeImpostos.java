public class CalculadorDeImpostos {
    public void mostrarImposto(Tributavel t) {
        double valor = t.getValorImposto();
        System.out.printf("Imposto devido: R$ %.2f%n", valor);
    }
}
