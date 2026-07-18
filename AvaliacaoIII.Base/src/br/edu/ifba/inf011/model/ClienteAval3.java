package br.edu.ifba.inf011.model;

import br.edu.ifba.inf011.avaliacao1.timeline.builder.CinemaTimelineBuilder;
import br.edu.ifba.inf011.avaliacao1.timeline.builder.Timeline;
import br.edu.ifba.inf011.avaliacao1.timeline.builder.TimelineBuilder;
import br.edu.ifba.inf011.avaliacao3.builder.PacoteBuilder;
import br.edu.ifba.inf011.avaliacao3.builder.SerieBuilder;
import br.edu.ifba.inf011.avaliacao3.visitor.LarguraBandaVisitor;
import br.edu.ifba.inf011.avaliacao3.visitor.RelatorioNomesVisitor;
import br.edu.ifba.inf011.avaliacao3.visitor.XmlExportVisitor;
import br.edu.ifba.inf011.model.comercial.Episodio;
import br.edu.ifba.inf011.model.comercial.Filme;
import br.edu.ifba.inf011.model.comercial.Pacote;
import br.edu.ifba.inf011.model.comercial.Serie;
import br.edu.ifba.inf011.model.playlist.MP3;
import br.edu.ifba.inf011.model.playlist.Playlist;

public class ClienteAval3 {
    public void run() {
        TimelineBuilder builder = new CinemaTimelineBuilder();
        Timeline cinemaTimeline = builder.reset().addClassAdapterVideo("MainShot_4K.mov").build();

        Pacote trilogiaMatrix = new PacoteBuilder("Trilogia Matrix")
                .adicionar(new Filme("Matrix", 20.0, cinemaTimeline))
                .adicionar(new Filme("Matrix Reloaded", 25.0, cinemaTimeline))
                .adicionar(new Filme("Matrix Revolutions", 15.0, cinemaTimeline))
                .build();

        Serie blackMirror = new SerieBuilder("Black Mirror", 1)
                .adicionar(new Episodio("The National Anthem", 8.0, 1, cinemaTimeline))
                .adicionar(new Episodio("Fifteen Million Merits", 8.0, 2, cinemaTimeline))
                .build();

        Pacote superColecao = new PacoteBuilder("Colecao Sci-Fi")
                .adicionar(trilogiaMatrix)
                .adicionar(blackMirror)
                .adicionar(new Filme("Blade Runner", 18.0, cinemaTimeline))
                .build();

        System.out.println("Preco da Super Colecao: " + superColecao.getPreco());
        System.out.println("Duracao da Super Colecao: " + superColecao.getDuracao());

        Playlist playlist = new Playlist();
        playlist.addItem(superColecao);
        playlist.addItem(new MP3("Son Of A Gun", 1000));

        double largura = playlist.accept(new LarguraBandaVisitor(1.5));
        System.out.println("Consumo de Largura de Banda: " + largura);
        System.out.println("Elementos: " + playlist.accept(new RelatorioNomesVisitor()));

        String xml = playlist.accept(new XmlExportVisitor());
        System.out.println(xml);
    }

    public static void main(String[] args) {
        new ClienteAval3().run();
    }
}
