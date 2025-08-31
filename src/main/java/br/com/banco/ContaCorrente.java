package br.com.banco;

public class ContaCorrente extends Conta {
    public ContaCorrente(Cliente cliente) {
        super(cliente);
    }

    @Override
    public void imprimirExtrato() {
        imprimirInfoBasica("Extrato Conta Corrente");
    }
}
