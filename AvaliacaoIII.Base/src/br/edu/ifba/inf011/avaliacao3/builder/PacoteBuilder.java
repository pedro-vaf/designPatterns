package br.edu.ifba.inf011.avaliacao3.builder;

import java.util.ArrayList;
import java.util.List;

import br.edu.ifba.inf011.model.comercial.ConteudoComercial;
import br.edu.ifba.inf011.model.comercial.Pacote;

/** Builder dos pacotes promocionais. */
public class PacoteBuilder {
    private final String titulo;
    private final List<ConteudoComercial> itens = new ArrayList<>();
    private double desconto = Pacote.DESCONTO_PADRAO;

    public PacoteBuilder(String titulo) {
        this.titulo = titulo;
    }

    public PacoteBuilder adicionar(ConteudoComercial item) {
        itens.add(item);
        return this;
    }

    public PacoteBuilder comDesconto(double desconto) {
        if (desconto < 0 || desconto > 1) {
            throw new IllegalArgumentException("O desconto deve estar entre 0 e 1");
        }
        this.desconto = desconto;
        return this;
    }

    public Pacote build() {
        if (itens.isEmpty()) {
            throw new IllegalStateException("Um pacote precisa ter ao menos um item");
        }
        return new Pacote(titulo, desconto, itens);
    }
}
