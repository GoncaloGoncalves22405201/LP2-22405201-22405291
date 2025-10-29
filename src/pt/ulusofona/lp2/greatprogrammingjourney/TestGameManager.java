package pt.ulusofona.lp2.greatprogrammingjourney;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;

public class TestGameManager {

    GameManager gm;

    @BeforeEach
    public void setUp() {
        gm = new GameManager();
    }

    @Test
    public void testCreateInitialBoard_CenarioValido() {
        String[][] players = {
                {"1", "Ana", "C", "BLUE"},
                {"2", "Bruno", "Java", "GREEN"}
        };
        boolean resultado = gm.createInitialBoard(players, 20);
        assertTrue(resultado);
    }

    @Test
    public void testCreateInitialBoard_ValidacoesBasicas() {
        assertFalse(gm.createInitialBoard(null, 20));

        String[][] jogadorUnico = {{"1", "Ana", "C", "BLUE"}};
        assertFalse(gm.createInitialBoard(jogadorUnico, 20));

        String[][] worldSizePequeno = {
                {"1", "Ana", "C", "BLUE"},
                {"2", "Bruno", "Java", "GREEN"}
        };
        assertFalse(gm.createInitialBoard(worldSizePequeno, 3));
    }

    @Test
    public void testMoveCurrentPlayer_MovimentoEAlternancia() {
        String[][] players = {
                {"1", "Ana", "C", "BLUE"},
                {"2", "Bruno", "Java", "GREEN"}
        };
        gm.createInitialBoard(players, 20);

        assertEquals(1, gm.getCurrentPlayerID());
        assertTrue(gm.moveCurrentPlayer(3));
        assertEquals(2, gm.getCurrentPlayerID());

        String[] infoAna = gm.getProgrammerInfo(1);
        assertEquals("4", infoAna[4]);
    }

    @Test
    public void testGetProgrammerInfo_RetornaInformacaoCorreta() {
        String[][] players = {
                {"1", "Ana", "Python;C;Java", "BLUE"},
                {"2", "Bruno", "Go", "GREEN"}
        };
        gm.createInitialBoard(players, 20);

        String[] info = gm.getProgrammerInfo(1);
        assertNotNull(info);
        assertEquals(5, info.length);
        assertEquals("1", info[0]);
        assertEquals("Ana", info[1]);
        assertEquals("C;Java;Python", info[2]);
        assertEquals("Blue", info[3]);
        assertEquals("1", info[4]);

        assertNull(gm.getProgrammerInfo(999));
    }

    @Test
    public void testGetSlotInfo_PosicaoInicial() {
        String[][] players = {
                {"1", "Ana", "C", "BLUE"},
                {"2", "Bruno", "Java", "GREEN"},
                {"3", "Carlos", "Python", "PURPLE"}
        };
        gm.createInitialBoard(players, 20);

        String[] infoSlot1 = gm.getSlotInfo(1);
        assertNotNull(infoSlot1);
        assertEquals("1,2,3", infoSlot1[0]);
        assertNull(infoSlot1[1]);

        String[] infoSlot20 = gm.getSlotInfo(20);
        assertEquals("glory.png", infoSlot20[1]);
    }

    @Test
    public void testGameIsOver_EGetGameResults() {
        String[][] players = {
                {"1", "Ana", "C", "BLUE"},
                {"2", "Bruno", "Java", "GREEN"}
        };
        gm.createInitialBoard(players, 10);

        assertFalse(gm.gameIsOver());
        assertTrue(gm.getGameResults().isEmpty());

        for (int i = 0; i < 18; i++) {
            if (!gm.gameIsOver()) {
                gm.moveCurrentPlayer(1);
            }
        }

        assertTrue(gm.gameIsOver());
        ArrayList<String> results = gm.getGameResults();
        assertFalse(results.isEmpty());
        assertEquals("THE GREAT PROGRAMMING JOURNEY", results.get(0));
        assertTrue(results.contains("VENCEDOR"));
        assertTrue(results.contains("RESTANTES"));
    }

    @Test
    public void testGetImagePng_RetornaNullOuGlory() {
        String[][] players = {
                {"1", "Ana", "C", "BLUE"},
                {"2", "Bruno", "Java", "GREEN"}
        };
        gm.createInitialBoard(players, 50);

        assertNull(gm.getImagePng(25));
        assertEquals("glory.png", gm.getImagePng(50));
        assertNull(gm.getImagePng(0));
        assertNull(gm.getImagePng(51));
    }

    @Test
    public void testGetProgrammerInfoAsStr_FormatoCorreto() {
        String[][] players = {
                {"1", "Ana", "Java;Python", "BLUE"},
                {"2", "Bruno", "C", "GREEN"}
        };
        gm.createInitialBoard(players, 20);

        String infoStr = gm.getProgrammerInfoAsStr(1);
        assertEquals("1 | Ana | 1 | Java; Python | Em Jogo", infoStr);

        assertNull(gm.getProgrammerInfoAsStr(999));
    }
}
