package br.ufpb.dcx.lucena.clara.ex16;

public class FuncionarioHorista extends Funcionario {
    private double valorHora;
    private int horasTrabalhadas;

    public FuncionarioHorista(String nome, String cpf, String dataNasciemnto, double salario, int horasTrabalhadas) {
        super(nome, cpf, dataNasciemnto);
        this.valorHora = valorHora;
        this.horasTrabalhadas = horasTrabalhadas;
    }

    @Override
    public double calcularSalario() {
        return 0;
    }

    public int getHorasTrabalhadas() {
        return horasTrabalhadas;
    }
    public void setHorasTrabalhadas(String horasTrabalhadas) {
        this.horasTrabalhadas = Integer.parseInt(horasTrabalhadas);
    }
    public double getValorHora() {
        return valorHora;
    }
    public void setValorHora(double valorHora) {
        this.valorHora = valorHora;
    }
}
