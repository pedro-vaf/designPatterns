package br.edu.ifba.inf011.avaliacao3.builder;

import java.util.ArrayList;
import java.util.List;

import br.edu.ifba.inf011.model.comercial.Episodio;
import br.edu.ifba.inf011.model.comercial.Serie;

/** Builder que evita construtores extensos ao montar uma temporada. */
public class SerieBuilder {
    private final String titulo;
    private final int temporada;
    private final List<Episodio> episodios = new ArrayList<>();
    private double desconto = Serie.DESCONTO_PADRAO;

    public SerieBuilder(String titulo, int temporada) {
        this.titulo = titulo;
        this.temporada = temporada;
    }

    public SerieBuilder adicionar(Episodio episodio) {
        episodios.add(episodio);
        return this;
    }

    public SerieBuilder comDesconto(double desconto) {
        if (desconto < 0 || desconto > 1) {
            throw new IllegalArgumentException("O desconto deve estar entre 0 e 1");
        }
        this.desconto = desconto;
        return this;
    }

    public Serie build() {
        if (episodios.isEmpty()) {
            throw new IllegalStateException("Uma serie precisa ter ao menos um episodio");
        }
        return new Serie(titulo, temporada, desconto, episodios);
    }
}
