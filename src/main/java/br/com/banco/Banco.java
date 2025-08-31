package br.com.banco;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import java.util.ArrayList;
import java.util.List;

@Getter
@RequiredArgsConstructor
public class Banco {
    private final String nome;
    private final List<Conta> contas = new ArrayList<>();

    public void adicionar(Conta conta) {
        contas.add(conta);
    }
}
