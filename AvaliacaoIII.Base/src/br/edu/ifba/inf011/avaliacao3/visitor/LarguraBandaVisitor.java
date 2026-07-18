package br.edu.ifba.inf011.avaliacao3.visitor;

import br.edu.ifba.inf011.model.comercial.Episodio;
import br.edu.ifba.inf011.model.comercial.Filme;
import br.edu.ifba.inf011.model.comercial.Pacote;
import br.edu.ifba.inf011.model.comercial.Serie;
import br.edu.ifba.inf011.model.playlist.MP3;
import br.edu.ifba.inf011.model.playlist.Playlist;
import br.edu.ifba.inf011.model.playlist.Video;

/** Calcula o trafego estimado sem colocar essa regra nos elementos. */
public class LarguraBandaVisitor implements PlaylistItemVisitor<Double> {
    private final double megabytesPorSegundo;

    public LarguraBandaVisitor(double megabytesPorSegundo) {
        if (megabytesPorSegundo < 0) {
            throw new IllegalArgumentException("A taxa nao pode ser negativa");
        }
        this.megabytesPorSegundo = megabytesPorSegundo;
    }

    @Override
    public Double visit(Playlist playlist) {
        return playlist.getItems().stream().mapToDouble(item -> item.accept(this)).sum();
    }

    @Override
    public Double visit(MP3 mp3) {
        return mp3.getTamanhoMegaBytes();
    }

    @Override
    public Double visit(Video video) {
        return video.getTamanhoMegaBytes();
    }

    @Override
    public Double visit(Filme filme) {
        return filme.getDuracao() * megabytesPorSegundo;
    }

    @Override
    public Double visit(Episodio episodio) {
        return episodio.getDuracao() * megabytesPorSegundo;
    }

    @Override
    public Double visit(Serie serie) {
        return serie.getEpisodios().stream().mapToDouble(item -> item.accept(this)).sum();
    }

    @Override
    public Double visit(Pacote pacote) {
        return pacote.getItens().stream().mapToDouble(item -> item.accept(this)).sum();
    }
}
