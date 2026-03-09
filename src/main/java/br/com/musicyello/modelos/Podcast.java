package br.com.musicyello.modelos;

import br.com.musicyello.interfaces.Classificavel;

public class Podcast extends Audio implements Classificavel {
    private String apresentador;
    private String nomePodcast;
    private String descricao;
    private int episodio;

    public String getApresentador() {
        return apresentador;
    }

    public void setApresentador(String apresentador) {
        this.apresentador = apresentador;
    }

    public String getNomePodcast() {
        return nomePodcast;
    }

    public void setNomePodcast(String nomePodcast) {
        this.nomePodcast = nomePodcast;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public int getEpisodio() {
        return episodio;
    }

    public void setEpisodio(int episodio) {
        this.episodio = episodio;
    }


    @Override
    public void exibirInformacoes() {
        System.out.printf("""
                Podcast: %s
                Apresentador: %s
                Episodio: %d
                Total de Reproduções: %d
                Total de Curtidas: %d
                %s                
                """, nomePodcast, apresentador, episodio, getReproduzir(), getCurtidas(), descricao );
    }

    @Override
    public int getClassificacao() {
        int classificacao = getReproduzir() / 1000;
        if(classificacao > 10){
            classificacao = 10;
        }
        return classificacao;
    }
}
