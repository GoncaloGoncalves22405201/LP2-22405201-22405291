package pt.ulusofona.lp2.greatprogrammingjourney;

import org.junit.jupiter.api.*;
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
        assertEquals("Herança", slotInfo[1]);
        assertEquals("T:0", slotInfo[2]);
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
    public void testStackOverflowAbyss() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"},
                {"3", "Carlos", "C", "PURPLE"}
        };
        String[][] abysses = {
                {"0", "10", "15"}
        };
        gm.createInitialBoard(players, 50, abysses);

        gm.moveCurrentPlayer(14);
        String mensagem = gm.reactToAbyssOrTool();

        Programmer ana = gm.encontrarJogadorPorId(1);
        assertTrue(ana.getPosicao() != 15);
    }

    @Test
    public void testCustomizeBoardHasNewAbyss() {
        HashMap<String, String> config = gm.customizeBoard();
        assertEquals("true", config.get("hasNewAbyss"));
    }

    @Test
    public void testInvalidFileExceptionLancada() {
        File invalidFile = new File("test-files/invalid.txt");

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
    public void testProgrammerComFerramentasEHistorico() {
        Programmer p = new Programmer(1, "Ana", "Java", "BLUE");

        assertEquals(1, p.getHistoricoPosicoes().size());
        assertEquals(1, p.getHistoricoPosicoes().get(0).intValue());

        p.setPosicao(5);
        assertEquals(2, p.getHistoricoPosicoes().size());
        assertEquals(5, p.getPosicao());
    }

    @Test
    public void testProgrammerEliminacao() {
        Programmer p = new Programmer(1, "Ana", "Java", "BLUE");

        assertTrue(p.isAlive());
        assertEquals("Em Jogo", p.getEstado());

        p.eliminar(10);

        assertFalse(p.isAlive());
        assertEquals("Derrotado", p.getEstado());
        assertEquals(10, p.getTurnoEliminacao());
    }
}