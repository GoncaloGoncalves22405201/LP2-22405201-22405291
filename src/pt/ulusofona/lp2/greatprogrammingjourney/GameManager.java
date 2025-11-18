package pt.ulusofona.lp2.greatprogrammingjourney;

import javax.swing.*;
import java.io.*;
import java.util.*;

public class GameManager {

    ArrayList<Programmer> jogadores;
    int contadorTurnos;
    int indiceJogadorAtual;
    int worldSize;
    int lastDiceValue;
    ArrayList<BoardElement> elementos;

    public GameManager() {
        jogadores = null;
        contadorTurnos = 0;
        indiceJogadorAtual = 0;
        worldSize = 0;
        lastDiceValue = 0;
        elementos = new ArrayList<>();
    }

    public boolean createInitialBoard(String[][] playerInfo, int worldSize) {
        return createInitialBoard(playerInfo, worldSize, null);
    }

    public boolean createInitialBoard(String[][] playerInfo, int worldSize, String[][] abyssesAndTools) {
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

        if (abyssesAndTools != null) {
            for (String[] elemento : abyssesAndTools) {
                if (elemento == null || elemento.length != 3) {
                    return false;
                }
                try {
                    int tipo = Integer.parseInt(elemento[0].trim());
                    int id = Integer.parseInt(elemento[1].trim());
                    int posicao = Integer.parseInt(elemento[2].trim());

                    if (tipo != 0 && tipo != 1) {
                        return false;
                    }
                    if (tipo == 0 && (id < 0 || id > 9)) {
                        return false;
                    }
                    if (tipo == 1 && (id < 0 || id > 5)) {
                        return false;
                    }
                    if (posicao < 1 || posicao > worldSize) {
                        return false;
                    }
                } catch (NumberFormatException e) {
                    return false;
                }
            }
        }

        return true;
    }

    public int getLastDiceValue() {
        return lastDiceValue;
    }

    public int getContadorTurnos() {
        return contadorTurnos;
    }
}