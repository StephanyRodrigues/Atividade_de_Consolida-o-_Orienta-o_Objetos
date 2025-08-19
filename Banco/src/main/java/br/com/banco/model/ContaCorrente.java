
package br.com.banco.model;

    public class ContaCorrente extends ContaBancaria {
    private final double limite;

    public ContaCorrente(String numero, String titular, double limite) {
        super(numero, titular);
        this.limite = limite;
    }

    @Override
    public boolean sacar(double valor) {
        if (valor <= 0) return false;
        if (saldo + limite >= valor) {
            saldo -= valor;
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return "[Corrente] " + super.toString() + " | Limite: " + String.format("%.2f", limite);
    }
}
