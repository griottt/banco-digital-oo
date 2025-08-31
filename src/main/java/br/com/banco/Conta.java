package br.com.banco;

import lombok.Getter;
import java.math.BigDecimal;
import java.math.RoundingMode;

@Getter
public abstract class Conta implements IConta {
    private static final int AGENCIA_PADRAO = 1;
    private static int SEQUENCIAL = 1;

    protected final int agencia;
    protected final int numero;
    protected final Cliente cliente;
    protected BigDecimal saldo;

    protected Conta(Cliente cliente) {
        this.agencia = AGENCIA_PADRAO;
        this.numero = SEQUENCIAL++;
        this.cliente = cliente;
        this.saldo = BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public void depositar(BigDecimal valor) {
        validarValor(valor);
        saldo = saldo.add(valor);
    }

    @Override
    public void sacar(BigDecimal valor) {
        validarValor(valor);
        if (saldo.compareTo(valor) < 0) {
            throw new SaldoInsuficienteException("Saldo insuficiente para saque de R$ " + valor);
        }
        saldo = saldo.subtract(valor);
    }

    @Override
    public void transferir(BigDecimal valor, IConta destino) {
        this.sacar(valor);
        destino.depositar(valor);
    }

    protected void imprimirInfoBasica(String titulo) {
        System.out.println("=== " + titulo + " ===");
        System.out.printf("Titular: %s | Agência: %d | Conta: %d | Saldo: R$ %s%n",
                cliente.getNome(), agencia, numero, saldo.toPlainString());
    }

    private void validarValor(BigDecimal valor) {
        if (valor == null || valor.compareTo(BigDecimal.ZERO) <= 0) {
            throw new ValorInvalidoException("Valor inválido: " + valor);
        }
    }
}
