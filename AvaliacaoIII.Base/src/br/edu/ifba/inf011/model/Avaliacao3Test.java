package br.edu.ifba.inf011.model;

import br.edu.ifba.inf011.avaliacao1.timeline.builder.CinemaTimelineBuilder;
import br.edu.ifba.inf011.avaliacao1.timeline.builder.Timeline;
import br.edu.ifba.inf011.avaliacao3.builder.PacoteBuilder;
import br.edu.ifba.inf011.avaliacao3.visitor.LarguraBandaVisitor;
import br.edu.ifba.inf011.avaliacao3.visitor.RelatorioNomesVisitor;
import br.edu.ifba.inf011.avaliacao3.visitor.XmlExportVisitor;
import br.edu.ifba.inf011.model.comercial.Filme;
import br.edu.ifba.inf011.model.comercial.Pacote;
import br.edu.ifba.inf011.model.playlist.MP3;
import br.edu.ifba.inf011.model.playlist.Playlist;

/** Testes executaveis sem dependencia externa. */
public class Avaliacao3Test {
    public static void main(String[] args) {
        Timeline timeline = new CinemaTimelineBuilder().reset()
                .addClassAdapterVideo("teste.mov").build();
        int duracao = timeline.getDurationInSeconds();

        Filme filmeA = new Filme("A", 10.0, timeline);
        Filme filmeB = new Filme("B", 20.0, timeline);
        Pacote interno = new PacoteBuilder("Interno").adicionar(filmeA).adicionar(filmeB).build();
        Pacote externo = new PacoteBuilder("Externo").adicionar(interno).adicionar(filmeA).build();

        assertEquals((27.0 + 10.0) * 0.9, externo.getPreco(), 0.0001, "desconto aninhado");
        assertEquals(duracao * 3, externo.getDuracao(), "duracao aninhada");

        Playlist playlist = new Playlist();
        playlist.addItem(externo);
        playlist.addItem(new MP3("Faixa & teste", 100.0));

        assertEquals(duracao * 3 * 1.5 + 100.0,
                playlist.accept(new LarguraBandaVisitor(1.5)), 0.0001, "largura de banda");
        if (!playlist.accept(new RelatorioNomesVisitor()).containsAll(
                java.util.List.of("Externo", "Interno", "A", "B", "Faixa & teste"))) {
            throw new AssertionError("relatorio de nomes incompleto");
        }

        String xml = playlist.accept(new XmlExportVisitor());
        if (!xml.contains("Faixa &amp; teste") || !xml.contains("<pacote titulo=\"Interno\">")) {
            throw new AssertionError("XML incompleto ou sem escape");
        }

        System.out.println("Todos os testes da Avaliacao III passaram.");
    }

    private static void assertEquals(double esperado, double atual, double tolerancia, String cenario) {
        if (Math.abs(esperado - atual) > tolerancia) {
            throw new AssertionError(cenario + ": esperado=" + esperado + ", atual=" + atual);
        }
    }

    private static void assertEquals(int esperado, int atual, String cenario) {
        if (esperado != atual) {
            throw new AssertionError(cenario + ": esperado=" + esperado + ", atual=" + atual);
        }
    }
}
