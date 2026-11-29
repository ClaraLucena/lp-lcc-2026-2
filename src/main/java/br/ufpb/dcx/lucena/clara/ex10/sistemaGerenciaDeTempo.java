package br.ufpb.dcx.lucena.clara.ex10;
import java.util.List;
public interface sistemaGerenciaDeTempo {
    public void cadastrarTarefa(String descricao, String categoria, int tempoEmMinutos);
    public List<Tarefa> pesquisarTarefasDaCategoria(String categoria);
    public List<Tarefa>TarefasQueDuraramMaisDe(int tempoEmMinutos);
    public int calcularTempoTotalDeTarefasDaCategoria(String categoriaTarefa);
    public int calcularTempoTotalDeTarefasComDescricao(String DescricaoTarefa);
    public List<Tarefa> pesquisarTarefasPorDescricao(String descricao);
}