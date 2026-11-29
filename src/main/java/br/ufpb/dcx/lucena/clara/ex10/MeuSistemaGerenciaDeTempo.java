package br.ufpb.dcx.lucena.clara.ex10;

import java.awt.*;
import java.util.ArrayList;

public class MeuSistemaGerenciaDeTempo implements sistemaGerenciaDeTempo {
    private List<Tarefa> tarefas;
    public void MeuSistemaGerenciaDeTempo(){
        this.tarefas = new ArrayList<>();
    }
    public int casdastraTarefa(String descricao, String categoria, int tempoEmMinutos){
        return 0;
    }

    @Override
    public List<Tarefa> pesquisarTarefasDaCategoria(String categoria) {

    }
}
