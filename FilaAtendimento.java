import java.util.ArrayList;
import java.util.List;

public class FilaAtendimento {
    private static final int TAMANHO_CPF = 11;

    private final List<Paciente> fila = new ArrayList<>();
    private int proximaSenha = 1;

    // Valida o CPF: precisa ter 11 numeros e nao pode estar repetido na fila.
    // Lanca IllegalArgumentException se for invalido.
    public void validarCpf(String cpf) {
        String cpfLimpo = somenteNumeros(cpf);

        if (cpfLimpo.length() != TAMANHO_CPF) {
            throw new IllegalArgumentException("CPF inválido. Ele precisa ter 11 números.");
        }
        if (cpfJaCadastrado(cpfLimpo)) {
            throw new IllegalArgumentException("Já existe um paciente na fila com esse CPF.");
        }
    }

    // Adiciona o paciente no final da fila e devolve a senha dele
    public int adicionar(String nome, String cpf, String telefone, String dataNascimento) {
        validarCpf(cpf);

        Paciente paciente = new Paciente(nome, somenteNumeros(cpf), telefone, dataNascimento, proximaSenha);
        fila.add(paciente);
        return proximaSenha++;
    }

    // Obs: também é possível implementar isso com Queue (LinkedList),
    // que é mais apropriada para filas de atendimento por causa do poll(),
    // que já remove e retorna o primeiro elemento.
    //
    // Tira o primeiro da fila (FIFO). Retorna null se a fila estiver vazia
    public Paciente chamarProximo() {
        return fila.isEmpty() ? null : fila.remove(0);
    }

    public boolean estaVazia() {
        return fila.isEmpty();
    }

    public int tamanho() {
        return fila.size();
    }

    // Verifica se o CPF ja esta na fila, ignorando pontos e tracos
    public boolean cpfJaCadastrado(String cpf) {
        String cpfLimpo = somenteNumeros(cpf);

        for (Paciente paciente : fila) {
            if (paciente.getCpf().equals(cpfLimpo)) {
                return true;
            }
        }
        return false;
    }

    public void listar() { // meto do para que ver os pacientes da lista.
        for (Paciente paciente : fila) {
            System.out.println("\n" + paciente);
        }
    }

    private String somenteNumeros(String texto) { //metodo auxiliar para que só seja aceito numeros.
        return texto.replaceAll("\\D", "");
    }
}
