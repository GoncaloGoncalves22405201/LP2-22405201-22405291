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

        this.worldSize = worldSize;
        this.contadorTurnos = 1;
        this.indiceJogadorAtual = 0;
        this.jogadores = new ArrayList<>();
        this.elementos = new ArrayList<>();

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
                    return false;
                }
            }

            jogadores.add(p);
        }

        jogadores.sort((p1, p2) -> Integer.compare(p1.getId(), p2.getId()));

        if (abyssesAndTools != null) {
            for (String[] elemento : abyssesAndTools) {
                int tipo = Integer.parseInt(elemento[0].trim());
                int id = Integer.parseInt(elemento[1].trim());
                int posicao = Integer.parseInt(elemento[2].trim());

                BoardElement be = criarElemento(tipo, id, posicao);
                if (be != null) {
                    elementos.add(be);
                }
            }
        }

        return true;
    }

    BoardElement criarElemento(int tipo, int id, int posicao) {
        if (tipo == 0) {
            switch (id) {
                case 0: return new UnknownAbyss(posicao);
                case 1: return new LogicalErrorAbyss(posicao);
                case 2: return new ExceptionAbyss(posicao);
                case 3: return new FileNotFoundExceptionAbyss(posicao);
                case 4: return new CrashAbyss(posicao);
                case 5: return new DuplicatedCodeAbyss(posicao);
                case 6: return new SecondaryEffectsAbyss(posicao);
                case 7: return new BlueScreenOfDeathAbyss(posicao);
                case 8: return new InfiniteLoopAbyss(posicao);
                case 9: return new SegmentationFaultAbyss(posicao);
            }
        } else if (tipo == 1) {
            switch (id) {
                case 0: return new HerancaTool(posicao);
                case 1: return new ProgramacaoFuncionalTool(posicao);
                case 2: return new TestesUnitariosTool(posicao);
                case 3: return new DebuggingTool(posicao);
                case 4: return new OptimizacaoTool(posicao);
                case 5: return new IntegracaoTool(posicao);
            }
        }
        return null;
    }

    public int getLastDiceValue() {
        return lastDiceValue;
    }

    public int getContadorTurnos() {
        return contadorTurnos;
    }
}