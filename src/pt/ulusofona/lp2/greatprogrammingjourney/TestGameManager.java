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
    public void testCreateInitialBoard_MuitosJogadores() {
        String[][] players = {
                {"1", "Ana", "C", "BLUE"},
                {"2", "Bruno", "Java", "GREEN"},
                {"3", "Carlos", "Python", "PURPLE"},
                {"4", "Diana", "C++", "BROWN"},
                {"5", "Eduardo", "Go", "BLUE"}
        };
        assertFalse(gm.createInitialBoard(players, 20));
    }

    @Test
    public void testCreateInitialBoard_IDInvalido() {
        String[][] players = {{"abc", "Ana", "C", "BLUE"}};
        assertFalse(gm.createInitialBoard(players, 20));
    }

    @Test
    public void testCreateInitialBoard_IDsDuplicados() {
        String[][] players = {
                {"1", "Ana", "C", "BLUE"},
                {"1", "Bruno", "Java", "GREEN"}
        };
        assertFalse(gm.createInitialBoard(players, 20));
    }

    @Test
    public void testCreateInitialBoard_NomeVazio() {
        String[][] players = {{"1", "", "C", "BLUE"}};
        assertFalse(gm.createInitialBoard(players, 20));
    }

    @Test
    public void testCreateInitialBoard_WorldSizeNegativo() {
        String[][] players = {
                {"1", "Ana", "C", "BLUE"},
                {"2", "Bruno", "Java", "GREEN"}
        };
        assertFalse(gm.createInitialBoard(players, -10));
    }

    @Test
    public void testCreateInitialBoard_CorInvalida() {
        String[][] players = {{"1", "Ana", "C", "RED"}, {"2", "Bruno", "Java", "GREEN"}};
        assertFalse(gm.createInitialBoard(players, 20));
    }

    @Test
    public void testCreateInitialBoard_CoresDuplicadas() {
        String[][] players = {
                {"1", "Ana", "C", "BLUE"},
                {"2", "Bruno", "Java", "BLUE"}
        };
        assertFalse(gm.createInitialBoard(players, 20));
    }

    @Test
    public void testCreateInitialBoard_LinguagensVazias() {
        String[][] players = {{"1", "Ana", "", "BLUE"}, {"2", "Bruno", "Java", "GREEN"}};
        assertFalse(gm.createInitialBoard(players, 20));
    }

    @Test
    public void testCreateInitialBoard_WorldSizeMuitoPequeno() {
        String[][] players = {
                {"1", "Ana", "C", "BLUE"},
                {"2", "Bruno", "Java", "GREEN"}
        };
        assertFalse(gm.createInitialBoard(players, 3));
    }

    @Test
    public void testCreateInitialBoard_WorldSizeMinimo() {
        String[][] players = {
                {"1", "Ana", "C", "BLUE"},
                {"2", "Bruno", "Java", "GREEN"}
        };
        assertTrue(gm.createInitialBoard(players, 4));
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
    public void testGetCurrentPlayerID_SemInicializar() {
        assertEquals(-1, gm.getCurrentPlayerID());
    }

    @Test
    public void testMoveCurrentPlayer_MudaTurno() {
        String[][] players = {
                {"1", "Ana", "C", "BLUE"},
                {"3", "Bruno", "Java", "GREEN"},
                {"5", "Carlos", "Python", "PURPLE"}
        };
        gm.createInitialBoard(players, 50);

        assertEquals(1, gm.getCurrentPlayerID());
        gm.moveCurrentPlayer(4);
        assertEquals(3, gm.getCurrentPlayerID());
        gm.moveCurrentPlayer(2);
        assertEquals(5, gm.getCurrentPlayerID());
        gm.moveCurrentPlayer(6);
        assertEquals(1, gm.getCurrentPlayerID());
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
    public void testGameIsOver_SemInicializar() {
        assertFalse(gm.gameIsOver());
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
        assertEquals("1", info[0]);
        assertEquals("Ana", info[1]);
        assertEquals("BLUE", info[2]);
        assertEquals("C;Java;Python", info[3]);
        assertEquals("1", info[4]);
        assertEquals("Em Jogo", info[5]);
    }

    @Test
    public void testGetProgrammerInfoAsStr_Formato() {
        String[][] players = {
                {"1", "Ana", "C;Python;Java", "BLUE"},
                {"2", "Bruno", "Java", "GREEN"}
        };
        gm.createInitialBoard(players, 20);

        String info = gm.getProgrammerInfoAsStr(1);
        assertEquals("1 | Ana | 1 | C; Java; Python | Em Jogo", info);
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
    public void testGetSlotInfo_CasaVazia() {
        String[][] players = {
                {"1", "Ana", "C", "BLUE"},
                {"2", "Bruno", "Java", "GREEN"}
        };
        gm.createInitialBoard(players, 20);

        String[] info = gm.getSlotInfo(10);
        assertNotNull(info);
        assertEquals("", info[0]);
        assertNull(info[1]);
    }

    @Test
    public void testGetImagePng_CasaFinal() {
        String[][] players = {
                {"1", "Ana", "C", "BLUE"},
                {"2", "Bruno", "Java", "GREEN"}
        };
        gm.createInitialBoard(players, 100);

        assertEquals("glory.png", gm.getImagePng(100));
    }

    @Test
    public void testGetGameResults_JogoNaoTerminou() {
        String[][] players = {
                {"1", "Ana", "C", "BLUE"},
                {"2", "Bruno", "Java", "GREEN"}
        };
        gm.createInitialBoard(players, 20);

        ArrayList<String> results = gm.getGameResults();
        assertTrue(results.isEmpty());
    }

    @Test
    public void testGetGameResults_SemInicializar() {
        ArrayList<String> results = gm.getGameResults();
        assertTrue(results.isEmpty());
    }

    @Test
    public void testCustomizeBoard_RetornaHashMapVazio() {
        HashMap<String, String> custom = gm.customizeBoard();
        assertNotNull(custom);
        assertTrue(custom.isEmpty());
    }

    @Test
    public void testGetAuthorsPanel_RetornaNull() {
        assertNull(gm.getAuthorsPanel());
    }
}