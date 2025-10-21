package pt.ulusofona.lp2.greatprogrammingjourney;

import javax.swing.*;
import java.util.*;

public class GameManager {

    ArrayList<Programmer> jogadores;
    int contadorTurnos;
    int indiceJogadorAtual;
    int worldSize;

    public GameManager() {
        jogadores = null;
        contadorTurnos = 0;
        indiceJogadorAtual = 0;
        worldSize = 0;
    }

    public boolean createInitialBoard(String[][] playerInfo, int worldSize) {
        if (playerInfo == null || playerInfo.length == 0) {
            return false;
        }

        if (playerInfo.length < 2 || playerInfo.length > 4) {
            return false;
        }

        for (String[] jogador : playerInfo) {
            if (jogador == null || jogador.length != 4) {
                return false;
            }
        }

        for (String[] jogador : playerInfo) {
            if (jogador[0] == null || jogador[1] == null ||
                    jogador[2] == null || jogador[3] == null) {
                return false;
            }
        }

        Set<Integer> idsUnicos = new HashSet<>();
        for (String[] jogador : playerInfo) {
            try {
                int id = Integer.parseInt(jogador[0].trim());
                if (id < 1 || !idsUnicos.add(id)) {
                    return false;
                }
            } catch (NumberFormatException e) {
                return false;
            }
        }

        Set<String> nomesUnicos = new HashSet<>();
        for (String[] jogador : playerInfo) {
            String nome = jogador[1].trim();
            if (nome.isEmpty() || !nomesUnicos.add(nome)) {
                return false;
            }
        }

        for (String[] jogador : playerInfo) {
            String linguagens = jogador[2].trim();
            if (linguagens.isEmpty()) {
                return false;
            }
        }

        Set<String> coresValidas = Set.of("BLUE", "GREEN", "PURPLE", "BROWN");
        Set<String> coresUsadas = new HashSet<>();
        for (String[] jogador : playerInfo) {
            String cor = jogador[3].trim();
            if (cor.isEmpty() || !coresValidas.contains(cor) || !coresUsadas.add(cor)) {
                return false;
            }
        }

        if (worldSize <= 0) {
            return false;
        }

        if (worldSize < 2 * playerInfo.length) {
            return false;
        }

        this.worldSize = worldSize;
        this.contadorTurnos = 0;
        this.indiceJogadorAtual = 0;
        this.jogadores = new ArrayList<>();

        for (String[] info : playerInfo) {
            int id = Integer.parseInt(info[0].trim());
            String nome = info[1].trim();
            String linguagens = info[2].trim();
            String cor = info[3].trim();

            Programmer p = new Programmer(id, nome, linguagens, cor);
            jogadores.add(p);
        }

        jogadores.sort((p1, p2) -> Integer.compare(p1.getId(), p2.getId()));

        return true;
    }

    public int getCurrentPlayerID() {
        if (jogadores == null || jogadores.isEmpty()) {
            return -1;
        }

        return jogadores.get(indiceJogadorAtual).getId();
    }

    public boolean moveCurrentPlayer(int nrSpaces) {
        if (jogadores == null || jogadores.isEmpty()) {
            return false;
        }

        if (nrSpaces < 1 || nrSpaces > 6) {
            return false;
        }

        if (gameIsOver()) {
            return false;
        }

        Programmer jogadorAtual = jogadores.get(indiceJogadorAtual);

        int novaPosicao = jogadorAtual.getPosicao() + nrSpaces;

        if (novaPosicao > worldSize) {
            int excesso = novaPosicao - worldSize;
            novaPosicao = worldSize - excesso;

            if (novaPosicao < 1) {
                novaPosicao = 1;
            }
        }

        jogadorAtual.setPosicao(novaPosicao);

        contadorTurnos++;
        avancarProximoJogador();

        return true;
    }

    public boolean gameIsOver() {
        if (jogadores == null || jogadores.isEmpty()) {
            return false;
        }

        for (Programmer p : jogadores) {
            if (p.getPosicao() >= worldSize) {
                return true;
            }
        }

        return false;
    }

    void avancarProximoJogador() {
        indiceJogadorAtual++;
        if (indiceJogadorAtual >= jogadores.size()) {
            indiceJogadorAtual = 0;
        }
    }

    public JPanel getAuthorsPanel() {
        return null;
    }

    public HashMap<String, String> customizeBoard() {
        return new HashMap<>();
    }
}