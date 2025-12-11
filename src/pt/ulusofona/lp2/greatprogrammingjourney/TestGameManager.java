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
    public void testConstructor() {
        assertNull(gm.jogadores);
        assertEquals(0, gm.contadorTurnos);
        assertEquals(0, gm.indiceJogadorAtual);
        assertEquals(0, gm.worldSize);
        assertEquals(0, gm.lastDiceValue);
        assertNotNull(gm.elementos);
    }

    @Test
    public void testCreateInitialBoardValido() {
        String[][] players = {{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}};
        assertTrue(gm.createInitialBoard(players, 20));
        assertEquals(20, gm.worldSize);
        assertEquals(1, gm.contadorTurnos);
        assertEquals(2, gm.jogadores.size());
    }

    @Test
    public void testCreateInitialBoardPlayerInfoNull() {
        assertFalse(gm.createInitialBoard(null, 20));
    }

    @Test
    public void testCreateInitialBoardPlayerInfoVazio() {
        assertFalse(gm.createInitialBoard(new String[][]{}, 20));
    }

    @Test
    public void testCreateInitialBoardMenosDe2Jogadores() {
        assertFalse(gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}}, 20));
    }

    @Test
    public void testCreateInitialBoardMaisDe4Jogadores() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"},
                {"3", "Carlos", "C", "PURPLE"}, {"4", "Diana", "Ruby", "BROWN"},
                {"5", "Eduardo", "Go", "BLUE"}
        };
        assertFalse(gm.createInitialBoard(players, 20));
    }

    @Test
    public void testCreateInitialBoardJogadorNull() {
        assertFalse(gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, null}, 20));
    }

    @Test
    public void testCreateInitialBoardJogadorTamanhoInvalido() {
        assertFalse(gm.createInitialBoard(new String[][]{{"1", "Ana", "Java"}, {"2", "Bruno", "Python", "GREEN"}}, 20));
    }

    @Test
    public void testCreateInitialBoardCampoNull() {
        assertFalse(gm.createInitialBoard(new String[][]{{"1", null, "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20));
    }

    @Test
    public void testCreateInitialBoardIdDuplicado() {
        assertFalse(gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"1", "Bruno", "Python", "GREEN"}}, 20));
    }

    @Test
    public void testCreateInitialBoardIdInvalido() {
        assertFalse(gm.createInitialBoard(new String[][]{{"abc", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20));
    }

    @Test
    public void testCreateInitialBoardIdMenorQue1() {
        assertFalse(gm.createInitialBoard(new String[][]{{"0", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20));
    }

    @Test
    public void testCreateInitialBoardNomeDuplicado() {
        assertFalse(gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Ana", "Python", "GREEN"}}, 20));
    }

    @Test
    public void testCreateInitialBoardNomeVazio() {
        assertFalse(gm.createInitialBoard(new String[][]{{"1", "", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20));
    }

    @Test
    public void testCreateInitialBoardLinguagensVazia() {
        assertFalse(gm.createInitialBoard(new String[][]{{"1", "Ana", "", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20));
    }

    @Test
    public void testCreateInitialBoardCorInvalida() {
        assertFalse(gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "RED"}, {"2", "Bruno", "Python", "GREEN"}}, 20));
    }

    @Test
    public void testCreateInitialBoardCorDuplicada() {
        assertFalse(gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "BLUE"}}, 20));
    }

    @Test
    public void testCreateInitialBoardCorVazia() {
        assertFalse(gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", ""}, {"2", "Bruno", "Python", "GREEN"}}, 20));
    }

    @Test
    public void testCreateInitialBoardWorldSizeZero() {
        assertFalse(gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 0));
    }

    @Test
    public void testCreateInitialBoardWorldSizeNegativo() {
        assertFalse(gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, -10));
    }

    @Test
    public void testCreateInitialBoardWorldSizeMenorQue2xJogadores() {
        assertFalse(gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 3));
    }

    @Test
    public void testCreateInitialBoardComPosicaoInicial() {
        String[][] players = {{"1", "Ana", "Java", "BLUE", "5"}, {"2", "Bruno", "Python", "GREEN", "10"}};
        assertTrue(gm.createInitialBoard(players, 20));
        assertEquals(5, gm.encontrarJogadorPorId(1).getPosicao());
    }

    @Test
    public void testCreateInitialBoardPosicaoInicialInvalida() {
        String[][] players = {{"1", "Ana", "Java", "BLUE", "25"}, {"2", "Bruno", "Python", "GREEN"}};
        assertTrue(gm.createInitialBoard(players, 20));
        assertEquals(1, gm.encontrarJogadorPorId(1).getPosicao());
    }

    @Test
    public void testCreateInitialBoardPosicaoInicialNaoNumerica() {
        String[][] players = {{"1", "Ana", "Java", "BLUE", "abc"}, {"2", "Bruno", "Python", "GREEN"}};
        assertTrue(gm.createInitialBoard(players, 20));
        assertEquals(1, gm.encontrarJogadorPorId(1).getPosicao());
    }

    @Test
    public void testCreateInitialBoardComAbismosEFerramentas() {
        String[][] players = {{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}};
        String[][] elements = {{"0", "1", "5"}, {"1", "0", "10"}};
        assertTrue(gm.createInitialBoard(players, 20, elements));
        assertEquals(2, gm.elementos.size());
    }

    @Test
    public void testCreateInitialBoardAbismoElementoNull() {
        assertFalse(gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20, new String[][]{null}));
    }

    @Test
    public void testCreateInitialBoardAbismoTamanhoInvalido() {
        assertFalse(gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20, new String[][]{{"0", "1"}}));
    }

    @Test
    public void testCreateInitialBoardAbismoTipoInvalido() {
        assertFalse(gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20, new String[][]{{"2", "1", "5"}}));
    }

    @Test
    public void testCreateInitialBoardAbismoIdInvalido() {
        assertFalse(gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20, new String[][]{{"0", "11", "5"}}));
    }

    @Test
    public void testCreateInitialBoardFerramentaIdInvalida() {
        assertFalse(gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20, new String[][]{{"1", "7", "5"}}));
    }

    @Test
    public void testCreateInitialBoardPosicaoElementoInvalida() {
        assertFalse(gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20, new String[][]{{"0", "1", "25"}}));
    }

    @Test
    public void testCreateInitialBoardElementoNumberFormatException() {
        assertFalse(gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20, new String[][]{{"abc", "1", "5"}}));
    }

    @Test
    public void testCreateInitialBoardAbismoIdNegativo() {
        assertFalse(gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20, new String[][]{{"0", "-1", "5"}}));
    }

    @Test
    public void testCreateInitialBoardFerramentaIdNegativa() {
        assertFalse(gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20, new String[][]{{"1", "-1", "5"}}));
    }

    @Test
    public void testCreateInitialBoardPosicaoElementoZero() {
        assertFalse(gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20, new String[][]{{"0", "1", "0"}}));
    }

    @Test
    public void testCriarElementoTodosAbismos() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20);
        for (int i = 0; i <= 10; i++) {
            assertNotNull(gm.criarElemento(0, i, 5));
        }
    }

    @Test
    public void testCriarElementoTodasFerramentas() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20);
        for (int i = 0; i <= 6; i++) {
            assertNotNull(gm.criarElemento(1, i, 5));
        }
    }

    @Test
    public void testCriarElementoTipoInvalido() {
        assertNull(gm.criarElemento(2, 0, 5));
    }

    @Test
    public void testCriarElementoIdAbismoInvalido() {
        assertNull(gm.criarElemento(0, 99, 5));
    }

    @Test
    public void testCriarElementoIdFerramentaInvalida() {
        assertNull(gm.criarElemento(1, 99, 5));
    }

    @Test
    public void testGetImagePngWorldSizeZero() {
        assertNull(gm.getImagePng(5));
    }

    @Test
    public void testGetImagePngPosicaoInvalida() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20);
        assertNull(gm.getImagePng(0));
        assertNull(gm.getImagePng(21));
    }

    @Test
    public void testGetImagePngGlory() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20);
        assertEquals("glory.png", gm.getImagePng(20));
    }

    @Test
    public void testGetImagePngElementosNull() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20);
        gm.elementos = null;
        assertNull(gm.getImagePng(5));
    }

    @Test
    public void testGetImagePngComAbismo() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20, new String[][]{{"0", "1", "5"}});
        assertNotNull(gm.getImagePng(5));
    }

    @Test
    public void testGetImagePngSemElemento() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20);
        assertNull(gm.getImagePng(5));
    }

    @Test
    public void testGetProgrammerInfoJogadoresNull() {
        assertNull(gm.getProgrammerInfo(1));
    }

    @Test
    public void testGetProgrammerInfoJogadoresVazio() {
        gm.jogadores = new ArrayList<>();
        assertNull(gm.getProgrammerInfo(1));
    }

    @Test
    public void testGetProgrammerInfoIdInexistente() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20);
        assertNull(gm.getProgrammerInfo(99));
    }

    @Test
    public void testGetProgrammerInfoValido() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java;Python", "BLUE"}, {"2", "Bruno", "C", "GREEN"}}, 20);
        String[] info = gm.getProgrammerInfo(1);
        assertNotNull(info);
        assertEquals(7, info.length);
        assertEquals("1", info[0]);
        assertEquals("Ana", info[1]);
        assertEquals("Java;Python", info[2]);
    }

    @Test
    public void testGetProgrammerInfoComUmaLinguagem() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Python", "BLUE"}, {"2", "Bruno", "Java", "GREEN"}}, 20);
        String[] info = gm.getProgrammerInfo(1);
        assertEquals("Python", info[2]);
    }

    @Test
    public void testGetProgrammerInfoAsStrJogadoresNull() {
        assertNull(gm.getProgrammerInfoAsStr(1));
    }

    @Test
    public void testGetProgrammerInfoAsStrJogadoresVazio() {
        gm.jogadores = new ArrayList<>();
        assertNull(gm.getProgrammerInfoAsStr(1));
    }

    @Test
    public void testGetProgrammerInfoAsStrIdInexistente() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20);
        assertNull(gm.getProgrammerInfoAsStr(99));
    }

    @Test
    public void testGetProgrammerInfoAsStrValido() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java;Python", "BLUE"}, {"2", "Bruno", "C", "GREEN"}}, 20);
        String info = gm.getProgrammerInfoAsStr(1);
        assertNotNull(info);
        assertTrue(info.contains("Ana"));
        assertTrue(info.contains("Java; Python"));
    }

    @Test
    public void testGetProgrammersInfoJogadoresNull() {
        assertEquals("", gm.getProgrammersInfo());
    }

    @Test
    public void testGetProgrammersInfoJogadoresVazio() {
        gm.jogadores = new ArrayList<>();
        assertEquals("", gm.getProgrammersInfo());
    }

    @Test
    public void testGetProgrammersInfoApenasVivos() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20);
        String info = gm.getProgrammersInfo();
        assertTrue(info.contains("Ana"));
        assertTrue(info.contains("Bruno"));
    }

    @Test
    public void testGetProgrammersInfoComJogadorMorto() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20);
        gm.encontrarJogadorPorId(1).eliminar(5);
        String info = gm.getProgrammersInfo();
        assertFalse(info.contains("Ana"));
        assertTrue(info.contains("Bruno"));
    }

    @Test
    public void testGetSlotInfoWorldSizeZero() {
        String[] info = gm.getSlotInfo(5);
        assertEquals("", info[0]);
        assertEquals("", info[1]);
        assertEquals("", info[2]);
    }

    @Test
    public void testGetSlotInfoPosicaoInvalida() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20);
        assertEquals("", gm.getSlotInfo(0)[0]);
        assertEquals("", gm.getSlotInfo(21)[0]);
    }

    @Test
    public void testGetSlotInfoJogadoresNull() {
        gm.worldSize = 20;
        assertEquals("", gm.getSlotInfo(5)[0]);
    }

    @Test
    public void testGetSlotInfoComJogadores() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN", "1"}}, 20);
        String[] info = gm.getSlotInfo(1);
        assertTrue(info[0].contains("1") && info[0].contains("2"));
    }

    @Test
    public void testGetSlotInfoComTresJogadores() {
        gm.createInitialBoard(new String[][]{
                {"1", "Ana", "Java", "BLUE", "5"},
                {"2", "Bruno", "Python", "GREEN", "5"},
                {"3", "Carlos", "C", "PURPLE", "5"}
        }, 20);
        String[] info = gm.getSlotInfo(5);
        assertTrue(info[0].contains("1") && info[0].contains("2") && info[0].contains("3"));
    }

    @Test
    public void testGetSlotInfoComAbismo() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20, new String[][]{{"0", "2", "5"}});
        String[] info = gm.getSlotInfo(5);
        assertEquals("Exception", info[1]);
        assertEquals("A:2", info[2]);
    }

    @Test
    public void testGetSlotInfoComFerramenta() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20, new String[][]{{"1", "0", "8"}});
        String[] info = gm.getSlotInfo(8);
        assertEquals("Herança", info[1]);
        assertEquals("T:0", info[2]);
    }

    @Test
    public void testGetSlotInfoSemElemento() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20);
        String[] info = gm.getSlotInfo(5);
        assertEquals("", info[1]);
        assertEquals("", info[2]);
    }

    @Test
    public void testGetCurrentPlayerIDJogadoresNull() {
        assertEquals(0, gm.getCurrentPlayerID());
    }

    @Test
    public void testGetCurrentPlayerIDJogadoresVazio() {
        gm.jogadores = new ArrayList<>();
        assertEquals(0, gm.getCurrentPlayerID());
    }

    @Test
    public void testGetCurrentPlayerIDValido() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20);
        assertEquals(1, gm.getCurrentPlayerID());
    }

    @Test
    public void testMoveCurrentPlayerJogadoresNull() {
        assertFalse(gm.moveCurrentPlayer(3));
    }

    @Test
    public void testMoveCurrentPlayerJogadoresVazio() {
        gm.jogadores = new ArrayList<>();
        assertFalse(gm.moveCurrentPlayer(3));
    }

    @Test
    public void testMoveCurrentPlayerNrSpacesMenorQue1() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20);
        assertFalse(gm.moveCurrentPlayer(0));
    }

    @Test
    public void testMoveCurrentPlayerNrSpacesMaiorQue6() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20);
        assertFalse(gm.moveCurrentPlayer(7));
    }

    @Test
    public void testMoveCurrentPlayerGameOver() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 10);
        gm.encontrarJogadorPorId(1).setPosicao(10);
        assertFalse(gm.moveCurrentPlayer(3));
    }

    @Test
    public void testMoveCurrentPlayerComJogadorPreso() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20);
        gm.encontrarJogadorPorId(1).setPreso(true);
        assertFalse(gm.moveCurrentPlayer(3));
    }

    @Test
    public void testMoveCurrentPlayerAssemblyMaisDe2() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Assembly", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20);
        assertFalse(gm.moveCurrentPlayer(3));
    }

    @Test
    public void testMoveCurrentPlayerAssembly1Casa() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Assembly", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20);
        assertTrue(gm.moveCurrentPlayer(1));
        assertEquals(2, gm.encontrarJogadorPorId(1).getPosicao());
    }

    @Test
    public void testMoveCurrentPlayerAssembly2Casas() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Assembly", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20);
        assertTrue(gm.moveCurrentPlayer(2));
    }

    @Test
    public void testMoveCurrentPlayerCMaisDe3() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "C", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20);
        assertFalse(gm.moveCurrentPlayer(4));
    }

    @Test
    public void testMoveCurrentPlayerC1Casa() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "C", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20);
        assertTrue(gm.moveCurrentPlayer(1));
    }

    @Test
    public void testMoveCurrentPlayerC2Casas() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "C", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20);
        assertTrue(gm.moveCurrentPlayer(2));
    }

    @Test
    public void testMoveCurrentPlayerC3Casas() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "C", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20);
        assertTrue(gm.moveCurrentPlayer(3));
    }

    @Test
    public void testMoveCurrentPlayerValido() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20);
        assertTrue(gm.moveCurrentPlayer(3));
        assertEquals(4, gm.encontrarJogadorPorId(1).getPosicao());
        assertEquals(3, gm.lastDiceValue);
    }

    @Test
    public void testMoveCurrentPlayerUltrapassaWorldSize() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE", "18"}, {"2", "Bruno", "Python", "GREEN"}}, 20);
        assertTrue(gm.moveCurrentPlayer(5));
        assertEquals(17, gm.encontrarJogadorPorId(1).getPosicao());
    }

    @Test
    public void testMoveCurrentPlayerExatamenteNoWorldSize() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE", "17"}, {"2", "Bruno", "Python", "GREEN"}}, 20);
        assertTrue(gm.moveCurrentPlayer(3));
        assertEquals(20, gm.encontrarJogadorPorId(1).getPosicao());
    }

    @Test
    public void testReactToAbyssOrToolJogadoresNull() {
        assertNull(gm.reactToAbyssOrTool());
    }

    @Test
    public void testReactToAbyssOrToolJogadoresVazio() {
        gm.jogadores = new ArrayList<>();
        assertNull(gm.reactToAbyssOrTool());
    }

    @Test
    public void testReactToAbyssOrToolComFerramenta() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20, new String[][]{{"1", "0", "5"}});
        gm.moveCurrentPlayer(4);
        String mensagem = gm.reactToAbyssOrTool();
        assertNotNull(mensagem);
        assertTrue(mensagem.contains("agarrou"));
        assertTrue(gm.encontrarJogadorPorId(1).possuiFerramenta(0));
    }

    @Test
    public void testReactToAbyssOrToolFerramentaJaPossuida() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20, new String[][]{{"1", "0", "5"}});
        gm.encontrarJogadorPorId(1).adicionarFerramenta((Tool) gm.elementos.get(0));
        gm.moveCurrentPlayer(4);
        assertNotNull(gm.reactToAbyssOrTool());
    }

    @Test
    public void testReactToAbyssOrToolLibertaJogadorPreso() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN", "5"}}, 20);
        gm.encontrarJogadorPorId(2).setPreso(true);
        gm.moveCurrentPlayer(4);
        gm.reactToAbyssOrTool();
        assertFalse(gm.encontrarJogadorPorId(2).isPreso());
    }

    @Test
    public void testReactToAbyssOrToolComAbismo() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20, new String[][]{{"0", "2", "5"}});
        gm.moveCurrentPlayer(4);
        String mensagem = gm.reactToAbyssOrTool();
        assertNotNull(mensagem);
        assertTrue(mensagem.contains("caiu"));
    }

    @Test
    public void testReactToAbyssOrToolSegmentationFaultComDoisJogadores() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN", "5"}}, 20, new String[][]{{"0", "9", "5"}});
        gm.moveCurrentPlayer(4);
        assertNotNull(gm.reactToAbyssOrTool());
    }

    @Test
    public void testReactToAbyssOrToolSegmentationFaultComUmJogador() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20, new String[][]{{"0", "9", "5"}});
        gm.moveCurrentPlayer(4);
        assertEquals("Jogador caiu em Segmentation Fault", gm.reactToAbyssOrTool());
    }

    @Test
    public void testReactToAbyssOrToolComProtecao() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20,
                new String[][]{{"1", "1", "3"}, {"0", "8", "5"}});
        gm.moveCurrentPlayer(2);
        gm.reactToAbyssOrTool();
        gm.moveCurrentPlayer(1);
        gm.reactToAbyssOrTool();
        gm.moveCurrentPlayer(2);
        gm.reactToAbyssOrTool();
        assertEquals(5, gm.encontrarJogadorPorId(1).getPosicao());
        assertEquals("Em Jogo", gm.encontrarJogadorPorId(1).getEstado());
    }

    @Test
    public void testReactToAbyssOrToolJogadorEliminado() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20, new String[][]{{"0", "7", "5"}});
        gm.moveCurrentPlayer(4);
        assertTrue(gm.reactToAbyssOrTool().contains("eliminado"));
    }

    @Test
    public void testReactToAbyssOrToolJogadorPreso() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20, new String[][]{{"0", "8", "5"}});
        gm.moveCurrentPlayer(4);
        assertTrue(gm.reactToAbyssOrTool().contains("preso"));
    }

    @Test
    public void testReactToAbyssOrToolJogadorRecua() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20, new String[][]{{"0", "1", "5"}});
        gm.moveCurrentPlayer(4);
        assertTrue(gm.reactToAbyssOrTool().contains("recuou"));
    }

    @Test
    public void testReactToAbyssOrToolCasaVazia() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20);
        gm.moveCurrentPlayer(4);
        assertNull(gm.reactToAbyssOrTool());
    }

    @Test
    public void testReactToAbyssOrToolIncrementaTurnos() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20);
        int turnosAntes = gm.contadorTurnos;
        gm.moveCurrentPlayer(3);
        gm.reactToAbyssOrTool();
        assertEquals(turnosAntes + 1, gm.contadorTurnos);
    }

    @Test
    public void testGameIsOverJogadoresNull() {
        assertFalse(gm.gameIsOver());
    }

    @Test
    public void testGameIsOverJogadoresVazio() {
        gm.jogadores = new ArrayList<>();
        assertFalse(gm.gameIsOver());
    }

    @Test
    public void testGameIsOverComVencedor() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 10);
        gm.encontrarJogadorPorId(1).setPosicao(10);
        assertTrue(gm.gameIsOver());
    }

    @Test
    public void testGameIsOverApenasUmVivo() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20);
        gm.encontrarJogadorPorId(2).eliminar(5);
        assertTrue(gm.gameIsOver());
    }

    @Test
    public void testGameIsOverTodosEliminados() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20);
        gm.encontrarJogadorPorId(1).eliminar(5);
        gm.encontrarJogadorPorId(2).eliminar(10);
        assertTrue(gm.gameIsOver());
    }

    @Test
    public void testGameIsOverJogoEmAndamento() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20);
        assertFalse(gm.gameIsOver());
    }

    @Test
    public void testGetGameResultsJogadoresNull() {
        assertTrue(gm.getGameResults().isEmpty());
    }

    @Test
    public void testGetGameResultsJogadoresVazio() {
        gm.jogadores = new ArrayList<>();
        assertTrue(gm.getGameResults().isEmpty());
    }

    @Test
    public void testGetGameResultsJogoNaoTerminou() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20);
        assertTrue(gm.getGameResults().isEmpty());
    }

    @Test
    public void testGetGameResultsComVencedor() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 10);
        gm.encontrarJogadorPorId(1).setPosicao(10);
        ArrayList<String> results = gm.getGameResults();
        assertTrue(results.contains("Ana"));
        assertTrue(results.contains("VENCEDOR"));
    }

    @Test
    public void testGetGameResultsSemVencedorUmVivo() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20);
        gm.encontrarJogadorPorId(2).eliminar(5);
        assertTrue(gm.getGameResults().contains("Ana"));
    }

    @Test
    public void testSaveAndLoadGame() throws Exception {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20, new String[][]{{"0", "1", "5"}});
        File tempFile = File.createTempFile("test-game", ".txt");
        tempFile.deleteOnExit();
        assertTrue(gm.saveGame(tempFile));
        GameManager gm2 = new GameManager();
        gm2.loadGame(tempFile);
        assertEquals(gm.worldSize, gm2.worldSize);
    }

    @Test
    public void testLoadGameFileNotFound() {
        assertThrows(FileNotFoundException.class, () -> gm.loadGame(new File("non-existent.txt")));
    }

    @Test
    public void testLoadGameInvalidFormat() throws IOException {
        File tempFile = File.createTempFile("test-invalid", ".txt");
        tempFile.deleteOnExit();
        try (PrintWriter pw = new PrintWriter(tempFile)) {
            pw.println("invalid");
        }
        assertThrows(InvalidFileException.class, () -> gm.loadGame(tempFile));
    }

    @Test
    public void testSaveGameIOException() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20);
        assertFalse(gm.saveGame(new File("/invalid/path/file.txt")));
    }

    @Test
    public void testCustomizeBoard() {
        HashMap<String, String> config = gm.customizeBoard();
        assertEquals("true", config.get("hasNewAbyss"));
        assertEquals("true", config.get("hasNewTool"));
    }

    @Test
    public void testAvancarProximoJogador() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}, {"3", "Carlos", "C", "PURPLE"}}, 20);
        gm.avancarProximoJogador();
        assertEquals(2, gm.getCurrentPlayerID());
    }

    @Test
    public void testAvancarProximoJogadorComMortos() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}, {"3", "Carlos", "C", "PURPLE"}}, 20);
        gm.encontrarJogadorPorId(2).eliminar(5);
        gm.avancarProximoJogador();
        assertEquals(3, gm.getCurrentPlayerID());
    }

    @Test
    public void testEncontrarJogadorPorIdExistente() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20);
        assertEquals("Ana", gm.encontrarJogadorPorId(1).getNome());
    }

    @Test
    public void testEncontrarJogadorPorIdInexistente() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20);
        assertNull(gm.encontrarJogadorPorId(99));
    }

    @Test
    public void testGetToolIdByName() {
        assertEquals(0, gm.getToolIdByName("Herança"));
        assertEquals(1, gm.getToolIdByName("Programação Funcional"));
        assertEquals(2, gm.getToolIdByName("Testes unitários"));
        assertEquals(3, gm.getToolIdByName("Tratamento de Excepções"));
        assertEquals(4, gm.getToolIdByName("IDE"));
        assertEquals(5, gm.getToolIdByName("Ajuda Do Professor"));
        assertEquals(6, gm.getToolIdByName("Debugger"));
        assertEquals(-1, gm.getToolIdByName("Unknown"));
    }

    @Test
    public void testGetAuthorsPanel() {
        JPanel panel = gm.getAuthorsPanel();
        assertNotNull(panel);
        assertEquals(2, panel.getComponentCount());
    }

    @Test
    public void testRaceConditionAbyssGetName() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20, new String[][]{{"0", "10", "5"}});
        assertEquals("Race Condition", gm.getElementoNaPosicao(5).getName());
    }

    @Test
    public void testRaceConditionAbyssGetImageName() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20, new String[][]{{"0", "10", "5"}});
        assertEquals("race-condition.png", gm.getElementoNaPosicao(5).getImageName());
    }

    @Test
    public void testRaceConditionAbyssGetId() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20, new String[][]{{"0", "10", "5"}});
        BoardElement elemento = gm.getElementoNaPosicao(5);
        assertEquals(10, elemento.getId());
        assertTrue(elemento.isAbyss());
    }

    @Test
    public void testDebuggerToolGetName() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20, new String[][]{{"1", "6", "5"}});
        assertEquals("Debugger", gm.getElementoNaPosicao(5).getName());
    }

    @Test
    public void testDebuggerToolGetImageName() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20, new String[][]{{"1", "6", "5"}});
        assertEquals("debugger.png", gm.getElementoNaPosicao(5).getImageName());
    }

    @Test
    public void testDebuggerProtegeDaRaceCondition() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20,
                new String[][]{{"1", "6", "3"}, {"0", "10", "5"}});
        gm.moveCurrentPlayer(2);
        gm.reactToAbyssOrTool();
        gm.moveCurrentPlayer(1);
        gm.reactToAbyssOrTool();
        gm.moveCurrentPlayer(2);
        gm.reactToAbyssOrTool();
        assertEquals(5, gm.encontrarJogadorPorId(1).getPosicao());
    }

    @Test
    public void testRaceConditionEDebuggerJuntos() {
        assertTrue(gm.createInitialBoard(
                new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20,
                new String[][]{{"0", "10", "5"}, {"1", "6", "8"}}));
        assertEquals(2, gm.elementos.size());
    }

    @Test
    public void testCriarTodosOsAbismos() {
        String[][] players = {{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}};
        String[][] abysses = {{"0", "0", "2"}, {"0", "1", "3"}, {"0", "2", "4"}, {"0", "3", "5"},
                {"0", "4", "6"}, {"0", "5", "7"}, {"0", "6", "8"}, {"0", "7", "9"},
                {"0", "8", "10"}, {"0", "9", "11"}, {"0", "10", "12"}};
        assertTrue(gm.createInitialBoard(players, 30, abysses));
        assertEquals(11, gm.elementos.size());
        for (int i = 0; i <= 10; i++) {
            assertEquals(i, gm.getElementoNaPosicao(i + 2).getId());
        }
    }

    @Test
    public void testCriarTodasAsFerramentas() {
        String[][] players = {{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}};
        String[][] tools = {{"1", "0", "2"}, {"1", "1", "3"}, {"1", "2", "4"}, {"1", "3", "5"},
                {"1", "4", "6"}, {"1", "5", "7"}, {"1", "6", "8"}};
        assertTrue(gm.createInitialBoard(players, 30, tools));
        assertEquals(7, gm.elementos.size());
    }

    @Test
    public void testGetProgrammerInfoComMultiplasLinguagens() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Python;Java;C", "BLUE"}, {"2", "Bruno", "Ruby", "GREEN"}}, 20);
        String[] info = gm.getProgrammerInfo(1);
        assertEquals("C;Java;Python", info[2]);
    }

    @Test
    public void testGetProgrammerInfoAsStrComMultiplasLinguagens() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Rust;Go;Python", "BLUE"}, {"2", "Bruno", "Ruby", "GREEN"}}, 20);
        String info = gm.getProgrammerInfoAsStr(1);
        assertTrue(info.contains("Go; Python; Rust"));
    }

    @Test
    public void testGetProgrammersInfoComTresJogadores() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}, {"3", "Carlos", "C", "PURPLE"}}, 20);
        String info = gm.getProgrammersInfo();
        assertTrue(info.contains("Ana") && info.contains("Bruno") && info.contains("Carlos"));
    }

    @Test
    public void testGetSlotInfoComTresJogadoresNaMesmaPosicao() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE", "5"}, {"2", "Bruno", "Python", "GREEN", "5"}, {"3", "Carlos", "C", "PURPLE", "5"}}, 20);
        String[] info = gm.getSlotInfo(5);
        assertTrue(info[0].contains("1") && info[0].contains("2") && info[0].contains("3"));
    }

    @Test
    public void testReactMultiplosJogadoresNaFerramenta() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE", "5"}, {"2", "Bruno", "Python", "GREEN", "5"}},
                20, new String[][]{{"1", "0", "5"}});
        gm.reactToAbyssOrTool();
        assertTrue(gm.encontrarJogadorPorId(1).possuiFerramenta(0));
        assertTrue(gm.encontrarJogadorPorId(2).possuiFerramenta(0));
    }

    @Test
    public void testGetGameResultsOrdenacaoPosicao() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE", "10"}, {"2", "Bruno", "Python", "GREEN", "5"}, {"3", "Carlos", "C", "PURPLE", "15"}}, 20);
        gm.encontrarJogadorPorId(3).setPosicao(20);
        ArrayList<String> results = gm.getGameResults();
        assertTrue(results.contains("Carlos"));
    }

    @Test
    public void testGetGameResultsOrdenacaoNome() {
        gm.createInitialBoard(new String[][]{{"1", "Zara", "Java", "BLUE", "10"}, {"2", "Ana", "Python", "GREEN", "10"}}, 20);
        gm.encontrarJogadorPorId(1).setPosicao(20);
        ArrayList<String> results = gm.getGameResults();
        int idxA = -1, idxZ = -1;
        for (int i = 0; i < results.size(); i++) {
            if (results.get(i).contains("Ana")) idxA = i;
            if (results.get(i).equals("Zara")) idxZ = i;
        }
        assertTrue(idxZ < idxA);
    }

    @Test
    public void testLoadComLinhaVazia() throws Exception {
        File f = File.createTempFile("test", ".txt");
        f.deleteOnExit();
        try (PrintWriter pw = new PrintWriter(f)) {
            pw.println("20\n1\n0\n0\n\nJ:1:Ana:Java;BLUE:1:No tools::Em Jogo:true\nJ:2:Bruno:Python;GREEN:1:No tools::Em Jogo:true");
        }
        gm.loadGame(f);
        assertEquals(2, gm.jogadores.size());
    }

    @Test
    public void testLoadComFerramenta() throws Exception {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20, new String[][]{{"1", "0", "5"}});
        File f = File.createTempFile("test", ".txt");
        f.deleteOnExit();
        gm.saveGame(f);
        GameManager gm2 = new GameManager();
        gm2.loadGame(f);
        assertTrue(gm2.getElementoNaPosicao(5).isTool());
    }

    @Test
    public void testLoadJogadorComFerramenta() throws Exception {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20, new String[][]{{"1", "0", "5"}});
        gm.encontrarJogadorPorId(1).adicionarFerramenta((Tool) gm.elementos.get(0));
        File f = File.createTempFile("test", ".txt");
        f.deleteOnExit();
        gm.saveGame(f);
        GameManager gm2 = new GameManager();
        gm2.loadGame(f);
        assertTrue(gm2.encontrarJogadorPorId(1).possuiFerramenta(0));
    }

    @Test
    public void testLoadJogadorPreso() throws Exception {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20);
        gm.encontrarJogadorPorId(1).setPreso(true);
        gm.encontrarJogadorPorId(1).setEstado("Preso");
        File f = File.createTempFile("test", ".txt");
        f.deleteOnExit();
        gm.saveGame(f);
        GameManager gm2 = new GameManager();
        gm2.loadGame(f);
        assertTrue(gm2.encontrarJogadorPorId(1).isPreso());
    }

    @Test
    public void testLoadJogadorEliminado() throws Exception {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20);
        gm.encontrarJogadorPorId(1).eliminar(5);
        File f = File.createTempFile("test", ".txt");
        f.deleteOnExit();
        gm.saveGame(f);
        GameManager gm2 = new GameManager();
        gm2.loadGame(f);
        assertFalse(gm2.encontrarJogadorPorId(1).isAlive());
    }

    @Test
    public void testLoadFormatoInvalidoJogador() throws Exception {
        File f = File.createTempFile("test", ".txt");
        f.deleteOnExit();
        try (PrintWriter pw = new PrintWriter(f)) {
            pw.println("20\n1\n0\n0\nJ:1:Ana");
        }
        assertThrows(InvalidFileException.class, () -> gm.loadGame(f));
    }

    @Test
    public void testLoadFormatoInvalidoAbismo() throws Exception {
        File f = File.createTempFile("test", ".txt");
        f.deleteOnExit();
        try (PrintWriter pw = new PrintWriter(f)) {
            pw.println("20\n1\n0\n0\nJ:1:Ana:Java;BLUE:1:No tools::Em Jogo:true\nJ:2:Bruno:Python;GREEN:1:No tools::Em Jogo:true\nA:1");
        }
        assertThrows(InvalidFileException.class, () -> gm.loadGame(f));
    }

    @Test
    public void testLoadFormatoInvalidoFerramenta() throws Exception {
        File f = File.createTempFile("test", ".txt");
        f.deleteOnExit();
        try (PrintWriter pw = new PrintWriter(f)) {
            pw.println("20\n1\n0\n0\nJ:1:Ana:Java;BLUE:1:No tools::Em Jogo:true\nJ:2:Bruno:Python;GREEN:1:No tools::Em Jogo:true\nT:0");
        }
        assertThrows(InvalidFileException.class, () -> gm.loadGame(f));
    }

    @Test
    public void testLoadIOException() throws Exception {
        File f = File.createTempFile("test", ".txt");
        f.deleteOnExit();
        try (PrintWriter pw = new PrintWriter(f)) {
            pw.println("20\nabc");
        }
        assertThrows(InvalidFileException.class, () -> gm.loadGame(f));
    }

    @Test
    public void testAvancarVoltaPrimeiro() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20);
        gm.avancarProximoJogador();
        assertEquals(2, gm.getCurrentPlayerID());
        gm.avancarProximoJogador();
        assertEquals(1, gm.getCurrentPlayerID());
    }

    @Test
    public void testAvancarPulaMultiplosMortos() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"},
                {"3", "Carlos", "C", "PURPLE"}, {"4", "Diana", "Ruby", "BROWN"}}, 30);
        gm.encontrarJogadorPorId(2).eliminar(1);
        gm.encontrarJogadorPorId(3).eliminar(1);
        gm.avancarProximoJogador();
        assertEquals(4, gm.getCurrentPlayerID());
    }

    @Test
    public void testGetJogadoresVazio() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20);
        assertEquals(0, gm.getJogadoresNaPosicao(10).size());
    }

    @Test
    public void testContarJogadoresZero() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20);
        assertEquals(0, gm.contarJogadoresNaPosicao(10));
    }

    @Test
    public void testLoadSemPontoVirgula() throws Exception {
        File f = File.createTempFile("test", ".txt");
        f.deleteOnExit();
        try (PrintWriter pw = new PrintWriter(f)) {
            pw.println("20");
            pw.println("1");
            pw.println("0");
            pw.println("0");
            pw.println("J:1:Ana:Java;BLUE:1:No tools::Em Jogo:true");
            pw.println("J:2:Bruno:Python;GREEN:1:No tools::Em Jogo:true");
        }
        gm.loadGame(f);
        assertEquals("Java", gm.encontrarJogadorPorId(1).getLinguagensFavoritas());
    }

    @Test
    public void testGetToolCaseSensitive() {
        assertEquals(-1, gm.getToolIdByName("herança"));
        assertEquals(0, gm.getToolIdByName("Herança"));
    }

    @Test
    public void testCreate4Jogadores() {
        assertTrue(gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"},
                {"3", "Carlos", "C", "PURPLE"}, {"4", "Diana", "Ruby", "BROWN"}}, 30));
        assertEquals(4, gm.jogadores.size());
    }

    @Test
    public void testGetImageComFerramenta() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20, new String[][]{{"1", "0", "5"}});
        assertNotNull(gm.getImagePng(5));
    }

    @Test
    public void testLoadFerramentaInvalida() throws Exception {
        File f = File.createTempFile("test", ".txt");
        f.deleteOnExit();
        try (PrintWriter pw = new PrintWriter(f)) {
            pw.println("20\n1\n0\n0\nJ:1:Ana:Java;BLUE:1:Unknown::Em Jogo:true\nJ:2:Bruno:Python;GREEN:1:No tools::Em Jogo:true");
        }
        gm.loadGame(f);
        assertNotNull(gm.encontrarJogadorPorId(1));
    }

    @Test
    public void testReactPresoNaoLibertado() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN", "10"}}, 20);
        gm.encontrarJogadorPorId(2).setPreso(true);
        gm.moveCurrentPlayer(4);
        gm.reactToAbyssOrTool();
        assertTrue(gm.encontrarJogadorPorId(2).isPreso());
    }

    @Test
    public void testProcessarAbismoNaoSegFault() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20, new String[][]{{"0", "4", "5"}});
        gm.moveCurrentPlayer(4);
        String msg = gm.reactToAbyssOrTool();
        assertTrue(msg.contains("Crash"));
    }

    @Test
    public void testGetResultsEliminacoesOrdenadas() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}, {"3", "Carlos", "C", "PURPLE"}}, 20);
        gm.encontrarJogadorPorId(1).eliminar(5);
        gm.encontrarJogadorPorId(2).eliminar(10);
        gm.encontrarJogadorPorId(3).setPosicao(20);
        ArrayList<String> results = gm.getGameResults();
        assertTrue(results.contains("Carlos"));
    }

    @Test
    public void testLoadComHistorico() throws Exception {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20);
        Programmer ana = gm.encontrarJogadorPorId(1);
        ana.setPosicao(5);
        ana.setPosicao(10);
        File f = File.createTempFile("test", ".txt");
        f.deleteOnExit();
        gm.saveGame(f);
        GameManager gm2 = new GameManager();
        gm2.loadGame(f);
        assertTrue(gm2.encontrarJogadorPorId(1).getHistoricoPosicoes().size() >= 2);
    }

    @Test
    public void testLoadLinhaSemColons() throws Exception {
        File f = File.createTempFile("test", ".txt");
        f.deleteOnExit();
        try (PrintWriter pw = new PrintWriter(f)) {
            pw.println("20\n1\n0\n0\nInvalid\nJ:1:Ana:Java;BLUE:1:No tools::Em Jogo:true");
        }
        gm.loadGame(f);
        assertEquals(1, gm.jogadores.size());
    }

    @Test
    public void testMoveUltrapassaExatamenteWorldSize() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE", "19"}, {"2", "Bruno", "Python", "GREEN"}}, 20);
        assertTrue(gm.moveCurrentPlayer(1));
        assertEquals(20, gm.encontrarJogadorPorId(1).getPosicao());
    }

    @Test
    public void testReactSegFaultSemOutrosJogadores() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20, new String[][]{{"0", "9", "5"}});
        gm.moveCurrentPlayer(4);
        assertEquals("Jogador caiu em Segmentation Fault", gm.reactToAbyssOrTool());
    }

    @Test
    public void testGetLastDiceValue() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20);
        gm.moveCurrentPlayer(5);
        assertEquals(5, gm.getLastDiceValue());
    }

    @Test
    public void testGetContadorTurnos() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20);
        assertEquals(1, gm.getContadorTurnos());
    }

    @Test
    public void testGetElementoNaPosicaoNull() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20);
        assertNull(gm.getElementoNaPosicao(10));
    }

    @Test
    public void testGetAbismoNaPosicaoNull() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20);
        assertNull(gm.getAbismoNaPosicao(10));
    }

    @Test
    public void testGetFerramentaNaPosicaoNull() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20);
        assertNull(gm.getFerramentaNaPosicao(10));
    }

    @Test
    public void testGetJogadoresNaPosicaoComJogadores() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE", "5"}, {"2", "Bruno", "Python", "GREEN", "5"}}, 20);
        assertEquals(2, gm.getJogadoresNaPosicao(5).size());
    }

    @Test
    public void testContarJogadoresNaPosicaoComJogadores() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE", "5"}, {"2", "Bruno", "Python", "GREEN", "5"}, {"3", "Carlos", "C", "PURPLE", "5"}}, 20);
        assertEquals(3, gm.contarJogadoresNaPosicao(5));
    }

    @Test
    public void testMoveCurrentPlayerComMultiplasLinguagens() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Assembly;Java;Python", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20);
        assertFalse(gm.moveCurrentPlayer(3));
    }

    @Test
    public void testMoveCurrentPlayerCComMultiplasLinguagens() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "C;Java;Python", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20);
        assertFalse(gm.moveCurrentPlayer(4));
    }

    @Test
    public void testProcessarAbismoComFerramentaProtetora() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20,
                new String[][]{{"1", "3", "3"}, {"0", "2", "5"}});
        gm.moveCurrentPlayer(2);
        gm.reactToAbyssOrTool();
        assertTrue(gm.encontrarJogadorPorId(1).possuiFerramenta(3));
        gm.moveCurrentPlayer(1);
        gm.reactToAbyssOrTool();
        gm.moveCurrentPlayer(2);
        String msg = gm.reactToAbyssOrTool();
        assertTrue(msg.contains("proteger"));
    }

    @Test
    public void testGameIsOverComPosicaoMaiorQueWorldSize() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 10);
        gm.encontrarJogadorPorId(1).setPosicao(15);
        assertTrue(gm.gameIsOver());
    }

    @Test
    public void testGetGameResultsSemVencedorTodosEliminados() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20);
        gm.encontrarJogadorPorId(1).eliminar(5);
        gm.encontrarJogadorPorId(2).eliminar(10);
        ArrayList<String> results = gm.getGameResults();
        assertFalse(results.isEmpty());
        assertTrue(results.contains("VENCEDOR"));
    }

    @Test
    public void testGetGameResultsRestantesOrdenados() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE", "15"}, {"2", "Bruno", "Python", "GREEN", "10"}, {"3", "Carlos", "C", "PURPLE", "5"}}, 20);
        gm.encontrarJogadorPorId(1).setPosicao(20);
        ArrayList<String> results = gm.getGameResults();
        assertTrue(results.contains("Bruno 10"));
        assertTrue(results.contains("Carlos 5"));
    }

    @Test
    public void testLoadGameComAbismoRaceCondition() throws Exception {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20, new String[][]{{"0", "10", "5"}});
        File f = File.createTempFile("test", ".txt");
        f.deleteOnExit();
        gm.saveGame(f);
        GameManager gm2 = new GameManager();
        gm2.loadGame(f);
        assertEquals(10, gm2.getElementoNaPosicao(5).getId());
    }

    @Test
    public void testLoadGameComFerramentaDebugger() throws Exception {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20, new String[][]{{"1", "6", "8"}});
        File f = File.createTempFile("test", ".txt");
        f.deleteOnExit();
        gm.saveGame(f);
        GameManager gm2 = new GameManager();
        gm2.loadGame(f);
        assertEquals(6, gm2.getElementoNaPosicao(8).getId());
    }

    @Test
    public void testSaveGameComMultiplosElementos() throws Exception {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20,
                new String[][]{{"0", "1", "5"}, {"1", "0", "8"}, {"0", "2", "10"}, {"1", "1", "12"}});
        File f = File.createTempFile("test", ".txt");
        f.deleteOnExit();
        assertTrue(gm.saveGame(f));
        GameManager gm2 = new GameManager();
        gm2.loadGame(f);
        assertEquals(4, gm2.elementos.size());
    }

    @Test
    public void testReactLibertaApenasJogadorNaMesmaPosicao() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN", "5"}, {"3", "Carlos", "C", "PURPLE", "10"}}, 20);
        gm.encontrarJogadorPorId(2).setPreso(true);
        gm.encontrarJogadorPorId(3).setPreso(true);
        gm.moveCurrentPlayer(4);
        gm.reactToAbyssOrTool();
        assertFalse(gm.encontrarJogadorPorId(2).isPreso());
        assertTrue(gm.encontrarJogadorPorId(3).isPreso());
    }

    @Test
    public void testGetProgrammerInfoComFerramentas() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20, new String[][]{{"1", "0", "5"}});
        gm.moveCurrentPlayer(4);
        gm.reactToAbyssOrTool();
        String[] info = gm.getProgrammerInfo(1);
        assertFalse(info[5].equals("No tools"));
    }

    @Test
    public void testGetProgrammerInfoAsStrComFerramentas() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20, new String[][]{{"1", "0", "5"}});
        gm.moveCurrentPlayer(4);
        gm.reactToAbyssOrTool();
        String info = gm.getProgrammerInfoAsStr(1);
        assertTrue(info.contains("Herança"));
    }

    @Test
    public void testGetSlotInfoOrdenacaoIds() {
        gm.createInitialBoard(new String[][]{{"3", "Carlos", "C", "PURPLE", "5"}, {"1", "Ana", "Java", "BLUE", "5"}, {"2", "Bruno", "Python", "GREEN", "5"}}, 20);
        String[] info = gm.getSlotInfo(5);
        assertEquals("1,2,3", info[0]);
    }

    @Test
    public void testCreateInitialBoardOrdenacaoJogadores() {
        gm.createInitialBoard(new String[][]{{"3", "Carlos", "C", "PURPLE"}, {"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20);
        assertEquals(1, gm.jogadores.get(0).getId());
        assertEquals(2, gm.jogadores.get(1).getId());
        assertEquals(3, gm.jogadores.get(2).getId());
    }

    @Test
    public void testGetProgrammersInfoComSeparador() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20);
        String info = gm.getProgrammersInfo();
        assertTrue(info.contains("|"));
    }

    @Test
    public void testGetProgrammerInfoArrayTamanho7() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20);
        String[] info = gm.getProgrammerInfo(1);
        assertEquals(7, info.length);
        assertNotNull(info[0]);
        assertNotNull(info[1]);
        assertNotNull(info[2]);
        assertNotNull(info[3]);
        assertNotNull(info[4]);
        assertNotNull(info[5]);
        assertNotNull(info[6]);
    }

    @Test
    public void testCreateInitialBoardJogadorTamanho6() {
        String[][] players = {{"1", "Ana", "Java", "BLUE", "5", "extra"}, {"2", "Bruno", "Python", "GREEN"}};
        assertFalse(gm.createInitialBoard(players, 20));
    }

    @Test
    public void testLoadGameComJogadorSemFerramentas() throws Exception {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20);
        File f = File.createTempFile("test", ".txt");
        f.deleteOnExit();
        gm.saveGame(f);
        GameManager gm2 = new GameManager();
        gm2.loadGame(f);
        assertEquals("No tools", gm2.encontrarJogadorPorId(1).getFerramentasAsString());
    }

    @Test
    public void testAvancarProximoJogadorComTodosVivos() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}, {"3", "Carlos", "C", "PURPLE"}}, 20);
        gm.avancarProximoJogador();
        assertEquals(2, gm.getCurrentPlayerID());
        gm.avancarProximoJogador();
        assertEquals(3, gm.getCurrentPlayerID());
        gm.avancarProximoJogador();
        assertEquals(1, gm.getCurrentPlayerID());
    }

    @Test
    public void testMovePlayerPosicaoNegativaApósRicochete() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE", "19"}, {"2", "Bruno", "Python", "GREEN"}}, 20);
        gm.moveCurrentPlayer(6);
        assertTrue(gm.encontrarJogadorPorId(1).getPosicao() >= 1);
    }

    @Test
    public void testGetGameResultsComEmpateNaPosicao() {
        gm.createInitialBoard(new String[][]{{"1", "Zara", "Java", "BLUE", "10"}, {"2", "Ana", "Python", "GREEN", "10"}}, 20);
        gm.encontrarJogadorPorId(1).setPosicao(20);
        ArrayList<String> results = gm.getGameResults();
        assertTrue(results.size() > 0);
    }

    @Test
    public void testReactSegFaultComDoisJogadoresSemProtecao() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE", "5"}, {"2", "Bruno", "Python", "GREEN", "5"}}, 20, new String[][]{{"0", "9", "5"}});
        String msg = gm.reactToAbyssOrTool();
        assertNotNull(msg);
        assertTrue(msg.contains("caiu"));
    }

    @Test
    public void testReactSegFaultComTresJogadores() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE", "5"}, {"2", "Bruno", "Python", "GREEN", "5"}, {"3", "Carlos", "C", "PURPLE", "5"}}, 20, new String[][]{{"0", "9", "5"}});
        String msg = gm.reactToAbyssOrTool();
        assertNotNull(msg);
    }

    @Test
    public void testReactAbismoRecua0Casas() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20, new String[][]{{"0", "0", "5"}});
        gm.moveCurrentPlayer(4);
        String msg = gm.reactToAbyssOrTool();
        assertNotNull(msg);
    }

    @Test
    public void testLoadGameComHistoricoVazio() throws Exception {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20);
        File f = File.createTempFile("test", ".txt");
        f.deleteOnExit();
        gm.saveGame(f);
        GameManager gm2 = new GameManager();
        gm2.loadGame(f);
        assertTrue(gm2.encontrarJogadorPorId(1).getHistoricoPosicoes().size() >= 1);
    }

    @Test
    public void testReactToAbyssOrToolComJogadorMorto() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE"}, {"2", "Bruno", "Python", "GREEN"}}, 20);
        gm.encontrarJogadorPorId(1).eliminar(5);
        gm.avancarProximoJogador();
        assertEquals(2, gm.getCurrentPlayerID());
    }

    @Test
    public void testProcessarAbismoRecuaMaisDaPosicaoAtual() {
        gm.createInitialBoard(new String[][]{{"1", "Ana", "Java", "BLUE", "2"}, {"2", "Bruno", "Python", "GREEN"}}, 20, new String[][]{{"0", "1", "2"}});
        String msg = gm.reactToAbyssOrTool();
        assertTrue(gm.encontrarJogadorPorId(1).getPosicao() >= 1);
    }
}