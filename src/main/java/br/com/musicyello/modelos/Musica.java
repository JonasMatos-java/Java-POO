package br.com.musicyello.modelos;

import br.com.musicyello.interfaces.Classificavel;

public class Musica extends Audio implements Classificavel {
    private String artista;
    private String album;
    private String genero;

    public String getArtista() {
        return artista;
    }

    public void setArtista(String artista) {
        this.artista = artista;
    }

    public String getAlbum() {
        return album;
    }

    public void setAlbum(String album) {
        this.album = album;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    @Override
    public void exibirInformacoes() {
        System.out.printf("""
                Artista: %s
                Musica: %s
                Duração: %d
                Ano de Lançamento: %d
                Total de Reproduções: %d
                Total de Curtidas: %d
                Album: %s
                Genero:%s
                """,
                artista,
                getTitulo(),
                getDuracao(),
                getAnoDeLancamento(),
                getReproduzir(),
                getCurtidas(),
                album,
                genero);



    }

    @Override
    public int getClassificacao() {
        int classificacao = getCurtidas() / 100;
        if (classificacao > 10) {
            classificacao = 10;
        }
            return classificacao;
    }
}
