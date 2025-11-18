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

        if (elementos == null) {
            return null;
        }

        for (BoardElement elemento : elementos) {
            if (elemento.getPosition() == nrSquare) {
                return elemento.getImageName();
            }
        }

        return null;
    }

    public String[] getProgrammerInfo(int id) {
        String[] info = new String[7];
        info[0] = "0";
        info[1] = "";
        info[2] = "";
        info[3] = "";
        info[4] = "1";
        info[5] = "";
        info[6] = "";

        if (jogadores == null || jogadores.isEmpty()) {
            return info;
        }

        Programmer prog = encontrarJogadorPorId(id);
        if (prog == null) {
            return info;
        }

        info[0] = String.valueOf(prog.getId());
        info[1] = prog.getNome();
        info[2] = prog.getLinguagensFavoritas();
        info[3] = prog.getCor();
        info[4] = String.valueOf(prog.getPosicao());
        info[5] = prog.getEstado();
        info[6] = prog.getFerramentasAsString();

        return info;
    }

    public String getProgrammerInfoAsStr(int id) {
        if (jogadores == null || jogadores.isEmpty()) {
            return "";
        }

        Programmer prog = encontrarJogadorPorId(id);
        if (prog == null) {
            return "";
        }

        return prog.getId() + " | " + prog.getNome() + " | " +
                prog.getPosicao() + " | " + prog.getCor() + " | " +
                prog.getLinguagensFavoritas() + " | " + prog.getFerramentasAsString();
    }

    public String getProgrammersInfo() {
        if (jogadores == null || jogadores.isEmpty()) {
            return "";
        }

        String resultado = "";
        for (int i = 0; i < jogadores.size(); i++) {
            Programmer p = jogadores.get(i);
            resultado += p.getId() + " | " + p.getNome() + " | " +
                    p.getPosicao() + " | " + p.getCor() + " | " +
                    p.getLinguagensFavoritas() + " | " + p.getFerramentasAsString();
            if (i < jogadores.size() - 1) {
                resultado += "\n";
            }
        }
        return resultado;
    }

    public String[] getSlotInfo(int position) {
        if (position < 1 || position > worldSize) {
            return null;
        }

        String[] info = new String[3];
        info[0] = "";
        info[1] = "";
        info[2] = "0";

        BoardElement abismo = getAbismoNaPosicao(position);
        if (abismo != null) {
            info[0] = abismo.getType();
            info[1] = abismo.getName();
        }

        BoardElement ferramenta = getFerramentaNaPosicao(position);
        if (ferramenta != null) {
            info[0] = ferramenta.getType();
            info[1] = ferramenta.getName();
        }

        int numJogadores = contarJogadoresNaPosicao(position);
        info[2] = String.valueOf(numJogadores);

        return info;
    }

    public int getCurrentPlayerID() {
        if (jogadores == null || jogadores.isEmpty()) {
            return -1;
        }

        if (indiceJogadorAtual < 0 || indiceJogadorAtual >= jogadores.size()) {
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

        Programmer jogadorAtual = jogadores.get(indiceJogadorAtual);

        if (!jogadorAtual.isAlive()) {
            return false;
        }

        if (jogadorAtual.isPreso()) {
            jogadorAtual.setPreso(false);
            jogadorAtual.setEstado("Em Jogo");
            avancarProximoJogador();
            contadorTurnos++;
            return true;
        }

        lastDiceValue = nrSpaces;

        int novaPosicao = jogadorAtual.getPosicao() + nrSpaces;
        if (novaPosicao > worldSize) {
            novaPosicao = worldSize;
        }

        jogadorAtual.setPosicao(novaPosicao);

        return true;
    }

    public String reactToAbyssOrTool() {
        Programmer jogadorAtual = jogadores.get(indiceJogadorAtual);
        int posicaoAtual = jogadorAtual.getPosicao();

        BoardElement ferramenta = getFerramentaNaPosicao(posicaoAtual);
        if (ferramenta != null && ferramenta.isTool()) {
            Tool tool = (Tool) ferramenta;
            jogadorAtual.adicionarFerramenta(tool);
            elementos.remove(ferramenta);
            avancarProximoJogador();
            contadorTurnos++;
            return "Apanhou ferramenta " + tool.getName();
        }

        BoardElement abismo = getAbismoNaPosicao(posicaoAtual);
        if (abismo != null && abismo.isAbyss()) {
            Abyss abyss = (Abyss) abismo;

            Tool ferramentaProtetora = jogadorAtual.getFerramentaProtetora(abyss.getId());
            if (ferramentaProtetora != null) {
                jogadorAtual.removerFerramenta(ferramentaProtetora);
                avancarProximoJogador();
                contadorTurnos++;
                return "Escapou ao abismo " + abyss.getName() + " с " + ferramentaProtetora.getName();
            }

            int posicaoAntes = jogadorAtual.getPosicao();
            abyss.applyEffect(jogadorAtual, this);
            int posicaoDepois = jogadorAtual.getPosicao();

            String mensagem = "Caiu no abismo " + abyss.getName();

            if (!jogadorAtual.isAlive()) {
                mensagem = "Caiu no abismo " + abyss.getName() + " e foi eliminado";
            } else if (jogadorAtual.isPreso()) {
                mensagem = "Caiu no abismo " + abyss.getName() + " e ficou preso";
            } else if (posicaoDepois != posicaoAntes) {
                mensagem = "Caiu no abismo " + abyss.getName() + " е recuou para " + posicaoDepois;
            }

            avancarProximoJogador();
            contadorTurnos++;
            return mensagem;
        }

        avancarProximoJogador();
        contadorTurnos++;
        return "Nada aconteceu";
    }

    public boolean gameIsOver() {
        if (jogadores == null || jogadores.isEmpty()) {
            return false;
        }

        int jogadoresVivos = 0;
        for (Programmer p : jogadores) {
            if (p.isAlive()) {
                jogadoresVivos++;
                if (p.getPosicao() == worldSize) {
                    return true;
                }
            }
        }

        if (jogadoresVivos <= 1) {
            return true;
        }

        return false;
    }

    public ArrayList<String> getGameResults() {
        ArrayList<String> resultados = new ArrayList<>();

        if (jogadores == null || jogadores.isEmpty()) {
            return resultados;
        }

        ArrayList<Programmer> vencedores = new ArrayList<>();
        for (Programmer p : jogadores) {
            if (p.getPosicao() == worldSize && p.isAlive()) {
                vencedores.add(p);
            }
        }

        if (!vencedores.isEmpty()) {
            vencedores.sort((p1, p2) -> {
                int ferramentas = Integer.compare(p2.getFerramentas().size(), p1.getFerramentas().size());
                if (ferramentas != 0) return ferramentas;
                return Integer.compare(p1.getId(), p2.getId());
            });

            for (Programmer p : vencedores) {
                resultados.add(p.getNome() + ":" + p.getId() + ":" + worldSize + ":" +
                        p.getFerramentas().size() + ":Vencedor");
            }
        }

        ArrayList<Programmer> derrotados = new ArrayList<>();
        for (Programmer p : jogadores) {
            if (p.getPosicao() != worldSize) {
                derrotados.add(p);
            }
        }

        derrotados.sort((p1, p2) -> {
            boolean p1Vivo = p1.isAlive();
            boolean p2Vivo = p2.isAlive();
            if (p1Vivo != p2Vivo) return p2Vivo ? 1 : -1;

            int posicao = Integer.compare(p2.getPosicao(), p1.getPosicao());
            if (posicao != 0) return posicao;

            int ferramentas = Integer.compare(p2.getFerramentas().size(), p1.getFerramentas().size());
            if (ferramentas != 0) return ferramentas;

            return Integer.compare(p1.getId(), p2.getId());
        });

        for (Programmer p : derrotados) {
            resultados.add(p.getNome() + ":" + p.getId() + ":" + p.getPosicao() + ":" +
                    p.getFerramentas().size() + ":" + p.getEstado());
        }

        return resultados;
    }

    public void loadGame(File file) throws InvalidFileException, FileNotFoundException {
        if (!file.exists()) {
            throw new FileNotFoundException("Ficheiro não encontrado");
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String linha;

            linha = br.readLine();
            if (linha == null) throw new InvalidFileException("Ficheiro vazio");
            this.worldSize = Integer.parseInt(linha.trim());

            linha = br.readLine();
            if (linha == null) throw new InvalidFileException("Formato inválido");
            this.contadorTurnos = Integer.parseInt(linha.trim());

            linha = br.readLine();
            if (linha == null) throw new InvalidFileException("Formato inválido");
            this.indiceJogadorAtual = Integer.parseInt(linha.trim());

            linha = br.readLine();
            if (linha == null) throw new InvalidFileException("Formato inválido");
            this.lastDiceValue = Integer.parseInt(linha.trim());

            this.jogadores = new ArrayList<>();
            this.elementos = new ArrayList<>();

            while ((linha = br.readLine()) != null) {
                linha = linha.trim();
                if (linha.isEmpty()) continue;

                String[] partes = linha.split(":");
                if (partes.length == 0) continue;

                String tipo = partes[0];

                if (tipo.equals("J")) {
                    if (partes.length < 9) throw new InvalidFileException("Formato de jogador inválido");

                    int id = Integer.parseInt(partes[1]);
                    String nome = partes[2];

                    int ultimoColon = partes[3].lastIndexOf(';');
                    String linguagens;
                    String cor;
                    if (ultimoColon != -1) {
                        linguagens = partes[3].substring(0, ultimoColon);
                        cor = partes[3].substring(ultimoColon + 1);
                    } else {
                        linguagens = partes[3];
                        cor = partes[4];
                    }

                    Programmer p = new Programmer(id, nome, linguagens, cor.toUpperCase());

                    int posicao = Integer.parseInt(partes[4]);
                    p.setPosicao(posicao);

                    String[] ferramentasStr = partes[5].split(";");
                    for (String f : ferramentasStr) {
                        if (!f.trim().isEmpty() && !f.equals("No tools")) {
                            int toolId = getToolIdByName(f.trim());
                            if (toolId >= 0) {
                                Tool tool = (Tool) criarElemento(1, toolId, 0);
                                if (tool != null) {
                                    p.adicionarFerramenta(tool);
                                }
                            }
                        }
                    }

                    if (!partes[6].isEmpty()) {
                        String[] historico = partes[6].split(",");
                        ArrayList<Integer> hist = new ArrayList<>();
                        for (String h : historico) {
                            hist.add(Integer.parseInt(h.trim()));
                        }
                        p.setHistoricoPosicoes(hist);
                    }

                    p.setEstado(partes[7]);

                    boolean alive = Boolean.parseBoolean(partes[8]);
                    p.setAlive(alive);
                    if (!alive) {
                        p.setEstado("Derrotado");
                    }

                    if (partes[7].equals("Preso")) {
                        p.setPreso(true);
                    }

                    jogadores.add(p);

                } else if (tipo.equals("A")) {
                    if (partes.length < 3) throw new InvalidFileException("Formato de abismo inválido");
                    int id = Integer.parseInt(partes[1]);
                    int pos = Integer.parseInt(partes[2]);
                    BoardElement abismo = criarElemento(0, id, pos);
                    if (abismo != null) {
                        elementos.add(abismo);
                    }

                } else if (tipo.equals("T")) {
                    if (partes.length < 3) throw new InvalidFileException("Formato de ferramenta inválido");
                    int id = Integer.parseInt(partes[1]);
                    int pos = Integer.parseInt(partes[2]);
                    BoardElement tool = criarElemento(1, id, pos);
                    if (tool != null) {
                        elementos.add(tool);
                    }
                }
            }

            jogadores.sort((p1, p2) -> Integer.compare(p1.getId(), p2.getId()));

        } catch (NumberFormatException e) {
            throw new InvalidFileException("Formato de números inválido");
        } catch (IOException e) {
            throw new InvalidFileException("Erro ao ler ficheiro");
        }
    }

    public boolean saveGame(File file) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(file))) {
            pw.println(worldSize);
            pw.println(contadorTurnos);
            pw.println(indiceJogadorAtual);
            pw.println(lastDiceValue);

            for (Programmer p : jogadores) {
                String linha = "J:" + p.getId() + ":" + p.getNome() + ":" +
                        p.getLinguagensFavoritas() + ";" + p.getCor() + ":" +
                        p.getPosicao() + ":" + p.getFerramentasAsString() + ":";

                String historico = "";
                ArrayList<Integer> hist = p.getHistoricoPosicoes();
                for (int i = 0; i < hist.size(); i++) {
                    historico += hist.get(i);
                    if (i < hist.size() - 1) {
                        historico += ",";
                    }
                }
                linha += historico + ":" + p.getEstado() + ":" + p.isAlive();

                pw.println(linha);
            }

            for (BoardElement elemento : elementos) {
                if (elemento.isAbyss()) {
                    pw.println("A:" + elemento.getId() + ":" + elemento.getPosition());
                } else if (elemento.isTool()) {
                    pw.println("T:" + elemento.getId() + ":" + elemento.getPosition());
                }
            }

            return true;
        } catch (IOException e) {
            return false;
        }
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
        do {
            indiceJogadorAtual++;
            if (indiceJogadorAtual >= jogadores.size()) {
                indiceJogadorAtual = 0;
            }
        } while (!jogadores.get(indiceJogadorAtual).isAlive());
    }

    Programmer encontrarJogadorPorId(int id) {
        for (Programmer p : jogadores) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    BoardElement getElementoNaPosicao(int posicao) {
        for (BoardElement e : elementos) {
            if (e.getPosition() == posicao) {
                return e;
            }
        }
        return null;
    }

    BoardElement getAbismoNaPosicao(int posicao) {
        for (BoardElement e : elementos) {
            if (e.getPosition() == posicao && e.isAbyss()) {
                return e;
            }
        }
        return null;
    }

    BoardElement getFerramentaNaPosicao(int posicao) {
        for (BoardElement e : elementos) {
            if (e.getPosition() == posicao && e.isTool()) {
                return e;
            }
        }
        return null;
    }

    ArrayList<Programmer> getJogadoresNaPosicao(int posicao) {
        ArrayList<Programmer> resultado = new ArrayList<>();
        for (Programmer p : jogadores) {
            if (p.getPosicao() == posicao) {
                resultado.add(p);
            }
        }
        return resultado;
    }

    public int contarJogadoresNaPosicao(int posicao) {
        int count = 0;
        for (Programmer p : jogadores) {
            if (p.getPosicao() == posicao) {
                count++;
            }
        }
        return count;
    }

    public int getLastDiceValue() {
        return lastDiceValue;
    }

    public int getContadorTurnos() {
        return contadorTurnos;
    }

    int getToolIdByName(String nome) {
        switch (nome) {
            case "Herança": return 0;
            case "Programação Funcional": return 1;
            case "Testes Unitários": return 2;
            case "Debugging": return 3;
            case "Optimização": return 4;
            case "Integração": return 5;
            default: return -1;
        }
    }
}
