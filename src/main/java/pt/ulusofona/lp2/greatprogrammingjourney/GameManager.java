package pt.ulusofona.lp2.greatprogrammingjourney;
import java.util.Random;
import javax.swing.*;
import java.io.*;
import java.util.*;
import pt.ulusofona.lp2.greatprogrammingjourney.config.GameConfig;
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
        if (!validarJogadores(playerInfo)) {
            return false;
        }

        if (!validarWorldSize(worldSize, playerInfo.length)) {
            return false;
        }

        if (abyssesAndTools != null && !validarAbismosEFerramentas(abyssesAndTools, worldSize)) {
            return false;
        }

        inicializarJogo(playerInfo, worldSize, abyssesAndTools);
        return true;
    }

    private boolean validarJogadores(String[][] playerInfo) {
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

        if (!validarIdsUnicos(playerInfo)) {
            return false;
        }

        if (!validarNomesUnicos(playerInfo)) {
            return false;
        }

        if (!validarLinguagens(playerInfo)) {
            return false;
        }

        if (!validarCores(playerInfo)) {
            return false;
        }

        return true;
    }

    private boolean validarIdsUnicos(String[][] playerInfo) {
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
        return true;
    }

    private boolean validarNomesUnicos(String[][] playerInfo) {
        Set<String> nomesUnicos = new HashSet<>();
        for (String[] jogador : playerInfo) {
            String nome = jogador[1].trim();
            if (nome.isEmpty() || !nomesUnicos.add(nome)) {
                return false;
            }
        }
        return true;
    }

    private boolean validarLinguagens(String[][] playerInfo) {
        for (String[] jogador : playerInfo) {
            String linguagens = jogador[2].trim();
            if (linguagens.isEmpty()) {
                return false;
            }
        }
        return true;
    }

    private boolean validarCores(String[][] playerInfo) {
        Set<String> coresValidas = Set.of("BLUE", "GREEN", "PURPLE", "BROWN");
        Set<String> coresUsadas = new HashSet<>();
        for (String[] jogador : playerInfo) {
            String cor = jogador[3].trim().toUpperCase();
            if (cor.isEmpty() || !coresValidas.contains(cor) || !coresUsadas.add(cor)) {
                return false;
            }
        }
        return true;
    }

    private boolean validarWorldSize(int size, int numJogadores) {
        if (size <= 0) {
            return false;
        }
        if (size < 2 * numJogadores) {
            return false;
        }
        return true;
    }

    private boolean validarAbismosEFerramentas(String[][] abyssesAndTools, int worldSize) {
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
                if (tipo == 0 && (id < 0 || id > 10) && id != 150) {
                    return false;
                }
                if (tipo == 1 && (id < 0 || id > 6)) {
                    return false;
                }
                if (posicao < 1 || posicao > worldSize) {
                    return false;
                }
            } catch (NumberFormatException e) {
                return false;
            }
        }
        return true;
    }

    private void inicializarJogo(String[][] playerInfo, int worldSize, String[][] abyssesAndTools) {
        this.worldSize = worldSize;
        this.contadorTurnos = 1;
        this.indiceJogadorAtual = 0;
        this.jogadores = new ArrayList<>();
        this.elementos = new ArrayList<>();

        criarJogadores(playerInfo);
        jogadores.sort((p1, p2) -> Integer.compare(p1.getId(), p2.getId()));

        if (abyssesAndTools != null) {
            criarElementos(abyssesAndTools);
        }
    }

    private void criarJogadores(String[][] playerInfo) {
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
                    // Ignora posição inválida, jogador fica na posição padrão (1)
                }
            }

            jogadores.add(p);
        }
    }

    private void criarElementos(String[][] abyssesAndTools) {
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
                case 10: return new RaceConditionAbyss(posicao);
                case 150: return new TrendyAbyss(posicao);
            }
        } else if (tipo == 1) {
            switch (id) {
                case 0: return new HerancaTool(posicao);
                case 1: return new ProgramacaoFuncionalTool(posicao);
                case 2: return new UnitTestsTool(posicao);
                case 3: return new ExceptionHandlingTool(posicao);
                case 4: return new OptimizacaoTool(posicao);
                case 5: return new AjudaDoProfessorTool(posicao);
                case 6: return new DebuggerTool(posicao);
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
        if (jogadores == null || jogadores.isEmpty()) {
            return null;
        }

        Programmer prog = encontrarJogadorPorId(id);
        if (prog == null) {
            return null;
        }

        String[] info = new String[7];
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
        info[5] = prog.getFerramentasAsString();
        info[6] = prog.getEstado();

        return info;
    }
    public int countToolsBetweenPositions(int position1, int position2) {
        int min = Math.min(position1, position2);
        int max = Math.max(position1, position2);
        int count = 0;

        for (BoardElement elemento : elementos) {
            if (elemento.isTool() && elemento.getPosition() > min && elemento.getPosition() < max) {
                if (elemento.getId() != 4) {
                    count++;
                }
            }
        }

        return count;
    }
    public String getProgrammerInfoAsStr(int id) {
        if (jogadores == null || jogadores.isEmpty()) {
            return null;
        }

        Programmer prog = encontrarJogadorPorId(id);
        if (prog == null) {
            return null;
        }

        if (prog.getCor().equalsIgnoreCase("Blue") && prog.possuiFerramenta(4)) {
            return prog.getNome() + ": Blue is IDE";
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
                prog.getPosicao() + " | " + prog.getFerramentasAsString() + " | " +
                linguagensFormatadas + " | " + prog.getEstado();
    }
    public String getProgrammersInfo() {
        if (jogadores == null || jogadores.isEmpty()) {
            return "";
        }

        String resultado = "";
        boolean primeiro = true;

        for (Programmer p : jogadores) {
            if (p.isAlive()) {
                if (!primeiro) {
                    resultado += " | ";
                }
                resultado += p.getNome() + " : " + p.getFerramentasAsString();
                primeiro = false;
            }
        }

        return resultado;
    }

    public String[] getSlotInfo(int position) {
        String[] resultado = new String[3];
        resultado[0] = "";
        resultado[1] = "";
        resultado[2] = "";

        if (worldSize == 0) {
            return resultado;
        }

        if (position < 1 || position > worldSize) {
            return resultado;
        }

        if (jogadores == null) {
            return resultado;
        }

        ArrayList<Integer> idsNaPosicao = new ArrayList<>();
        for (Programmer p : jogadores) {
            if (p.getPosicao() == position) {
                idsNaPosicao.add(p.getId());
            }
        }

        Collections.sort(idsNaPosicao);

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

        BoardElement elemento = getElementoNaPosicao(position);
        if (elemento != null) {
            resultado[1] = elemento.getName();
            if (elemento.isAbyss()) {
                resultado[2] = "A:" + elemento.getId();
            } else if (elemento.isTool()) {
                resultado[2] = "T:" + elemento.getId();
            }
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

        if (jogadorAtual.isPreso()) {
            return false;
        }

        String[] linguagens = jogadorAtual.getLinguagensFavoritas().split(";");
        if (linguagens.length > 0) {
            String primeiraLinguagem = linguagens[0].trim();

            if (primeiraLinguagem.equalsIgnoreCase("Assembly") && nrSpaces > 2) {
                return false;
            }

            if (primeiraLinguagem.equalsIgnoreCase("C") && nrSpaces > 3) {
                return false;
            }
        }

        lastDiceValue = nrSpaces;

        int novaPosicao = jogadorAtual.getPosicao() + nrSpaces;

        if (novaPosicao > worldSize) {
            int excesso = novaPosicao - worldSize;
            novaPosicao = worldSize - excesso;

            if (novaPosicao < 1) {
                novaPosicao = 1;
            }
        }

        jogadorAtual.setPosicao(novaPosicao);

        return true;
    }

    public String reactToAbyssOrTool() {
        if (jogadores == null || jogadores.isEmpty()) {
            return null;
        }

        Programmer jogadorAtual = jogadores.get(indiceJogadorAtual);
        int posicaoAtual = jogadorAtual.getPosicao();
        String mensagem = null;

        ArrayList<Programmer> jogadoresNaPosicao = getJogadoresNaPosicao(posicaoAtual);

        BoardElement ferramenta = getFerramentaNaPosicao(posicaoAtual);
        if (ferramenta != null && ferramenta.isTool()) {
            for (Programmer p : jogadoresNaPosicao) {
                if (!p.possuiFerramenta(ferramenta.getId())) {
                    p.adicionarFerramenta((Tool) ferramenta);
                    if (p.getId() == jogadorAtual.getId()) {
                        mensagem = "Jogador agarrou " + ferramenta.getName();
                    }
                } else if (p.getId() == jogadorAtual.getId()) {
                    mensagem = "Jogador agarrou " + ferramenta.getName();
                }
            }
        }

        for (Programmer jogadorPreso : jogadores) {
            if (jogadorPreso.isPreso() && jogadorPreso.getPosicao() == posicaoAtual
                    && jogadorPreso.getId() != jogadorAtual.getId()) {
                jogadorPreso.setPreso(false);
                jogadorPreso.setEstado("Em Jogo");
            }
        }

        BoardElement abismo = getAbismoNaPosicao(posicaoAtual);
        if (abismo != null && abismo.isAbyss()) {
            mensagem = processarAbismo(abismo, jogadorAtual, jogadoresNaPosicao);
        }

        contadorTurnos++;
        avancarProximoJogador();

        return mensagem;
    }

    private String processarAbismo(BoardElement abismo, Programmer jogadorAtual,
                                   ArrayList<Programmer> jogadoresNaPosicao) {
        String mensagem = null;

        if (abismo.getId() == 9) {
            int numJogadores = contarJogadoresNaPosicao(jogadorAtual.getPosicao());
            if (numJogadores >= 2) {
                for (Programmer p : jogadoresNaPosicao) {
                    Tool ferramentaProtetora = p.getFerramentaProtetora(abismo.getId());
                    if (ferramentaProtetora != null) {
                        p.removerFerramenta(ferramentaProtetora);
                        if (p.getId() == jogadorAtual.getId()) {
                            mensagem = "Jogador usou " + ferramentaProtetora.getName()
                                    + " para se proteger de " + abismo.getName();
                        }
                    } else {
                        int posicaoAntes = p.getPosicao();
                        abismo.applyEffect(p, this);
                        if (p.getId() == jogadorAtual.getId()) {
                            int casasRecuadas = posicaoAntes - p.getPosicao();
                            if (casasRecuadas > 0) {
                                mensagem = "Jogador caiu em " + abismo.getName()
                                        + " e recuou " + casasRecuadas + " casas";
                            } else {
                                mensagem = "Jogador caiu em " + abismo.getName();
                            }
                        }
                    }
                }
            } else {
                mensagem = "Jogador caiu em " + abismo.getName();
            }
        } else {
            Tool ferramentaProtetora = jogadorAtual.getFerramentaProtetora(abismo.getId());
            if (ferramentaProtetora != null) {
                jogadorAtual.removerFerramenta(ferramentaProtetora);
                mensagem = "Jogador usou " + ferramentaProtetora.getName()
                        + " para se proteger de " + abismo.getName();
            } else {
                int posicaoAntes = jogadorAtual.getPosicao();
                abismo.applyEffect(jogadorAtual, this);

                if (jogadorAtual.getEstado().equals("Derrotado")) {
                    mensagem = "Jogador caiu em " + abismo.getName() + " e foi eliminado";
                } else if (jogadorAtual.getEstado().equals("Preso")) {
                    mensagem = "Jogador caiu em " + abismo.getName() + " e ficou preso";
                } else {
                    int casasRecuadas = posicaoAntes - jogadorAtual.getPosicao();
                    if (casasRecuadas > 0) {
                        mensagem = "Jogador caiu em " + abismo.getName()
                                + " e recuou " + casasRecuadas + " casas";
                    } else {
                        mensagem = "Jogador caiu em " + abismo.getName();
                    }
                }
            }
        }

        return mensagem;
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

        long jogadoresVivos = 0;
        for (Programmer p : jogadores) {
            if (p.isAlive()) {
                jogadoresVivos++;
            }
        }

        if (jogadoresVivos <= 1) {
            return true;
        }

        for (Programmer p : jogadores) {
            if (p.getFerramentas().isEmpty()) {
                return false;
            }
        }

        return true;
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

        if (vencedor == null) {
            int maxPosicao = -1;
            for (Programmer p : jogadores) {
                if (p.getPosicao() > maxPosicao) {
                    maxPosicao = p.getPosicao();
                    vencedor = p;
                }
            }
        }

        if (vencedor != null) {
            resultados.add(vencedor.getNome());
        }

        resultados.add("");
        resultados.add("RESTANTES");

        ArrayList<Programmer> restantes = new ArrayList<>();
        for (Programmer p : jogadores) {
            if (vencedor == null || p.getId() != vencedor.getId()) {
                restantes.add(p);
            }
        }

        restantes.sort((p1, p2) -> {
            if (p1.isAlive() && !p2.isAlive()) {
                return 1;
            }
            if (!p1.isAlive() && p2.isAlive()) {
                return -1;
            }
            if (!p1.isAlive() && !p2.isAlive()) {
                int comp = Integer.compare(p2.getTurnoEliminacao(), p1.getTurnoEliminacao());
                if (comp != 0) {
                    return comp;
                }
            }

            if (p2.getPosicao() != p1.getPosicao()) {
                return Integer.compare(p2.getPosicao(), p1.getPosicao());
            }
            return p1.getNome().compareTo(p2.getNome());
        });

        for (Programmer p : restantes) {
            resultados.add(p.getNome() + " " + p.getPosicao());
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
            if (linha == null) {
                throw new InvalidFileException("Ficheiro vazio");
            }
            this.worldSize = Integer.parseInt(linha.trim());

            linha = br.readLine();
            if (linha == null) {
                throw new InvalidFileException("Formato inválido");
            }
            this.contadorTurnos = Integer.parseInt(linha.trim());

            linha = br.readLine();
            if (linha == null) {
                throw new InvalidFileException("Formato inválido");
            }
            this.indiceJogadorAtual = Integer.parseInt(linha.trim());

            linha = br.readLine();
            if (linha == null) {
                throw new InvalidFileException("Formato inválido");
            }
            this.lastDiceValue = Integer.parseInt(linha.trim());

            this.jogadores = new ArrayList<>();
            this.elementos = new ArrayList<>();

            while ((linha = br.readLine()) != null) {
                linha = linha.trim();
                if (linha.isEmpty()) {
                    continue;
                }

                String[] partes = linha.split(":");
                if (partes.length == 0) {
                    continue;
                }

                String tipo = partes[0];

                if (tipo.equals("J")) {
                    carregarJogador(partes);
                } else if (tipo.equals("A")) {
                    carregarAbismo(partes);
                } else if (tipo.equals("T")) {
                    carregarFerramenta(partes);
                }
            }

            jogadores.sort((p1, p2) -> Integer.compare(p1.getId(), p2.getId()));

        } catch (NumberFormatException e) {
            throw new InvalidFileException("Formato de números inválido");
        } catch (IOException e) {
            throw new InvalidFileException("Erro ao ler ficheiro");
        }
    }

    private void carregarJogador(String[] partes) throws InvalidFileException {
        if (partes.length < 9) {
            throw new InvalidFileException("Formato de jogador inválido");
        }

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
    }

    private void carregarAbismo(String[] partes) throws InvalidFileException {
        if (partes.length < 3) {
            throw new InvalidFileException("Formato de abismo inválido");
        }
        int id = Integer.parseInt(partes[1]);
        int pos = Integer.parseInt(partes[2]);
        BoardElement abismo = criarElemento(0, id, pos);
        if (abismo != null) {
            elementos.add(abismo);
        }
    }

    private void carregarFerramenta(String[] partes) throws InvalidFileException {
        if (partes.length < 3) {
            throw new InvalidFileException("Formato de ferramenta inválido");
        }
        int id = Integer.parseInt(partes[1]);
        int pos = Integer.parseInt(partes[2]);
        BoardElement tool = criarElemento(1, id, pos);
        if (tool != null) {
            elementos.add(tool);
        }
    }

    public boolean saveGame(File file) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(file))) {
            pw.println(worldSize);
            pw.println(contadorTurnos);
            pw.println(indiceJogadorAtual);
            pw.println(lastDiceValue);

            for (Programmer p : jogadores) {
                String linha = "J:" + p.getId() + ":" + p.getNome() + ":"
                        + p.getLinguagensFavoritas() + ";" + p.getCor() + ":"
                        + p.getPosicao() + ":" + p.getFerramentasAsString() + ":";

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
        // Importar configurações do application.properties via GameConfig
        HashMap<String, String> config = new HashMap<>();

        // Configurações obrigatórias do jogo
        config.put("hasNewAbyss", "true");
        config.put("hasNewTool", "true");

        // Configurações personalizáveis do tabuleiro
        config.put("boardWidth", String.valueOf(GameConfig.getBoardWidth()));
        config.put("boardHeight", String.valueOf(GameConfig.getBoardHeight()));
        config.put("cellSize", String.valueOf(GameConfig.getCellSize()));
        config.put("backgroundColor", GameConfig.getBackgroundColor());
        config.put("gridColor", GameConfig.getGridColor());
        config.put("gameTitle", GameConfig.getGameTitle());
        config.put("fps", String.valueOf(GameConfig.getFPS()));
        config.put("debugMode", String.valueOf(GameConfig.isDebugMode()));
        config.put("showGrid", String.valueOf(GameConfig.showGrid()));
        config.put("animationEnabled", String.valueOf(GameConfig.isAnimationEnabled()));

        return config;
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
            case "Testes unitários": return 2;
            case "Tratamento de Excepções": return 3;
            case "IDE": return 4;
            case "Ajuda Do Professor": return 5;
            case "Debugger": return 6;
            default: return -1;
        }
    }
}
