package br.edu.ifba.inf011.model.comercial;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import br.edu.ifba.inf011.avaliacao3.visitor.PlaylistItemVisitor;

public class Pacote implements ConteudoComercial {
	public static final double DESCONTO_PADRAO = 0.10;

		private final String titulo;
	    private final List<ConteudoComercial> itens;
	    private final double desconto;
	    
	    public Pacote(String titulo) {
	    	this(titulo, DESCONTO_PADRAO, List.of());
	    }
	    
	    public Pacote(String titulo, List<? extends ConteudoComercial> itens) {
	    	this(titulo, DESCONTO_PADRAO, itens);
	    }

	    public Pacote(String titulo, double desconto, List<? extends ConteudoComercial> itens) {
	    	this.titulo = titulo;
	    	this.desconto = desconto;
	    	this.itens = new ArrayList<>(itens);
	    }
	    
	    public String getTitulo() {
	    	return this.titulo;
	    }
	        
	    public Double getPreco() {
	        double soma = this.itens.stream().mapToDouble(ConteudoComercial::getPreco).sum();
	        return soma * (1 - desconto);
	    }
	        
	    public Integer getDuracao() {
	        return this.itens.stream().mapToInt(ConteudoComercial::getDuracao).sum();
	    }    
	    
		public List<ConteudoComercial> getItens() {
			return Collections.unmodifiableList(itens);
		}

		@Override
		public <R> R accept(PlaylistItemVisitor<R> visitor) {
			return visitor.visit(this);
		}

	}
