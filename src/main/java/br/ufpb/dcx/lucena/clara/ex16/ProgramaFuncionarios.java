package br.ufpb.dcx.lucena.clara.ex16;

import java.util.ArrayList;
import java.util.Scanner;
import java.io.IOException;

public class ProgramaFuncionarios {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        GravadorDeFuncionariosHoristas gravador =
                new GravadorDeFuncionariosHoristas();

        ArrayList<FuncionarioHorista> funcionarios =
                new ArrayList<>();

        try {
            funcionarios = gravador.lerFuncionarios();

        } catch (IOException e) {
            System.out.println("Erro ao ler o arquivo.");
        }

        for (FuncionarioHorista f : funcionarios) {
            System.out.println(f);
        }

        System.out.println("Cadastrar novo funcionário:");

        System.out.println("Nome:");
        String nome = teclado.nextLine();

        System.out.println("CPF:");
        String cpf = teclado.nextLine();

        System.out.println("Data de nascimento:");
        String dataNascimento = teclado.nextLine();

        System.out.println("Valor da hora:");
        double valorHora = teclado.nextDouble();

        System.out.println("Horas trabalhadas:");
        int horasTrabalhadas = teclado.nextInt();

        FuncionarioHorista funcionario = new FuncionarioHorista(
                nome, cpf, dataNascimento,
                valorHora, horasTrabalhadas);

        funcionarios.add(funcionario);

        try {
            gravador.gravarFuncionarios(funcionarios);

            System.out.println("Funcionários salvos com sucesso!");

        } catch (IOException e) {
            System.out.println("Erro ao gravar o arquivo.");
        }

        teclado.close();
    }
}