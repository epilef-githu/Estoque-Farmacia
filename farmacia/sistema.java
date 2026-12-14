package farmacia;
import java.util.ArrayList;
import java.util.Scanner;

public class sistema {

    // Credenciais
    private static final String USUARIO_CORRETO = "Farmaceutico";
    private static final String SENHA_CORRETA   = "12345";
    private static final int MAX_TENTATIVAS     = 3;

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        // ============ MÓDULO 1: LOGIN ============
        if (!autenticar(teclado)) {
            System.out.println("\nSISTEMA ENCERRADO.");
            teclado.close();
            return;
        }

        // ============ MÓDULO 2: MENU ============
        ArrayList<remedio> lista = new ArrayList<>();
        int opcao = -1;

        while (opcao != 4) {
            System.out.println("\n=========== MENU ===========");
            System.out.println("1 - Incluir Remédio");
            System.out.println("2 - Consultar Remédio");
            System.out.println("3 - Relatório Geral");
            System.out.println("4 - Sair");
            System.out.print("Escolha uma opção: ");

            try {
                opcao = Integer.parseInt(teclado.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Opção inválida! Digite um número.");
                continue;
            }

            switch (opcao) {
                case 1 -> incluirRemedio(teclado, lista);
                case 2 -> consultarRemedio(teclado, lista);
                case 3 -> relatorio(lista);
                case 4 -> System.out.println("\nEncerrando o sistema... Obrigado!");
                default -> System.out.println(" Opção inválida! Tente novamente.");
            }
        }

        teclado.close();
    }

    // ---------- LOGIN ----------
    private static boolean autenticar(Scanner teclado) {
        System.out.println("==================================");
        System.out.println("     ESTOQUE DE REMÉDIOS");
        System.out.println("==================================");

        int tentativas = 0;
        while (tentativas < MAX_TENTATIVAS) {
            System.out.print("\n Usuário: ");
            String usuario = teclado.nextLine();
            System.out.print("Senha: ");
            String senha = teclado.nextLine();

            if (usuario.equals(USUARIO_CORRETO) && senha.equals(SENHA_CORRETA)) {
                System.out.println("\n ACESSO PERMITIDO! Bem-vindo(a)!");
                return true;
            }

            tentativas++;
            int restantes = MAX_TENTATIVAS - tentativas;
            System.out.println(" Usuário ou senha incorretos!");
            if (restantes > 0) {
                System.out.println("Tentativas restantes: " + restantes);
            }
        }
        System.out.println("\n ACESSO BLOQUEADO! Número máximo de tentativas excedido.");
        return false;
    }

    // ---------- INCLUIR ----------
    private static void incluirRemedio(Scanner teclado, ArrayList<remedio> lista) {
        System.out.println("\n--- NOVO REMÉDIO ---");
        System.out.print("Código: ");
        String codigo = teclado.nextLine();

        // Evita duplicidade
        for (remedio r : lista) {
            if (r.getCodigo().equalsIgnoreCase(codigo)) {
                System.out.println("Já existe um remédio com esse código!");
                return;
            }
        }

        System.out.print("Nome: ");
        String nome = teclado.nextLine();
        System.out.print("Lote: ");
        String lote = teclado.nextLine();

        int qtd = 0;
        try {
            System.out.print("Quantidade: ");
            qtd = Integer.parseInt(teclado.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Quantidade inválida. Registrando como 0.");
        }

        double preco = 0;
        try {
            System.out.print("Preço (R$): ");
            preco = Double.parseDouble(teclado.nextLine().replace(",", "."));
        } catch (NumberFormatException e) {
            System.out.println(" Preço inválido. Registrando como 0.00.");
        }

        lista.add(new remedio(codigo, nome, lote, qtd, preco));
        System.out.println(" Remédio cadastrado com sucesso!");
    }

    // ---------- CONSULTAR ----------
    private static void consultarRemedio(Scanner teclado, ArrayList<remedio> lista) {
        System.out.print("\n Digite o código do remédio: ");
        String codigo = teclado.nextLine();

        for (remedio r : lista) {
            if (r.getCodigo().equalsIgnoreCase(codigo)) {
                System.out.println("\n--- REMÉDIO ENCONTRADO ---");
                System.out.println(r);
                return;
            }
        }
        System.out.println(" Nenhum remédio encontrado com esse código.");
    }

    // ---------- RELATÓRIO ----------
    private static void relatorio(ArrayList<remedio> lista) {
        System.out.println("\n=========== RELATÓRIO ===========");
        if (lista.isEmpty()) {
            System.out.println("Nenhum remédio cadastrado.");
            return;
        }

        int totalItens = 0;
        double valorTotal = 0;

        for (remedio r : lista) {
            System.out.println(r);
            totalItens += r.getQuantidade();
            valorTotal += r.getQuantidade() * r.getPreco();
        }

        System.out.println("\n--- RESUMO ---");
        System.out.println("Total de remédios cadastrados : " + lista.size());
        System.out.println("Total de unidades no estoque : " + totalItens);
        System.out.printf ("Valor total do estoque      : R$ %.2f%n", valorTotal);
    }
    
}
