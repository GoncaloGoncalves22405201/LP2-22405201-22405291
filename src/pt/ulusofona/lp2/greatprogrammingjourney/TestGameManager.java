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
    public void testCreateInitialBoard_Valido() {
        String[][] players = {
                {"1", "Ana", "C", "BLUE"},
                {"2", "Bruno", "Java", "GREEN"}
        };
        assertTrue(gm.createInitialBoard(players, 20));
    }

    @Test
    public void testCreateInitialBoard_PlayerInfoNull() {
        assertFalse(gm.createInitialBoard(null, 20));
    }

    @Test
    public void testCreateInitialBoard_ArrayVazio() {
        assertFalse(gm.createInitialBoard(new String[0][0], 20));
    }

    @Test
    public void testCreateInitialBoard_PoucosJogadores() {
        String[][] players = {{"1", "Ana", "C", "BLUE"}};
        assertFalse(gm.createInitialBoard(players, 20));
    }

    @Test
    public void testMoveCurrentPlayer_SemInicializar() {
        assertFalse(gm.moveCurrentPlayer(4));
    }

    @Test
    public void testMoveCurrentPlayer_DadoInvalido() {
        String[][] players = {
                {"1", "Ana", "C", "BLUE"},
                {"2", "Bruno", "Java", "GREEN"}
        };
        gm.createInitialBoard(players, 20);
        assertFalse(gm.moveCurrentPlayer(0));
        assertFalse(gm.moveCurrentPlayer(7));
    }

    @Test
    public void testMoveCurrentPlayer_Valido() {
        String[][] players = {
                {"1", "Ana", "C", "BLUE"},
                {"2", "Bruno", "Java", "GREEN"}
        };
        gm.createInitialBoard(players, 20);
        assertTrue(gm.moveCurrentPlayer(3));
    }

    @Test
    public void testGetCurrentPlayerID_Inicial() {
        String[][] players = {
                {"5", "Ana", "C", "BLUE"},
                {"1", "Bruno", "Java", "GREEN"},
                {"3", "Carlos", "Python", "PURPLE"}
        };
        gm.createInitialBoard(players, 20);
        assertEquals(1, gm.getCurrentPlayerID());
    }

    @Test
    public void testGetProgrammerInfo_Valido() {
        String[][] players = {
                {"1", "Ana", "C;Python;Java", "BLUE"},
                {"2", "Bruno", "Java", "GREEN"}
        };
        gm.createInitialBoard(players, 20);
        String[] info = gm.getProgrammerInfo(1);
        assertNotNull(info);
        assertEquals(5, info.length);
        assertEquals("1", info[0]);
        assertEquals("Ana", info[1]);
        assertEquals("C;Java;Python", info[2]);
        assertEquals("BLUE", info[3]);
        assertEquals("1", info[4]);
    }

    @Test
    public void testGetSlotInfo_PosicaoInicial() {
        String[][] players = {
                {"1", "Ana", "C", "BLUE"},
                {"2", "Bruno", "Java", "GREEN"},
                {"3", "Carlos", "Python", "PURPLE"}
        };
        gm.createInitialBoard(players, 20);
        String[] info = gm.getSlotInfo(1);
        assertNotNull(info);
        assertEquals("1,2,3", info[0]);
    }

    @Test
    public void testGameIsOver_Inicial() {
        String[][] players = {
                {"1", "Ana", "C", "BLUE"},
                {"2", "Bruno", "Java", "GREEN"}
        };
        gm.createInitialBoard(players, 20);
        assertFalse(gm.gameIsOver());
    }

    @Test
    public void testGetAuthorsPanel_RetornaNull() {
        assertNull(gm.getAuthorsPanel());
    }
}