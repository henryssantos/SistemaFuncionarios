package org.example;

public class CLT extends Funcionario implements Pagamento{
    private double percentualBonus;

    public CLT(String nome, double salarioBase, double percentualBonus) {
        super(nome, salarioBase);
        this.percentualBonus = percentualBonus;
    }

    public double getPercentualBonus() {
        return percentualBonus;
    }

    public void setPercentualBonus(double percentualBonus) {
        this.percentualBonus = percentualBonus;
    }

    @Override
    public double calcularPagamento(){
        double bonus = getSalarioBase() * (percentualBonus / 100);
        return getSalarioBase() + bonus;
    }
}
