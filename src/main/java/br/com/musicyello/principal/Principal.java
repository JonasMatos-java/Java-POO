package br.com.musicyello.principal;

import br.com.musicyello.calculos.FiltroRecomendado;
import br.com.musicyello.modelos.Musica;
import br.com.musicyello.modelos.Podcast;

public class Principal {
    public static void main(String[] args) {

        FiltroRecomendado filtra = new FiltroRecomendado();
        System.out.println("--------------------------------------------------");
        Musica musica = new Musica();
        musica.setTitulo("Castelo de madeira");
        musica.setArtista("Expressão Ativa");
        musica.setAlbum("O Morro em morte");
        musica.setGenero("Rap");
        musica.setDuracao(4);
        musica.setAnoDeLancamento(2004);
        musica.setReproduzir(2057);
        musica.setCurtidas(205);
        musica.exibirInformacoes();
        filtra.filtra(musica);

        System.out.println("");
        System.out.println("");

        Podcast podcast = new Podcast();
        podcast.setApresentador("Igor Coelho");
        podcast.setNomePodcast("Flow Podcast");
        podcast.setEpisodio(1);
        podcast.setReproduzir(6654);
        podcast.setCurtidas(3266);
        podcast.setDescricao("Com o convidado: Thalles Roberto");
        podcast.exibirInformacoes();
        filtra.filtra(podcast);




    }
}
