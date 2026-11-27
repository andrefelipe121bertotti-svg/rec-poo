import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        FilaAtendimento fila = new FilaAtendimento();

        try (Scanner scanner = new Scanner(System.in)) { //cria um novo scanner pra poder ler o que o user digitar
            int opcao = -1;                              // opção é pre determinada ja pra entra no loço

            while (opcao != 0) {
                exibirMenu(); // exibe o desing do meno que ta num metodo de fora.

                try {
                    opcao = Integer.parseInt(scanner.nextLine()); //essa parte cerve para para impedir que o usser digite um numero invalido
                } catch (NumberFormatException e) {
                    System.out.println("Digite um número válido.");
                    continue;
                }

                switch (opcao) { //as opções vão de 1 a 3, e o 0 é pra enserrar o sistema.
                    case 1:
                        cadastrarPaciente(scanner, fila);
                        break;
                    case 2:
                        chamarProximo(fila);
                        break;
                    case 3:
                        verFila(fila);
                        break;
                    case 0:
                        System.out.println("Programa encerrado.");
                        break;
                    default:
                        System.out.println("Opção inválida."); //é a messagem de erro para numeros invalidos
                }
            }
        }
    }

    public static void exibirMenu() { //meu meno que aparace no terminal, sim tem o teste rapido tbm.
        System.out.println("\n--- Fila de atendimento ---");
        System.out.println("1 - Cadastrar paciente");
        System.out.println("2 - Chamar próximo da fila");
        System.out.println("3 - Ver fila");
        System.out.println("0 - Sair");
        System.out.print("Escolha uma opção: ");
    }

    public static void cadastrarPaciente(Scanner scanner, FilaAtendimento fila) { // metodo para cadastra o paciente
        System.out.print("Nome: ");
        String nome = scanner.nextLine().trim();

        if (nome.isEmpty()) {
            System.out.println("O nome não pode ficar vazio."); //isso impede pacientes sem nomes, pena que encerra o programa também.
            return;
        }

        System.out.print("CPF: "); // cadastro do CPF.
        String cpf = scanner.nextLine(); // lera a proxima linha escrita pelo user.

        try {
            fila.validarCpf(cpf); // validara se não tem cpf igual.
        } catch (IllegalArgumentException e) { // se tiver o catch trara a messagem de erro.
            System.out.println(e.getMessage());
            return;
        }

        System.out.print("Telefone: "); // cadastro de telefone presisa de 11 numeros sim o DDD conta.
        String telefone = scanner.nextLine();

        System.out.print("Data de nascimento: "); // cadastro da Data que o paciente nasceu no formato DD/MM/AAAA.
        String dataNascimento = scanner.nextLine();

        int senha = fila.adicionar(nome, cpf, telefone, dataNascimento); //se tudo der certo parecera a mensagem de sucesso logo depois
        System.out.println("Paciente cadastrado com sucesso!");          // a senha do paciente.
        System.out.println("Senha do paciente: " + senha);
    }

    public static void chamarProximo(FilaAtendimento fila) { //chamara o proximo da fila.
        Paciente proximo = fila.chamarProximo();

        if (proximo == null) { //se a fela tiver vazia aparecera a imagem abaixo.
            System.out.println("Não há pacientes na fila.");
        } else { // se tiver, o proximo sera chamado.
            System.out.println("\n--- Chamando paciente ---");
            System.out.println("proxima");
            System.out.println("\nPacientes restantes: " + fila.tamanho());
        }
    }

    public static void verFila(FilaAtendimento fila) { // serve para ver quem ta na fila e quanto tem.
        if (fila.estaVazia()) {
            System.out.println("Nenhum paciente na fila.");
        } else {
            System.out.println("\n--- Fila de pacientes (" + fila.tamanho() + ") ---");
            fila.listar();
        }
    }
}
