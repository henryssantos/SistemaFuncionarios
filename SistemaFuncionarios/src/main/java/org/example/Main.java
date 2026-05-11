package org.example;


public class Main {
    public static void main(String[] args) {

        CLT        ana     = new CLT("Ana Silva", 3000.00, 20);
        Freelancer carlos  = new Freelancer("Carlos Lima", 80, 50.00);
        Estagiario beatriz = new Estagiario("Beatriz Souza", 800.00);

        Pagamento[] funcionarios = { ana, carlos, beatriz };

        System.out.println("====== FOLHA DE PAGAMENTO ======\n");

        for (Pagamento f : funcionarios) {
            Funcionario func = (Funcionario) f;

            System.out.println("Funcionário : " + func.getNome());
            System.out.println("Tipo        : " + f.getClass().getSimpleName());
            System.out.printf ("Pagamento   : R$ %.2f%n", f.calcularPagamento());
            System.out.println("----------------------------------------");
        }

        System.out.println("\n-- Teste de validação --");
        ana.setSalarioBase(-500);
    }
}
