import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Cliente {
    private String nome;
    private String cpf;
    private final List<Conta> contas = new ArrayList<>();

    public Cliente(String nome, String cpf) {
        if (nome == null || nome.isBlank()) throw new IllegalArgumentException("Nome inválido");
        if (cpf == null || cpf.isBlank())   throw new IllegalArgumentException("CPF inválido");
        this.nome = nome;
        this.cpf = cpf;
    }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getCpf() { return cpf; }

    public void adicionarConta(Conta conta) {
        if (conta != null) contas.add(conta);
    }

    public List<Conta> getContas() {
        return Collections.unmodifiableList(contas);
    }
}
