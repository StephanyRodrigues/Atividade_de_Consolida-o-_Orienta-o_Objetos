
package br.com.banco.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Banco {
    private final List<ContaBancaria> contas = new ArrayList<>();

    public void adicionarConta(ContaBancaria conta) {
        if (buscarConta(conta.getNumero()) != null) {
            throw new IllegalArgumentException("Já existe conta com esse número.");
        }
        contas.add(conta);
    }

    public ContaBancaria buscarConta(String numero) {
        for (ContaBancaria c : contas) {
            if (c.getNumero().equals(numero)) return c;
        }
        return null;
    }

    public List<ContaBancaria> listarContas() {
        return Collections.unmodifiableList(contas);
    }

    void consultarSaldo() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
