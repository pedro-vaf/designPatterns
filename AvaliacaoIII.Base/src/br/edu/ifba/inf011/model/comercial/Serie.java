package br.edu.ifba.inf011.model.comercial;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import br.edu.ifba.inf011.avaliacao3.visitor.PlaylistItemVisitor;

public class Serie implements ConteudoComercial {
	public static final double DESCONTO_PADRAO = 0.10;

	private final String titulo;
	private final Integer temporada;
    private final List<Episodio> episodios;
    private final double desconto;
    
    public Serie(String titulo, Integer temporada) {
		this(titulo, temporada, DESCONTO_PADRAO, List.of());
    }

    public Serie(String titulo, Integer temporada, double desconto, List<Episodio> episodios) {
		this.titulo = titulo;
		this.temporada = temporada;
		this.desconto = desconto;
		this.episodios = new ArrayList<>(episodios);
    }
    
    public String getTitulo() {
    	return this.titulo;
    }
        
    public Double getPreco() {
        double soma = this.episodios.stream().mapToDouble(Episodio::getPreco).sum();
		return soma * (1 - desconto);
    }
        
	public Integer getDuracao() {
		return this.episodios.stream().mapToInt(Episodio::getDuracao).sum();
    }    
    
    public Integer getTemporada() {
    	return this.temporada;
    }
    

	public List<Episodio> getEpisodios() {
		return Collections.unmodifiableList(episodios);
	}

	@Override
	public <R> R accept(PlaylistItemVisitor<R> visitor) {
		return visitor.visit(this);
	}
}
