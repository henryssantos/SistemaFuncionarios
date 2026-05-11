package org.example;

public class Estagiario extends Funcionario implements Pagamento {

    private double bolsa;

    public Estagiario(String nome, double bolsa) {
        super(nome, 0); // estagiário não tem salário base CLT
        this.bolsa = bolsa;
    }

    public double getBolsa() {
        return bolsa;
    }

    public void setBolsa(double bolsa) {
        if (bolsa < 0) {
            System.out.println("Erro: bolsa não pode ser negativa!");
        } else {
            this.bolsa = bolsa;
        }
    }

    @Override
    public double calcularPagamento() {
        return bolsa;
    }
}