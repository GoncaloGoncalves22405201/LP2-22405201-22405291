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
            if (jogador == null || (jogador.length != 4 && jogador.length != 5)) {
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
            String cor = jogador[3].trim().toUpperCase();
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
        this.contadorTurnos = 1;
        this.indiceJogadorAtual = 0;
        this.jogadores = new ArrayList<>();

        for (String[] info : playerInfo) {
            int id = Integer.parseInt(info[0].trim());
            String nome = info[1].trim();
            String linguagens = info[2].trim();
            String cor = info[3].trim().toUpperCase();

            Programmer p = new Programmer(id, nome, linguagens, cor);

            if (info.length == 5) {
                try {
                    int posicao = Integer.parseInt(info[4].trim());
                    if (posicao >= 1 && posicao <= worldSize) {
                        p.setPosicao(posicao);
                    }
                } catch (NumberFormatException e) {
                    // posicao invalida ignorada
                }
            }

            jogadores.add(p);
        }

        jogadores.sort((p1, p2) -> Integer.compare(p1.getId(), p2.getId()));

        return true;
    }

    public String getImagePng(int nrSquare) {
        if (worldSize == 0) {
            return null;
        }

        if (nrSquare < 1 || nrSquare > worldSize) {
            return null;
        }

        if (nrSquare == worldSize) {
            return "glory.png";
        }

        return null;
    }

    public String[] getProgrammerInfo(int id) {
        if (jogadores == null || jogadores.isEmpty()) {
            return new String[]{"0", "", "", "", "1"};
        }

        Programmer prog = encontrarJogadorPorId(id);
        if (prog == null) {
            return null;
        }

        String[] info = new String[5];
        info[0] = String.valueOf(prog.getId());
        info[1] = prog.getNome();

        String[] linguagensArray = prog.getLinguagensFavoritas().split(";");
        Arrays.sort(linguagensArray);
        String linguagensOrdenadas = "";
        for (int i = 0; i < linguagensArray.length; i++) {
            linguagensOrdenadas += linguagensArray[i];
            if (i < linguagensArray.length - 1) {
                linguagensOrdenadas += ";";
            }
        }
        info[2] = linguagensOrdenadas;
        info[3] = prog.getCor();
        info[4] = String.valueOf(prog.getPosicao());

        return info;
    }

    public String getProgrammerInfoAsStr(int id) {
        if (jogadores == null || jogadores.isEmpty()) {
            return null;
        }

        Programmer prog = encontrarJogadorPorId(id);
        if (prog == null) {
            return null;
        }

        String[] linguagensArray = prog.getLinguagensFavoritas().split(";");
        Arrays.sort(linguagensArray);
        String linguagensFormatadas = "";
        for (int i = 0; i < linguagensArray.length; i++) {
            linguagensFormatadas += linguagensArray[i];
            if (i < linguagensArray.length - 1) {
                linguagensFormatadas += "; ";
            }
        }

        return prog.getId() + " | " + prog.getNome() + " | " +
                prog.getPosicao() + " | " + linguagensFormatadas + " | " +
                prog.getEstado();
    }

    public String[] getSlotInfo(int position) {
        if (jogadores == null || jogadores.isEmpty()) {
            return new String[]{"", null};
        }

        if (position < 1 || position > worldSize) {
            return new String[]{"", null};
        }

        ArrayList<Integer> idsNaPosicao = new ArrayList<>();
        for (Programmer p : jogadores) {
            if (p.getPosicao() == position) {
                idsNaPosicao.add(p.getId());
            }
        }

        Collections.sort(idsNaPosicao);

        String[] resultado = new String[2];

        if (idsNaPosicao.isEmpty()) {
            resultado[0] = "";
        } else {
            String idsStr = "";
            for (int i = 0; i < idsNaPosicao.size(); i++) {
                idsStr += idsNaPosicao.get(i);
                if (i < idsNaPosicao.size() - 1) {
                    idsStr += ",";
                }
            }
            resultado[0] = idsStr;
        }

        if (position == worldSize) {
            resultado[1] = "glory.png";
        } else {
            resultado[1] = null;
        }

        return resultado;
    }

    public int getCurrentPlayerID() {
        if (jogadores == null || jogadores.isEmpty()) {
            return 0;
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

    public ArrayList<String> getGameResults() {
        ArrayList<String> resultados = new ArrayList<>();

        if (jogadores == null || jogadores.isEmpty()) {
            return resultados;
        }

        if (!gameIsOver()) {
            return resultados;
        }

        resultados.add("THE GREAT PROGRAMMING JOURNEY");
        resultados.add("");
        resultados.add("NR. DE TURNOS");
        resultados.add(String.valueOf(contadorTurnos));
        resultados.add("");
        resultados.add("VENCEDOR");

        Programmer vencedor = null;
        for (Programmer p : jogadores) {
            if (p.getPosicao() >= worldSize) {
                vencedor = p;
                break;
            }
        }

        if (vencedor != null) {
            resultados.add(vencedor.getNome());
        }

        resultados.add("");
        resultados.add("RESTANTES");

        ArrayList<Programmer> restantes = new ArrayList<>();
        for (Programmer p : jogadores) {
            if (p.getPosicao() < worldSize) {
                restantes.add(p);
            }
        }

        restantes.sort((p1, p2) -> {
            if (p2.getPosicao() != p1.getPosicao()) {
                return Integer.compare(p2.getPosicao(), p1.getPosicao());
            }
            return Integer.compare(p1.getId(), p2.getId());
        });

        for (Programmer p : restantes) {
            resultados.add(p.getNome() + " " + p.getPosicao());
        }

        return resultados;
    }

    public JPanel getAuthorsPanel() {
        JPanel panel = new JPanel();

        panel.add(new JLabel("Autor: a22405201 - Gonçalo Gonçalves"));
        panel.add(new JLabel("Autor: a22405291 - Lourenço Madeira"));

        return panel;
    }

    public HashMap<String, String> customizeBoard() {
        return new HashMap<>();
    }

    void avancarProximoJogador() {
        indiceJogadorAtual++;
        if (indiceJogadorAtual >= jogadores.size()) {
            indiceJogadorAtual = 0;
        }
    }

    Programmer encontrarJogadorPorId(int id) {
        for (Programmer p : jogadores) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }
}

