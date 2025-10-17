package pt.ulusofona.lp2.greatprogrammingjourney;

public class Programmer {

    int id;
    String nome;
    String linguagensFavoritas;
    String cor;
    int posicao;
    String estado;

    public Programmer(int id, String nome, String linguagens, String cor) {
        this.id = id;
        this.nome = nome;
        this.linguagensFavoritas = linguagens;
        this.cor = cor;
        this.posicao = 1;
        this.estado = "Em Jogo";
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }
}