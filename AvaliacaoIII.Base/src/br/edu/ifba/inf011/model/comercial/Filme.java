package br.edu.ifba.inf011.model.comercial;

import br.edu.ifba.inf011.avaliacao1.timeline.builder.Timeline;
import br.edu.ifba.inf011.avaliacao3.visitor.PlaylistItemVisitor;

public class Filme implements ConteudoComercial {
	private final String titulo;
    private final Double preco;
    private final Timeline timeline;

	public Filme(String titulo, Double preco, Timeline timeline) {
    	this.titulo = titulo;
        this.preco = preco;
        this.timeline = timeline;
	}
	
    public Double getPreco() {
    	return this.preco; 
    }
    
    public Integer getDuracao() { 
    	return this.timeline.getDurationInSeconds();
    }

	public String getTitulo() {
		return this.titulo;
	}

	@Override
	public <R> R accept(PlaylistItemVisitor<R> visitor) {
		return visitor.visit(this);
	}
}
