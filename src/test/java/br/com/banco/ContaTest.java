package br.com.banco;

import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.*;

class ContaTest {

    @Test
    void transferenciaBasica() {
        Conta cc = new ContaCorrente(new Cliente("A"));
        Conta cp = new ContaPoupanca(new Cliente("B"));

        cc.depositar(new BigDecimal("100.00"));
        cc.transferir(new BigDecimal("40.00"), cp);

        assertEquals(new BigDecimal("60.00"), cc.getSaldo());
        assertEquals(new BigDecimal("40.00"), cp.getSaldo());
    }

    @Test
    void saqueComSaldoInsuficienteLancaExcecao() {
        Conta cc = new ContaCorrente(new Cliente("A"));
        cc.depositar(new BigDecimal("10.00"));
        assertThrows(SaldoInsuficienteException.class, () -> cc.sacar(new BigDecimal("10.01")));
    }

    @Test
    void valorInvalidoDisparaExcecao() {
        Conta cc = new ContaCorrente(new Cliente("A"));
        assertThrows(ValorInvalidoException.class, () -> cc.depositar(new BigDecimal("-1.00")));
        assertThrows(ValorInvalidoException.class, () -> cc.depositar(BigDecimal.ZERO));
    }
}
