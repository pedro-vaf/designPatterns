package br.edu.ifba.inf011.avaliacao3.visitor;

import java.util.stream.Collectors;

import br.edu.ifba.inf011.model.comercial.Episodio;
import br.edu.ifba.inf011.model.comercial.Filme;
import br.edu.ifba.inf011.model.comercial.Pacote;
import br.edu.ifba.inf011.model.comercial.Serie;
import br.edu.ifba.inf011.model.playlist.MP3;
import br.edu.ifba.inf011.model.playlist.Playlist;
import br.edu.ifba.inf011.model.playlist.Video;

/** Exporta a estrutura completa, mantendo a regra de XML fora do dominio. */
public class XmlExportVisitor implements PlaylistItemVisitor<String> {
    @Override
    public String visit(Playlist playlist) {
        return envolver("playlist", "", filhos(playlist));
    }

    @Override
    public String visit(MP3 mp3) {
        return elementoVazio("mp3", "nome=\"" + escapar(mp3.getNome()) + "\"");
    }

    @Override
    public String visit(Video video) {
        return elementoVazio("video", "nome=\"" + escapar(video.getNome())
                + "\" link=\"" + escapar(video.getLink()) + "\"");
    }

    @Override
    public String visit(Filme filme) {
        return elementoVazio("filme", "titulo=\"" + escapar(filme.getTitulo()) + "\"");
    }

    @Override
    public String visit(Episodio episodio) {
        return elementoVazio("episodio", "titulo=\"" + escapar(episodio.getTitulo())
                + "\" numero=\"" + episodio.getNumero() + "\"");
    }

    @Override
    public String visit(Serie serie) {
        String atributos = "titulo=\"" + escapar(serie.getTitulo()) + "\" temporada=\""
                + serie.getTemporada() + "\"";
        String conteudo = serie.getEpisodios().stream().map(item -> item.accept(this)).collect(Collectors.joining());
        return envolver("serie", atributos, conteudo);
    }

    @Override
    public String visit(Pacote pacote) {
        String atributos = "titulo=\"" + escapar(pacote.getTitulo()) + "\"";
        String conteudo = pacote.getItens().stream().map(item -> item.accept(this)).collect(Collectors.joining());
        return envolver("pacote", atributos, conteudo);
    }

    private String filhos(Playlist playlist) {
        return playlist.getItems().stream().map(item -> item.accept(this)).collect(Collectors.joining());
    }

    private String elementoVazio(String tag, String atributos) {
        return "<" + tag + " " + atributos + "/>\n";
    }

    private String envolver(String tag, String atributos, String conteudo) {
        String espaco = atributos.isEmpty() ? "" : " " + atributos;
        return "<" + tag + espaco + ">\n" + conteudo + "</" + tag + ">\n";
    }

    private String escapar(String valor) {
        return valor.replace("&", "&amp;")
                .replace("\"", "&quot;")
                .replace("<", "&lt;")
                .replace(">", "&gt;");
    }
}
