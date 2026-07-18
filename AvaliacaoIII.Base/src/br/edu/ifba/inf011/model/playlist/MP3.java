package br.edu.ifba.inf011.model.playlist;

import br.edu.ifba.inf011.avaliacao3.visitor.PlaylistItemVisitor;

public class MP3 implements PlaylistItem {
    private final String nome;
    private final double tamanhoMegaBytes;

    public MP3(String nome, double tamanho) { 
        this.nome = nome; 
        this.tamanhoMegaBytes = tamanho; 
    }
    
    public double getTamanhoMegaBytes() {
    	return this.tamanhoMegaBytes;
    }

    public String getNome() {
    	return this.nome;
    }

	@Override
	public <R> R accept(PlaylistItemVisitor<R> visitor) {
		return visitor.visit(this);
	}
}
