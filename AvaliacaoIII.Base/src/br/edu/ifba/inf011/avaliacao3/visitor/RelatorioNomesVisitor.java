package br.edu.ifba.inf011.avaliacao3.visitor;

import java.util.ArrayList;
import java.util.List;

import br.edu.ifba.inf011.model.comercial.Episodio;
import br.edu.ifba.inf011.model.comercial.Filme;
import br.edu.ifba.inf011.model.comercial.Pacote;
import br.edu.ifba.inf011.model.comercial.Serie;
import br.edu.ifba.inf011.model.playlist.MP3;
import br.edu.ifba.inf011.model.playlist.Playlist;
import br.edu.ifba.inf011.model.playlist.Video;

/** Extrai nomes, incluindo os agrupamentos e seus elementos internos. */
public class RelatorioNomesVisitor implements PlaylistItemVisitor<List<String>> {
    @Override
    public List<String> visit(Playlist playlist) {
        return juntarFilhos(playlist.getItems().stream().map(item -> item.accept(this)).toList());
    }

    @Override
    public List<String> visit(MP3 mp3) {
        return List.of(mp3.getNome());
    }

    @Override
    public List<String> visit(Video video) {
        return List.of(video.getNome());
    }

    @Override
    public List<String> visit(Filme filme) {
        return List.of(filme.getTitulo());
    }

    @Override
    public List<String> visit(Episodio episodio) {
        return List.of(episodio.getTitulo());
    }

    @Override
    public List<String> visit(Serie serie) {
        List<String> nomes = new ArrayList<>();
        nomes.add(serie.getTitulo());
        nomes.addAll(juntarFilhos(serie.getEpisodios().stream().map(item -> item.accept(this)).toList()));
        return nomes;
    }

    @Override
    public List<String> visit(Pacote pacote) {
        List<String> nomes = new ArrayList<>();
        nomes.add(pacote.getTitulo());
        nomes.addAll(juntarFilhos(pacote.getItens().stream().map(item -> item.accept(this)).toList()));
        return nomes;
    }

    private List<String> juntarFilhos(List<List<String>> grupos) {
        return grupos.stream().flatMap(List::stream).toList();
    }
}
