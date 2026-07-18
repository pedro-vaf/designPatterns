package br.edu.ifba.inf011.model.comercial;

import br.edu.ifba.inf011.model.playlist.PlaylistItem;

/**
 * Component do Composite: contrato comum para itens avulsos e agrupamentos.
 */
public interface ConteudoComercial extends PlaylistItem {
    String getTitulo();
    Double getPreco();
    Integer getDuracao();
}
