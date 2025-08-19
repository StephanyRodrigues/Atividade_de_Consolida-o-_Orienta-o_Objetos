package br.com.banco.model;


public class ContaPoupanca extends ContaBancaria {
    public ContaPoupanca(String numero, String titular) {
        super(numero, titular);
    }

    @Override
    public boolean sacar(double valor) {
        if (valor <= 0) return false;
        if (saldo >= valor) {
            saldo -= valor;
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return "[Poupança] " + super.toString();
    }
}

