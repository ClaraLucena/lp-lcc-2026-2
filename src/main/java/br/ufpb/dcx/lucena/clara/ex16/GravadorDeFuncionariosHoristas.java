package br.ufpb.dcx.lucena.clara.ex16;

import java.io.*;
import java.util.ArrayList;

public class GravadorDeFuncionariosHoristas {

    private String arquivo = "funcionariosHoristas.txt";

    public ArrayList<FuncionarioHorista> lerFuncionarios() throws IOException {

        ArrayList<FuncionarioHorista> funcionarios = new ArrayList<>();

        BufferedReader leitor = new BufferedReader(new FileReader(arquivo));

        String linha;

        while ((linha = leitor.readLine()) != null) {

            String[] dados = linha.split(";");

            String nome = dados[0];
            String cpf = dados[1];
            String dataNascimento = dados[2];
            double valorHora = Double.parseDouble(dados[3]);
            int horasTrabalhadas = Integer.parseInt(dados[4]);

            FuncionarioHorista funcionario = new FuncionarioHorista(nome, cpf, dataNascimento, valorHora, horasTrabalhadas);

            funcionarios.add(funcionario);
        }

        leitor.close();

        return funcionarios;
    }

    public void gravarFuncionarios(ArrayList<FuncionarioHorista> funcionarios) throws IOException {

        BufferedWriter escritor = new BufferedWriter(new FileWriter(arquivo));

        for (FuncionarioHorista f : funcionarios) {

            escritor.write(f.getNome() + ";" + f.getCpf() + ";" + f.getDataNascimento() + ";" + f.getValorHora() + ";" + f.getHorasTrabalhadas());

            escritor.newLine();
        }

        escritor.close();
    }
}