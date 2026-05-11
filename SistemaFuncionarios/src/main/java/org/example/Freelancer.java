package org.example;

public class Freelancer extends Funcionario implements Pagamento{

    private int horasTrabalhadas;
    private double valorPorHora;

    public Freelancer(String nome, int horasTrabalhadas, double valorPorHora) {
        super(nome,0);
        this.horasTrabalhadas = horasTrabalhadas;
        this.valorPorHora = valorPorHora;
    }

    public int getHorasTrabalhadas() {
        return horasTrabalhadas;
    }

    public void setHorasTrabalhadas(int horasTrabalhadas) {
        this.horasTrabalhadas = horasTrabalhadas;
    }

    public double getValorPorHora() {
        return valorPorHora;
    }

    public void setValorPorHora(double valorPorHora) {
        this.valorPorHora = valorPorHora;
    }

    @Override
    public double calcularPagamento(){
        return horasTrabalhadas * valorPorHora;
    }

}
