package org.jonathan;

public class FuncionarioView {

    FuncionarioService funcionarioService = new FuncionarioService();

    public void imprimirRelatorio(Funcionario f) {
        System.out.println("--- Relatório de Funcionário ---");
        System.out.println("Nome: " + f.getNome());
        System.out.println("Salário Base: R$ " + f.getSalarioBase());
        System.out.println("Salário Líquido Calculado: R$ " + funcionarioService.calcularSalarioLiquido(f.getSalarioBase()));
        System.out.println("--------------------------------");
    }
}
