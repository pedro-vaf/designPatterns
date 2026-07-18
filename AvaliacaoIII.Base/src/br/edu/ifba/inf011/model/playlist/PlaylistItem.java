package br.edu.ifba.inf011.model.playlist;

import br.edu.ifba.inf011.avaliacao3.visitor.PlaylistItemVisitor;

public interface PlaylistItem {
	<R> R accept(PlaylistItemVisitor<R> visitor);
}

