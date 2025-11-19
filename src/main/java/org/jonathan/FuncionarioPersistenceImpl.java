package org.jonathan;

public class FuncionarioPersistenceImpl implements FuncionarioPersistence{

    public void salvarNoBancoDeDados(Funcionario f) {
        // Simula a lógica de conexão e escrita no banco
        System.out.println("Funcionario " + f.getNome() + " salvo no banco de dados.");
        // ... (código JDBC ou JPA aqui)
    }
}
