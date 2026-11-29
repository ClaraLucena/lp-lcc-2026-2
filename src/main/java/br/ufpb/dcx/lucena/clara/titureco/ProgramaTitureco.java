
package br.ufpb.dcx.lucena.clara.titureco;

import java.util.List;
import java.util.Scanner;

public class ProgramaTitureco {

    public static void main(String[] args) {

        Scanner leitor = new Scanner(System.in);
        TiturecoInterface sistema = new TiturecoList();

        int opcao = 0;

        while (opcao != 5) {

            System.out.println("\n===== MENU TITURECO =====");
            System.out.println("1 - Cadastrar Atrativo");
            System.out.println("2 - Pesquisar Atrativos da Cidade");
            System.out.println("3 - Listar Todos os Atrativos");
            System.out.println("4 - Apagar Atrativo");
            System.out.println("5 - Sair");
            System.out.print("Escolha uma opção: ");

            try {
                opcao = Integer.parseInt(leitor.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Digite um número válido.");
                continue;
            }

            switch (opcao) {

                case 1:
                    System.out.print("Nome: ");
                    String nome = leitor.nextLine();

                    System.out.print("Latitude: ");
                    double latitude = Double.parseDouble(
                            leitor.nextLine().replace(",", "."));

                    System.out.print("Longitude: ");
                    double longitude = Double.parseDouble(
                            leitor.nextLine().replace(",", "."));

                    System.out.print("Como chegar: ");
                    String comoChegar = leitor.nextLine();

                    System.out.print("Cidade: ");
                    String cidade = leitor.nextLine();

                    System.out.print("Estado: ");
                    String estado = leitor.nextLine();

                    System.out.print("É uma praia? (s/n): ");
                    String resposta = leitor.nextLine();

                    AtrativoTuristico atrativo;

                    if (resposta.equalsIgnoreCase("s")) {

                        System.out.print("Própria para banho? (s/n): ");
                        boolean banho = leitor.nextLine()
                                .equalsIgnoreCase("s");

                        System.out.print("Perigo de tubarão? (s/n): ");
                        boolean tubarao = leitor.nextLine()
                                .equalsIgnoreCase("s");

                        System.out.print("Tipo de orla: ");
                        String tipoOrla = leitor.nextLine();

                        atrativo = new Praia(
                                nome, latitude, longitude,
                                comoChegar, cidade, estado,
                                banho, tubarao, tipoOrla);

                    } else {
                        atrativo = new AtrativoTuristico(
                                nome, latitude, longitude,
                                comoChegar, cidade, estado);
                    }

                    if (sistema.cadastrarAtrativo(atrativo)) {
                        System.out.println("Atrativo cadastrado com sucesso!");
                    } else {
                        System.out.println("Atrativo já cadastrado ou inválido.");
                    }
                    break;

                case 2:
                    System.out.print("Digite a cidade: ");
                    String cidadePesquisa = leitor.nextLine();

                    System.out.print("Digite o estado: ");
                    String estadoPesquisa = leitor.nextLine();

                    List<AtrativoTuristico> encontrados =
                            sistema.pesquisaAtrativosDaCidade(
                                    cidadePesquisa, estadoPesquisa);

                    if (encontrados.isEmpty()) {
                        System.out.println("Nenhum atrativo encontrado.");
                    } else {
                        for (AtrativoTuristico a : encontrados) {
                            System.out.println(a.getNome() + " - "
                                    + a.getCidade() + "/" + a.getEstado());
                        }
                    }
                    break;

                case 3:
                    List<AtrativoTuristico> todos = sistema.getAtrativos();

                    if (todos.isEmpty()) {
                        System.out.println("Nenhum atrativo cadastrado.");
                    } else {
                        for (AtrativoTuristico a : todos) {
                            System.out.println(a.getNome() + " - "
                                    + a.getCidade() + "/" + a.getEstado());
                        }
                    }
                    break;

                case 4:
                    System.out.print("Nome do atrativo: ");
                    String nomeApagar = leitor.nextLine();

                    System.out.print("Cidade: ");
                    String cidadeApagar = leitor.nextLine();

                    System.out.print("Estado: ");
                    String estadoApagar = leitor.nextLine();

                    boolean apagou = sistema.apagarAtrativo(
                            nomeApagar, cidadeApagar, estadoApagar);

                    if (apagou) {
                        System.out.println("Atrativo apagado com sucesso!");
                    } else {
                        System.out.println("Atrativo não encontrado.");
                    }
                    break;

                case 5:
                    System.out.println("Encerrando o programa...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
        }

        leitor.close();
    }
}
