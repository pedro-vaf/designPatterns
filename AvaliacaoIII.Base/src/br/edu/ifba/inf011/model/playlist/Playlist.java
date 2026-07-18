package br.edu.ifba.inf011.model.playlist;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import br.edu.ifba.inf011.avaliacao3.visitor.PlaylistItemVisitor;

public class Playlist implements PlaylistItem {
	
	private List<PlaylistItem> items;
	
	public Playlist() {
		this.items = new ArrayList<PlaylistItem>();
	}
	
	public void addItem(PlaylistItem item) {
		this.items.add(item);
	}
	
	public List<PlaylistItem> getItems() {
		return Collections.unmodifiableList(items);
	}

	@Override
	public <R> R accept(PlaylistItemVisitor<R> visitor) {
		return visitor.visit(this);
	}
}
