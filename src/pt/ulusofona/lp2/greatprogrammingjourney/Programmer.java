package pt.ulusofona.lp2.greatprogrammingjourney;

import java.util.ArrayList;

public class Programmer {

    int id;
    String nome;
    String linguagensFavoritas;
    String cor;
    int posicao;
    String estado;
    boolean isAlive;
    boolean preso;
    int turnoEliminacao;
    ArrayList<Tool> ferramentas;
    ArrayList<Integer> historicoPosicoes;

    public Programmer(int id, String nome, String linguagens, String cor) {
        this.id = id;
        this.nome = nome;
        this.linguagensFavoritas = linguagens;

        if (cor != null && !cor.isEmpty()) {
            this.cor = cor.charAt(0) + cor.substring(1).toLowerCase();
        } else {
            this.cor = cor;
        }

        this.posicao = 1;
        this.estado = "Em Jogo";
        this.isAlive = true;
        this.preso = false;
        this.turnoEliminacao = -1;
        this.ferramentas = new ArrayList<>();
        this.historicoPosicoes = new ArrayList<>();
        this.historicoPosicoes.add(1);
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getLinguagensFavoritas() {
        return linguagensFavoritas;
    }

    public String getCor() {
        return cor;
    }

    public int getPosicao() {
        return posicao;
    }

    public String getEstado() {
        return estado;
    }

    public void setPosicao(int posicao) {
        this.posicao = posicao;
        this.historicoPosicoes.add(posicao);
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public boolean isAlive() {
        return isAlive;
    }

    public void setAlive(boolean alive) {
        this.isAlive = alive;
    }

    public boolean isPreso() {
        return preso;
    }

    public void setPreso(boolean preso) {
        this.preso = preso;
    }

    public int getTurnoEliminacao() {
        return turnoEliminacao;
    }

    public void eliminar(int turnoAtual) {
        this.estado = "Derrotado";
        this.isAlive = false;
        this.turnoEliminacao = turnoAtual;
    }

    public ArrayList<Tool> getFerramentas() {
        return ferramentas;
    }

    public void adicionarFerramenta(Tool tool) {
        if (!possuiFerramenta(tool.getId())) {
            ferramentas.add(tool);
        }
    }

    public boolean possuiFerramenta(int toolId) {
        for (Tool t : ferramentas) {
            if (t.getId() == toolId) {
                return true;
            }
        }
        return false;
    }

    public Tool getFerramentaProtetora(int abyssId) {
        for (Tool t : ferramentas) {
            if (t.protectsAgainst(abyssId)) {
                return t;
            }
        }
        return null;
    }

    public void removerFerramenta(Tool tool) {
        ferramentas.remove(tool);
    }

    public String getFerramentasAsString() {
        if (ferramentas.isEmpty()) {
            return "No tools";
        }
        String result = "";
        for (int i = 0; i < ferramentas.size(); i++) {
            result += ferramentas.get(i).getName();
            if (i < ferramentas.size() - 1) {
                result += "; ";
            }
        }
        return result;
    }

    public ArrayList<Integer> getHistoricoPosicoes() {
        return historicoPosicoes;
    }

    public void setHistoricoPosicoes(ArrayList<Integer> historico) {
        this.historicoPosicoes = historico;
    }
}