package br.com.banco;

import java.math.BigDecimal;

public interface IConta {
    void depositar(BigDecimal valor);
    void sacar(BigDecimal valor);
    void transferir(BigDecimal valor, IConta destino);
    void imprimirExtrato();
}
