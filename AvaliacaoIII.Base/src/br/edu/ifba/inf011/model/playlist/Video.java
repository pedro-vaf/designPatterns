package br.edu.ifba.inf011.model.playlist;

import br.edu.ifba.inf011.avaliacao3.visitor.PlaylistItemVisitor;

public class Video implements PlaylistItem {
	
    private final String nome;
    private final double tamanhoMegaBytes;
    private final String link;

    public Video(String nome, double tamanho, String link) { 
        this.nome = nome; 
        this.tamanhoMegaBytes = tamanho; 
        this.link = link;
    }
    
    public double getTamanhoMegaBytes() {
    	return this.tamanhoMegaBytes;
    }

    
    public String getNome() {
    	return this.nome;
    }

	public String getLink() {
		return this.link;
	}

	@Override
	public <R> R accept(PlaylistItemVisitor<R> visitor) {
		return visitor.visit(this);
	}
}
