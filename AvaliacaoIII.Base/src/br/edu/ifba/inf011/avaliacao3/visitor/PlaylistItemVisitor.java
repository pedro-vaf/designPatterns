package br.edu.ifba.inf011.avaliacao3.visitor;

import br.edu.ifba.inf011.model.comercial.Episodio;
import br.edu.ifba.inf011.model.comercial.Filme;
import br.edu.ifba.inf011.model.comercial.Pacote;
import br.edu.ifba.inf011.model.comercial.Serie;
import br.edu.ifba.inf011.model.playlist.MP3;
import br.edu.ifba.inf011.model.playlist.Playlist;
import br.edu.ifba.inf011.model.playlist.Video;

/** Visitor com retorno tipado para as operacoes analiticas da playlist. */
public interface PlaylistItemVisitor<R> {
    R visit(Playlist playlist);
    R visit(MP3 mp3);
    R visit(Video video);
    R visit(Filme filme);
    R visit(Episodio episodio);
    R visit(Serie serie);
    R visit(Pacote pacote);
}
