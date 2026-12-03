package school.sptech;

import java.sql.SQLException;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        JogoDAO jogoDAO = new JogoDAO();

        String opcao;

        do {
            System.out.println("""
                    
                    ============================
                          COLEÇÃO DE JOGOS
                    ============================
                    1 - Cadastrar jogo
                    2 - Listar jogos
                    3 - Buscar por título
                    4 - Buscar por gênero
                    0 - Sair
                    ============================
                    """);

            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextLine();

            try {
                switch (opcao) {
                    case "1" -> cadastrarJogo(scanner, jogoDAO);

                    case "2" -> exibirJogos(jogoDAO.listar());

                    case "3" -> {
                        System.out.print("Digite o título: ");
                        String titulo = scanner.nextLine();

                        exibirJogos(jogoDAO.buscarPorTitulo(titulo));
                    }

                    case "4" -> {
                        Genero genero = selecionarGenero(scanner);

                        exibirJogos(jogoDAO.buscarPorGenero(genero));
                    }

                    case "0" ->
                            System.out.println("Sistema encerrado.");

                    default ->
                            System.out.println("Opção inválida.");
                }

            } catch (SQLException e) {
                System.out.println("Erro no banco de dados: "
                        + e.getMessage());

            } catch (IllegalArgumentException e) {
                System.out.println("Dados inválidos. Tente novamente.");
            }

        } while (!opcao.equals("0"));

        scanner.close();
    }

    private static void cadastrarJogo(
            Scanner scanner, JogoDAO jogoDAO
    ) throws SQLException {

        System.out.println("Tipo de jogo:");
        System.out.println("1 - Físico");
        System.out.println("2 - Digital");

        System.out.print("Escolha: ");
        String tipo = scanner.nextLine().trim();

        if (!tipo.equals("1") && !tipo.equals("2")) {
            throw new IllegalArgumentException();
        }

        System.out.print("Título: ");
        String titulo = scanner.nextLine();

        Genero genero = selecionarGenero(scanner);

        System.out.print("Plataforma: ");
        String plataforma = scanner.nextLine();

        System.out.print("Ano de lançamento: ");
        Integer ano = Integer.parseInt(scanner.nextLine());

        System.out.print("Preço: ");
        Double preco = Double.parseDouble(
                scanner.nextLine().replace(",", ".")
        );

        if (titulo.isBlank() || plataforma.isBlank()
                || ano <= 0 || preco < 0
                || !Double.isFinite(preco)) {
            throw new IllegalArgumentException();
        }

        Jogo jogo;

        if (tipo.equals("1")) {

            System.out.print("Tipo de mídia: ");
            String tipoMidia = scanner.nextLine();

            System.out.print("Estado de conservação: ");
            String estadoConservacao = scanner.nextLine();

            if (tipoMidia.isBlank() || estadoConservacao.isBlank()) {
                throw new IllegalArgumentException();
            }

            jogo = new JogoFisico(
                    null,
                    titulo,
                    genero,
                    plataforma,
                    ano,
                    preco,
                    tipoMidia,
                    estadoConservacao
            );

        } else {

            System.out.print("Loja digital: ");
            String lojaDigital = scanner.nextLine();

            System.out.print("Tamanho em GB: ");
            Double tamanhoGB = Double.parseDouble(
                    scanner.nextLine().replace(",", ".")
            );

            if (lojaDigital.isBlank() || tamanhoGB <= 0
                    || !Double.isFinite(tamanhoGB)) {
                throw new IllegalArgumentException();
            }

            jogo = new JogoDigital(
                    null,
                    titulo,
                    genero,
                    plataforma,
                    ano,
                    preco,
                    lojaDigital,
                    tamanhoGB
            );
        }

        jogoDAO.cadastrar(jogo);

        System.out.println("Jogo cadastrado com sucesso!");
    }

    private static Genero selecionarGenero(Scanner scanner) {

        System.out.println("Gêneros disponíveis:");
        System.out.println(Arrays.toString(Genero.values()));

        System.out.print("Gênero: ");

        return Genero.valueOf(
                scanner.nextLine().trim().toUpperCase()
        );
    }

    private static void exibirJogos(List<Jogo> jogos) {

        if (jogos.isEmpty()) {
            System.out.println("Nenhum jogo encontrado.");
            return;
        }

        for (Jogo jogo : jogos) {
            System.out.println(jogo);
        }
    }
}