package pt.ulusofona.lp2.greatprogrammingjourney;

import org.junit.jupiter.api.*;

import javax.swing.*;

import static org.junit.jupiter.api.Assertions.*;
import java.io.*;
import java.util.*;

public class TestGameManager {

    GameManager gm;

    @BeforeEach
    public void setUp() {
        gm = new GameManager();
    }

    @Test
    public void testCreateInitialBoardComAbismosEFerramentas() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        String[][] abyssesAndTools = {
                {"0", "1", "5"},
                {"1", "0", "10"}
        };
        boolean resultado = gm.createInitialBoard(players, 20, abyssesAndTools);
        assertTrue(resultado);
    }

    @Test
    public void testCreateInitialBoardSemAbismosEFerramentas() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        boolean resultado = gm.createInitialBoard(players, 20, null);
        assertTrue(resultado);
    }

    @Test
    public void testCreateInitialBoardPlayerInfoNull() {
        boolean resultado = gm.createInitialBoard(null, 20);
        assertFalse(resultado);
    }

    @Test
    public void testCreateInitialBoardPlayerInfoVazio() {
        String[][] players = {};
        boolean resultado = gm.createInitialBoard(players, 20);
        assertFalse(resultado);
    }

    @Test
    public void testCreateInitialBoardMenosDe2Jogadores() {
        String[][] players = {{"1", "Ana", "Java", "BLUE"}};
        boolean resultado = gm.createInitialBoard(players, 20);
        assertFalse(resultado);
    }

    @Test
    public void testCreateInitialBoardMaisDe4Jogadores() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"},
                {"3", "Carlos", "C", "PURPLE"},
                {"4", "Diana", "Ruby", "BROWN"},
                {"5", "Eduardo", "PHP", "BLUE"}
        };
        boolean resultado = gm.createInitialBoard(players, 20);
        assertFalse(resultado);
    }

    @Test
    public void testCreateInitialBoardJogadorNull() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                null
        };
        boolean resultado = gm.createInitialBoard(players, 20);
        assertFalse(resultado);
    }

    @Test
    public void testCreateInitialBoardJogadorComTamanhoInvalido() {
        String[][] players = {
                {"1", "Ana", "Java"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        boolean resultado = gm.createInitialBoard(players, 20);
        assertFalse(resultado);
    }

    @Test
    public void testCreateInitialBoardCampoNull() {
        String[][] players = {
                {"1", null, "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        boolean resultado = gm.createInitialBoard(players, 20);
        assertFalse(resultado);
    }

    @Test
    public void testCreateInitialBoardIdDuplicado() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"1", "Bruno", "Python", "GREEN"}
        };
        boolean resultado = gm.createInitialBoard(players, 20);
        assertFalse(resultado);
    }

    @Test
    public void testCreateInitialBoardIdInvalido() {
        String[][] players = {
                {"abc", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        boolean resultado = gm.createInitialBoard(players, 20);
        assertFalse(resultado);
    }

    @Test
    public void testCreateInitialBoardNomeDuplicado() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Ana", "Python", "GREEN"}
        };
        boolean resultado = gm.createInitialBoard(players, 20);
        assertFalse(resultado);
    }

    @Test
    public void testCreateInitialBoardNomeVazio() {
        String[][] players = {
                {"1", "", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        boolean resultado = gm.createInitialBoard(players, 20);
        assertFalse(resultado);
    }

    @Test
    public void testCreateInitialBoardLinguagensVazio() {
        String[][] players = {
                {"1", "Ana", "", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        boolean resultado = gm.createInitialBoard(players, 20);
        assertFalse(resultado);
    }

    @Test
    public void testCreateInitialBoardCorInvalida() {
        String[][] players = {
                {"1", "Ana", "Java", "RED"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        boolean resultado = gm.createInitialBoard(players, 20);
        assertFalse(resultado);
    }

    @Test
    public void testCreateInitialBoardCorDuplicada() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "BLUE"}
        };
        boolean resultado = gm.createInitialBoard(players, 20);
        assertFalse(resultado);
    }

    @Test
    public void testCreateInitialBoardWorldSizeNegativo() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        boolean resultado = gm.createInitialBoard(players, -10);
        assertFalse(resultado);
    }

    @Test
    public void testCreateInitialBoardWorldSizeMuitoPequeno() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        boolean resultado = gm.createInitialBoard(players, 2);
        assertFalse(resultado);
    }

    @Test
    public void testCreateInitialBoardComPosicaoInicial() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE", "5"},
                {"2", "Bruno", "Python", "GREEN", "10"}
        };
        boolean resultado = gm.createInitialBoard(players, 20);
        assertTrue(resultado);
        assertEquals(5, gm.encontrarJogadorPorId(1).getPosicao());
        assertEquals(10, gm.encontrarJogadorPorId(2).getPosicao());
    }

    @Test
    public void testCreateInitialBoardAbismoTipoInvalido() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        String[][] abysses = {
                {"5", "1", "10"}
        };
        boolean resultado = gm.createInitialBoard(players, 20, abysses);
        assertFalse(resultado);
    }

    @Test
    public void testCreateInitialBoardAbismoIdInvalido() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        String[][] abysses = {
                {"0", "15", "10"}
        };
        boolean resultado = gm.createInitialBoard(players, 20, abysses);
        assertFalse(resultado);
    }

    @Test
    public void testCreateInitialBoardFerramentaIdInvalido() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        String[][] tools = {
                {"1", "10", "5"}
        };
        boolean resultado = gm.createInitialBoard(players, 20, tools);
        assertFalse(resultado);
    }

    @Test
    public void testGetProgrammerInfoComFerramentas() {
        String[][] players = {
                {"1", "Ana", "Java;Python", "BLUE"},
                {"2", "Bruno", "C", "GREEN"}
        };
        gm.createInitialBoard(players, 20);

        String[] info = gm.getProgrammerInfo(1);
        assertNotNull(info);
        assertEquals(7, info.length);
        assertEquals("1", info[0]);
        assertEquals("Ana", info[1]);
        assertEquals("No tools", info[5]);
        assertEquals("Em Jogo", info[6]);
    }

    @Test
    public void testGetProgrammerInfoJogadorInexistente() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        gm.createInitialBoard(players, 20);

        String[] info = gm.getProgrammerInfo(99);
        assertNull(info);
    }

    @Test
    public void testGetProgrammerInfoSemJogadores() {
        String[] info = gm.getProgrammerInfo(1);
        assertNull(info);
    }

    @Test
    public void testGetProgrammerInfoAsStrComLinguagensOrdenadas() {
        String[][] players = {
                {"1", "Ana", "Python;Java;C", "BLUE"},
                {"2", "Bruno", "Ruby", "GREEN"}
        };
        gm.createInitialBoard(players, 20);

        String info = gm.getProgrammerInfoAsStr(1);
        assertTrue(info.contains("C; Java; Python"));
    }

    @Test
    public void testGetProgrammerInfoAsStrJogadorInexistente() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        gm.createInitialBoard(players, 20);

        String info = gm.getProgrammerInfoAsStr(99);
        assertNull(info);
    }

    @Test
    public void testGetProgrammersInfoApenasVivos() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        gm.createInitialBoard(players, 20);

        String info = gm.getProgrammersInfo();
        assertTrue(info.contains("Ana"));
        assertTrue(info.contains("Bruno"));
        assertTrue(info.contains("No tools"));
    }

    @Test
    public void testGetProgrammersInfoComMortos() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"},
                {"3", "Carlos", "C", "PURPLE"}
        };
        gm.createInitialBoard(players, 20);

        Programmer bruno = gm.encontrarJogadorPorId(2);
        bruno.eliminar(5);

        String info = gm.getProgrammersInfo();
        assertTrue(info.contains("Ana"));
        assertFalse(info.contains("Bruno"));
        assertTrue(info.contains("Carlos"));
    }

    @Test
    public void testGetSlotInfoComAbismo() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        String[][] abysses = {
                {"0", "2", "5"}
        };
        gm.createInitialBoard(players, 20, abysses);

        String[] slotInfo = gm.getSlotInfo(5);
        assertNotNull(slotInfo);
        assertEquals(3, slotInfo.length);
        assertEquals("Exception", slotInfo[1]);
        assertEquals("A:2", slotInfo[2]);
    }

    @Test
    public void testGetSlotInfoComFerramenta() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        String[][] tools = {
                {"1", "0", "8"}
        };
        gm.createInitialBoard(players, 20, tools);

        String[] slotInfo = gm.getSlotInfo(8);
        assertNotNull(slotInfo);
        assertEquals(3, slotInfo.length);
        assertEquals("T:0", slotInfo[2]);
    }

    @Test
    public void testGetSlotInfoComJogadores() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE", "5"},
                {"2", "Bruno", "Python", "GREEN", "5"}
        };
        gm.createInitialBoard(players, 20);

        String[] slotInfo = gm.getSlotInfo(5);
        assertEquals("1,2", slotInfo[0]);
    }

    @Test
    public void testGetSlotInfoCasaVazia() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        gm.createInitialBoard(players, 20);

        String[] slotInfo = gm.getSlotInfo(10);
        assertEquals("", slotInfo[0]);
        assertEquals("", slotInfo[1]);
        assertEquals("", slotInfo[2]);
    }

    @Test
    public void testGetSlotInfoPosicaoInvalida() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        gm.createInitialBoard(players, 20);

        String[] slotInfo = gm.getSlotInfo(30);
        assertEquals("", slotInfo[0]);
    }

    @Test
    public void testGetCurrentPlayerID() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        gm.createInitialBoard(players, 20);

        assertEquals(1, gm.getCurrentPlayerID());
    }

    @Test
    public void testGetCurrentPlayerIDSemJogadores() {
        assertEquals(0, gm.getCurrentPlayerID());
    }

    @Test
    public void testMoveCurrentPlayerComSucesso() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        gm.createInitialBoard(players, 20);

        boolean resultado = gm.moveCurrentPlayer(3);
        assertTrue(resultado);
        assertEquals(4, gm.encontrarJogadorPorId(1).getPosicao());
    }

    @Test
    public void testMoveCurrentPlayerComJogadorPreso() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        gm.createInitialBoard(players, 20);

        Programmer ana = gm.encontrarJogadorPorId(1);
        ana.setPreso(true);

        boolean resultado = gm.moveCurrentPlayer(3);
        assertFalse(resultado);
        assertEquals(1, ana.getPosicao());
    }

    @Test
    public void testMoveCurrentPlayerNrSpacesInvalido() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        gm.createInitialBoard(players, 20);

        assertFalse(gm.moveCurrentPlayer(0));
        assertFalse(gm.moveCurrentPlayer(7));
    }

    @Test
    public void testMoveCurrentPlayerComAssembly() {
        String[][] players = {
                {"1", "Ana", "Assembly", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        gm.createInitialBoard(players, 20);

        assertFalse(gm.moveCurrentPlayer(3));
        assertTrue(gm.moveCurrentPlayer(2));
    }

    @Test
    public void testMoveCurrentPlayerComC() {
        String[][] players = {
                {"1", "Ana", "C", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        gm.createInitialBoard(players, 20);

        assertFalse(gm.moveCurrentPlayer(4));
        assertTrue(gm.moveCurrentPlayer(3));
    }

    @Test
    public void testMoveCurrentPlayerRicochete() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        gm.createInitialBoard(players, 10);

        Programmer ana = gm.encontrarJogadorPorId(1);
        ana.setPosicao(9);

        gm.moveCurrentPlayer(5);
        assertEquals(6, ana.getPosicao());
    }

    @Test
    public void testMoveCurrentPlayerGameOver() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        gm.createInitialBoard(players, 10);

        Programmer ana = gm.encontrarJogadorPorId(1);
        ana.setPosicao(10);

        assertFalse(gm.moveCurrentPlayer(3));
    }

    @Test
    public void testReactToAbyssOrToolComFerramenta() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        String[][] tools = {
                {"1", "0", "5"}
        };
        gm.createInitialBoard(players, 20, tools);

        gm.moveCurrentPlayer(4);
        String mensagem = gm.reactToAbyssOrTool();

        assertNotNull(mensagem);
        assertTrue(mensagem.contains("agarrou"));
    }

    @Test
    public void testReactToAbyssOrToolComAbismo() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        String[][] abysses = {
                {"0", "2", "5"}
        };
        gm.createInitialBoard(players, 20, abysses);

        gm.moveCurrentPlayer(4);
        String mensagem = gm.reactToAbyssOrTool();

        assertNotNull(mensagem);
        assertTrue(mensagem.contains("caiu"));
    }

    @Test
    public void testReactToAbyssOrToolCasaVazia() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        gm.createInitialBoard(players, 20);

        gm.moveCurrentPlayer(4);
        String mensagem = gm.reactToAbyssOrTool();

        assertNull(mensagem);
    }

    @Test
    public void testReactToAbyssOrToolLibertaJogadorPreso() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN", "10"}
        };
        gm.createInitialBoard(players, 20);

        Programmer bruno = gm.encontrarJogadorPorId(2);
        bruno.setPreso(true);
        bruno.setEstado("Preso");

        gm.moveCurrentPlayer(9);
        gm.reactToAbyssOrTool();

        assertFalse(bruno.isPreso());
        assertEquals("Em Jogo", bruno.getEstado());
    }

    @Test
    public void testGameIsOverComVencedor() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        gm.createInitialBoard(players, 10);

        Programmer ana = gm.encontrarJogadorPorId(1);
        ana.setPosicao(10);

        assertTrue(gm.gameIsOver());
    }

    @Test
    public void testGameIsOverComUmJogadorVivo() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        gm.createInitialBoard(players, 20);

        Programmer bruno = gm.encontrarJogadorPorId(2);
        bruno.eliminar(5);

        assertTrue(gm.gameIsOver());
    }

    @Test
    public void testGameIsOverComTodosEliminados() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        gm.createInitialBoard(players, 20);

        Programmer ana = gm.encontrarJogadorPorId(1);
        Programmer bruno = gm.encontrarJogadorPorId(2);
        ana.eliminar(5);
        bruno.eliminar(10);

        assertTrue(gm.gameIsOver());
    }

    @Test
    public void testGameIsOverEmAndamento() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        gm.createInitialBoard(players, 20);

        assertFalse(gm.gameIsOver());
    }

    @Test
    public void testGetGameResultsComVencedor() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        gm.createInitialBoard(players, 10);

        Programmer ana = gm.encontrarJogadorPorId(1);
        ana.setPosicao(10);

        ArrayList<String> results = gm.getGameResults();

        assertFalse(results.isEmpty());
        assertTrue(results.contains("THE GREAT PROGRAMMING JOURNEY"));
        assertTrue(results.contains("VENCEDOR"));
        assertTrue(results.contains("Ana"));
    }

    @Test
    public void testGetGameResultsSemVencedor() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        gm.createInitialBoard(players, 20);

        Programmer bruno = gm.encontrarJogadorPorId(2);
        bruno.eliminar(5);

        ArrayList<String> results = gm.getGameResults();

        assertTrue(results.contains("Ana"));
    }

    @Test
    public void testGetGameResultsJogoNaoTerminado() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        gm.createInitialBoard(players, 20);

        ArrayList<String> results = gm.getGameResults();
        assertTrue(results.isEmpty());
    }

    @Test
    public void testSaveAndLoadGame() throws Exception {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        String[][] abysses = {
                {"0", "1", "5"}
        };
        gm.createInitialBoard(players, 20, abysses);

        File tempFile = File.createTempFile("test-game", ".txt");
        tempFile.deleteOnExit();

        boolean saved = gm.saveGame(tempFile);
        assertTrue(saved);

        GameManager gm2 = new GameManager();
        gm2.loadGame(tempFile);

        assertEquals(gm.worldSize, gm2.worldSize);
        assertEquals(gm.contadorTurnos, gm2.contadorTurnos);
    }

    @Test
    public void testLoadGameFileNotFound() {
        File invalidFile = new File("ficheiro-inexistente.txt");

        assertThrows(FileNotFoundException.class, () -> {
            gm.loadGame(invalidFile);
        });
    }

    @Test
    public void testLoadGameInvalidFormat() {
        File invalidFile = new File("test-invalid.txt");

        try (PrintWriter pw = new PrintWriter(invalidFile)) {
            pw.println("conteudo invalido");
        } catch (IOException e) {
            fail("Erro ao criar ficheiro de teste");
        }

        assertThrows(InvalidFileException.class, () -> {
            gm.loadGame(invalidFile);
        });

        invalidFile.delete();
    }

    @Test
    public void testGetImagePngGlory() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        gm.createInitialBoard(players, 10);

        String image = gm.getImagePng(10);
        assertEquals("glory.png", image);
    }

    @Test
    public void testGetImagePngComAbismo() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        String[][] abysses = {
                {"0", "2", "5"}
        };
        gm.createInitialBoard(players, 20, abysses);

        String image = gm.getImagePng(5);
        assertNotNull(image);
    }

    @Test
    public void testGetImagePngCasaVazia() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        gm.createInitialBoard(players, 20);

        String image = gm.getImagePng(10);
        assertNull(image);
    }

    @Test
    public void testGetImagePngPosicaoInvalida() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        gm.createInitialBoard(players, 20);

        assertNull(gm.getImagePng(0));
        assertNull(gm.getImagePng(30));
    }

    @Test
    public void testGetLastDiceValue() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        gm.createInitialBoard(players, 20);

        gm.moveCurrentPlayer(5);
        assertEquals(5, gm.getLastDiceValue());
    }

    @Test
    public void testGetContadorTurnos() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        gm.createInitialBoard(players, 20);

        assertEquals(1, gm.getContadorTurnos());
    }

    @Test
    public void testContarJogadoresNaPosicao() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE", "5"},
                {"2", "Bruno", "Python", "GREEN", "5"},
                {"3", "Carlos", "C", "PURPLE", "10"}
        };
        gm.createInitialBoard(players, 20);

        assertEquals(2, gm.contarJogadoresNaPosicao(5));
        assertEquals(1, gm.contarJogadoresNaPosicao(10));
        assertEquals(0, gm.contarJogadoresNaPosicao(15));
    }

    @Test
    public void testCustomizeBoard() {
        HashMap<String, String> config = gm.customizeBoard();
        assertNotNull(config);
    }

    @Test
    public void testGetAuthorsPanel() {
        JPanel panel = gm.getAuthorsPanel();
        assertNotNull(panel);
    }

    @Test
    public void testGetToolIdByName() {
        assertEquals(0, gm.getToolIdByName("Herança"));
        assertEquals(1, gm.getToolIdByName("Programação Funcional"));
        assertEquals(2, gm.getToolIdByName("Testes unitários"));
        assertEquals(3, gm.getToolIdByName("Tratamento de Excepções"));
        assertEquals(4, gm.getToolIdByName("IDE"));
        assertEquals(5, gm.getToolIdByName("Ajuda Do Professor"));
        assertEquals(-1, gm.getToolIdByName("Ferramenta Inexistente"));
    }
}