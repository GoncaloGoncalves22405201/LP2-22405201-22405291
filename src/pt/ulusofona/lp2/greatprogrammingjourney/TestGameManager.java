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
}