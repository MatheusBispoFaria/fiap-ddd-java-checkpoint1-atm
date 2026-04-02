import java.util.Scanner;

public class FiapBankATM {

    static double saldo = 0.0;

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String primeiroNome = obterPrimeiroNome(input);
        String senha = obterSenha(input);
        String resultadoLogin = login(primeiroNome, senha, input);
        System.out.println(resultadoLogin);

        if (!resultadoLogin.equals("Acesso Bloqueado!")) {
            sistema(input);
        }

        input.close();
    }

    // função: usuário digita qual das Telas deseja acessar.
    public static void sistema(Scanner input) {

        while (true) {
            int opcao = telaMenu(input);

            switch (opcao) {
                case 1:
                    telaSaldo(input);
                    break;
                case 2:
                    telaDeposito(input);
                    break;
                case 3:
                    telaSaque(input);
                    break;
                case 4:
                    telaSaida();
                    return;
                default:
                    System.out.println("Valor Inválido!");
            }
        }
    }

    // função: Telas (Saldo, Depósito, Saque e Sair)

    public static int telaMenu(Scanner input) {

        System.out.println("\n[ === Menu === ]");
        System.out.println("[1] - Consultar Saldo");
        System.out.println("[2] - Fazer Depósito");
        System.out.println("[3] - Fazer Saque");
        System.out.println("[4] - Sair");
        System.out.print("Digite uma das Opções: ");

        while (!input.hasNextInt()) {
            System.out.println("Digite um Número Válido!");
            input.nextLine();
        }

        int opcao = input.nextInt();
        input.nextLine();
        return opcao;
    }

    public static void telaSaldo(Scanner input) {

        System.out.println("\n[=== Conta Bancária ===]");
        System.out.printf("Saldo Atual: R$ %.2f\n", saldo);

        esperarVoltar(input);
    }

    public static void telaDeposito(Scanner input) {

        System.out.println("\n[=== Conta Bancária ===]");
        System.out.print("Digite um Valor para o Depósito: ");

        if (input.hasNextDouble()) {
            double valor = input.nextDouble();
            input.nextLine();

            if (valor > 0) {
                saldo += valor;
                System.out.println("Depósito Realizado com êxito!");
            } else {
                System.out.println("Erro: Valor inválido!");
            }
        } else {
            System.out.println("Erro: Digite um Número!");
            input.nextLine();
        }

        esperarVoltar(input);
    }

    public static void telaSaque(Scanner input) {

        System.out.println("\n[=== Conta Bancária ===]");
        System.out.print("Digite um valor para o saque: ");

        if (input.hasNextDouble()) {
            double valor = input.nextDouble();
            input.nextLine();

            if (valor > 0 && valor <= saldo) {
                saldo -= valor;
                System.out.println("Saque realizado com sucesso!");
            } else {
                System.out.println("Erro: Saque Inválido!");
            }
        } else {
            System.out.println("Erro: Digite um Número Válido!");
            input.nextLine();
        }

        esperarVoltar(input);
    }

    public static void telaSaida() {
        System.out.println("A FIAP BANK agradece a sua preferência!");
    }

    public static void esperarVoltar(Scanner input) {
        System.out.println("\nPressione ENTER para voltar...");
        input.nextLine();
    }

    // função: login

    public static String obterPrimeiroNome(Scanner input) {
        System.out.println("\n[ === FIAP BANK === ]");
        System.out.println("Nome: ");
        String nome = input.nextLine();

        String semExtremidades = nome.trim();
        return semExtremidades.split(" ")[0];
    }

    public static String obterSenha(Scanner input) {

        System.out.println("Cadastro de Senha Forte\n" +
                "- Requisitos:\n" +
                "- No mínimo 8 Caracteres\n" +
                "- Ao menos um Número\n" +
                "- Ao menos uma Letra Maiúscula\n" +
                "- Ao menos um Caracter Especial\n");

        while (true) {

            System.out.print("Crie uma Senha: ");
            String senha = input.nextLine();

            if (senha.length() < 8) continue;

            boolean num = false, mai = false, esp = false;

            for (char c : senha.toCharArray()) {
                if (Character.isDigit(c)) num = true;
                else if (Character.isUpperCase(c)) mai = true;
                else if ("!@#$%^&*()-_+=?><".contains("" + c)) esp = true;
            }

            if (num && mai && esp) {
                System.out.println("Senha cadastrada com sucesso!");
                return senha;
            }
        }
    }

    public static String login(String nome, String senha, Scanner input) {

        int tentativas = 0;

        System.out.println("\nUsuário: " + nome);

        while (tentativas < 3) {
            System.out.print("Senha: ");
            String s = input.nextLine();

            if (s.equals(senha)) {
                return "\nSeja bem-vindo ao Sistema de Fiap Bank " + nome;
            }

            tentativas++;
            System.out.println("Senha Incorreta!");
        }

        return "Acesso Bloqueado!";
    }
}