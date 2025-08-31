package br.com.banco;

import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        Banco banco = new Banco("Banco Digital");
        Cliente alice = new Cliente("Alice");
        Cliente bob   = new Cliente("Bob");

        Conta cc = new ContaCorrente(alice);
        Conta cp = new ContaPoupanca(bob);

        banco.adicionar(cc);
        banco.adicionar(cp);

        cc.depositar(new BigDecimal("1000.00"));
        cc.transferir(new BigDecimal("250.50"), cp);

        cc.imprimirExtrato();
        cp.imprimirExtrato();
    }
}
