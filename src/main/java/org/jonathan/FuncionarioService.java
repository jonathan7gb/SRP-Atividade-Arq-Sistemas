package org.jonathan;

public class FuncionarioService {

    public double calcularSalarioLiquido(double salarioBase) {
        if (salarioBase > 5000.00) {
            return salarioBase * 0.90; // 10% de imposto
        } else {
            return salarioBase * 0.95; // 5% de imposto
        }
    }
}
