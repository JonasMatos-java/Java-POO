package br.com.musicyello.modelos;

public class Audio {
    private String titulo;
    private int duracao;
    private int reproduzir;
    private int curtidas;
    private int anoDeLancamento;

    public int getDuracao() {
        return duracao;
    }
    public void setDuracao(int duracao) {
        this.duracao = duracao;
    }
    public int getReproduzir() {
        return reproduzir;
    }
    public void setReproduzir(int reproduzir) {
        this.reproduzir = reproduzir;
    }
    public int getCurtidas() {
        return curtidas;
    }
    public void setCurtidas(int curtidas) {
        this.curtidas = curtidas;
    }
    public int getAnoDeLancamento() {
        return anoDeLancamento;
    }

    public void setAnoDeLancamento(int anoDeLancamento) {
        this.anoDeLancamento = anoDeLancamento;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
    public void exibirInformacoes (){
        System.out.printf("""
                Titulo: %s
                Duração: %d minutos
                Total de Reproduções: %d
                Total de Curtidas: %d
                Ano de Lançamento: %d
                """, titulo, duracao, reproduzir, curtidas, anoDeLancamento);
    }



}
