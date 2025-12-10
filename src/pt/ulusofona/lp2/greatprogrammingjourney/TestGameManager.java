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
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        assertTrue(gm.createInitialBoard(players, 20));
        assertEquals(20, gm.worldSize);
        assertEquals(1, gm.contadorTurnos);
        assertEquals(2, gm.jogadores.size());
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
        assertTrue(gm.createInitialBoard(players, 20, abyssesAndTools));
        assertEquals(2, gm.elementos.size());
    }

    @Test
    public void testCreateInitialBoardPlayerInfoNull() {
        assertFalse(gm.createInitialBoard(null, 20));
    }

    @Test
    public void testCreateInitialBoardPlayerInfoVazio() {
        String[][] players = {};
        assertFalse(gm.createInitialBoard(players, 20));
    }

    @Test
    public void testCreateInitialBoardMenosDe2Jogadores() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"}
        };
        assertFalse(gm.createInitialBoard(players, 20));
    }

    @Test
    public void testCreateInitialBoardMaisDe4Jogadores() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"},
                {"3", "Carlos", "C", "PURPLE"},
                {"4", "Diana", "Ruby", "BROWN"},
                {"5", "Eduardo", "Go", "BLUE"}
        };
        assertFalse(gm.createInitialBoard(players, 20));
    }

    @Test
    public void testCreateInitialBoardJogadorNull() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                null
        };
        assertFalse(gm.createInitialBoard(players, 20));
    }

    @Test
    public void testCreateInitialBoardJogadorTamanhoInvalido() {
        String[][] players = {
                {"1", "Ana", "Java"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        assertFalse(gm.createInitialBoard(players, 20));
    }

    @Test
    public void testCreateInitialBoardCampoNull() {
        String[][] players = {
                {"1", null, "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        assertFalse(gm.createInitialBoard(players, 20));
    }

    @Test
    public void testCreateInitialBoardIdDuplicado() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"1", "Bruno", "Python", "GREEN"}
        };
        assertFalse(gm.createInitialBoard(players, 20));
    }

    @Test
    public void testCreateInitialBoardIdInvalido() {
        String[][] players = {
                {"abc", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        assertFalse(gm.createInitialBoard(players, 20));
    }

    @Test
    public void testCreateInitialBoardIdMenorQue1() {
        String[][] players = {
                {"0", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        assertFalse(gm.createInitialBoard(players, 20));
    }

    @Test
    public void testCreateInitialBoardNomeDuplicado() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Ana", "Python", "GREEN"}
        };
        assertFalse(gm.createInitialBoard(players, 20));
    }

    @Test
    public void testCreateInitialBoardNomeVazio() {
        String[][] players = {
                {"1", "", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        assertFalse(gm.createInitialBoard(players, 20));
    }

    @Test
    public void testCreateInitialBoardLinguagensVazia() {
        String[][] players = {
                {"1", "Ana", "", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        assertFalse(gm.createInitialBoard(players, 20));
    }

    @Test
    public void testCreateInitialBoardCorInvalida() {
        String[][] players = {
                {"1", "Ana", "Java", "RED"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        assertFalse(gm.createInitialBoard(players, 20));
    }

    @Test
    public void testCreateInitialBoardCorDuplicada() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "BLUE"}
        };
        assertFalse(gm.createInitialBoard(players, 20));
    }

    @Test
    public void testCreateInitialBoardCorVazia() {
        String[][] players = {
                {"1", "Ana", "Java", ""},
                {"2", "Bruno", "Python", "GREEN"}
        };
        assertFalse(gm.createInitialBoard(players, 20));
    }

    @Test
    public void testCreateInitialBoardWorldSizeZero() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        assertFalse(gm.createInitialBoard(players, 0));
    }

    @Test
    public void testCreateInitialBoardWorldSizeNegativo() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        assertFalse(gm.createInitialBoard(players, -10));
    }

    @Test
    public void testCreateInitialBoardWorldSizeMenorQue2xJogadores() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        assertFalse(gm.createInitialBoard(players, 3));
    }

    @Test
    public void testCreateInitialBoardComPosicaoInicial() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE", "5"},
                {"2", "Bruno", "Python", "GREEN", "10"}
        };
        assertTrue(gm.createInitialBoard(players, 20));
        Programmer ana = gm.encontrarJogadorPorId(1);
        assertEquals(5, ana.getPosicao());
    }

    @Test
    public void testCreateInitialBoardPosicaoInicialInvalida() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE", "25"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        assertTrue(gm.createInitialBoard(players, 20));
        Programmer ana = gm.encontrarJogadorPorId(1);
        assertEquals(1, ana.getPosicao());
    }

    @Test
    public void testCreateInitialBoardAbismoElementoNull() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        String[][] abysses = {null};
        assertFalse(gm.createInitialBoard(players, 20, abysses));
    }

    @Test
    public void testCreateInitialBoardAbismoTamanhoInvalido() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        String[][] abysses = {{"0", "1"}};
        assertFalse(gm.createInitialBoard(players, 20, abysses));
    }

    @Test
    public void testCreateInitialBoardAbismoTipoInvalido() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        String[][] abysses = {{"2", "1", "5"}};
        assertFalse(gm.createInitialBoard(players, 20, abysses));
    }

    @Test
    public void testCreateInitialBoardAbismoIdInvalido() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        String[][] abysses = {{"0", "11", "5"}};
        assertFalse(gm.createInitialBoard(players, 20, abysses));
    }

    @Test
    public void testCreateInitialBoardFerramentaIdInvalida() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        String[][] tools = {{"1", "7", "5"}};
        assertFalse(gm.createInitialBoard(players, 20, tools));
    }

    @Test
    public void testCreateInitialBoardPosicaoElementoInvalida() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        String[][] abysses = {{"0", "1", "25"}};
        assertFalse(gm.createInitialBoard(players, 20, abysses));
    }

    @Test
    public void testCreateInitialBoardElementoNumberFormatException() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        String[][] abysses = {{"abc", "1", "5"}};
        assertFalse(gm.createInitialBoard(players, 20, abysses));
    }

    @Test
    public void testGetImagePngWorldSizeZero() {
        assertNull(gm.getImagePng(5));
    }

    @Test
    public void testGetImagePngPosicaoInvalida() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        gm.createInitialBoard(players, 20);
        assertNull(gm.getImagePng(0));
        assertNull(gm.getImagePng(21));
    }

    @Test
    public void testGetImagePngGlory() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        gm.createInitialBoard(players, 20);
        assertEquals("glory.png", gm.getImagePng(20));
    }

    @Test
    public void testGetImagePngElementosNull() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        gm.createInitialBoard(players, 20);
        gm.elementos = null;
        assertNull(gm.getImagePng(5));
    }

    @Test
    public void testGetImagePngComAbismo() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        String[][] abysses = {{"0", "1", "5"}};
        gm.createInitialBoard(players, 20, abysses);
        assertNotNull(gm.getImagePng(5));
    }

    @Test
    public void testGetImagePngSemElemento() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        gm.createInitialBoard(players, 20);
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
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        gm.createInitialBoard(players, 20);
        assertNull(gm.getProgrammerInfo(99));
    }

    @Test
    public void testGetProgrammerInfoValido() {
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
        assertEquals("Java;Python", info[2]);
        assertEquals("Blue", info[3]);
        assertEquals("1", info[4]);
        assertEquals("No tools", info[5]);
        assertEquals("Em Jogo", info[6]);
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
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        gm.createInitialBoard(players, 20);
        assertNull(gm.getProgrammerInfoAsStr(99));
    }

    @Test
    public void testGetProgrammerInfoAsStrValido() {
        String[][] players = {
                {"1", "Ana", "Java;Python", "BLUE"},
                {"2", "Bruno", "C", "GREEN"}
        };
        gm.createInitialBoard(players, 20);

        String info = gm.getProgrammerInfoAsStr(1);
        assertNotNull(info);
        assertTrue(info.contains("Ana"));
        assertTrue(info.contains("Java; Python"));
        assertTrue(info.contains("No tools"));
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
    public void testGetProgrammersInfoComJogadorMorto() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        gm.createInitialBoard(players, 20);

        Programmer ana = gm.encontrarJogadorPorId(1);
        ana.eliminar(5);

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
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        gm.createInitialBoard(players, 20);

        String[] info = gm.getSlotInfo(0);
        assertEquals("", info[0]);

        info = gm.getSlotInfo(21);
        assertEquals("", info[0]);
    }

    @Test
    public void testGetSlotInfoJogadoresNull() {
        gm.worldSize = 20;
        String[] info = gm.getSlotInfo(5);
        assertEquals("", info[0]);
    }

    @Test
    public void testGetSlotInfoComJogadores() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN", "1"}
        };
        gm.createInitialBoard(players, 20);

        String[] info = gm.getSlotInfo(1);
        assertTrue(info[0].contains("1"));
        assertTrue(info[0].contains("2"));
    }

    @Test
    public void testGetSlotInfoComAbismo() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        String[][] abysses = {{"0", "2", "5"}};
        gm.createInitialBoard(players, 20, abysses);

        String[] info = gm.getSlotInfo(5);
        assertEquals("Exception", info[1]);
        assertEquals("A:2", info[2]);
    }

    @Test
    public void testGetSlotInfoComFerramenta() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        String[][] tools = {{"1", "0", "8"}};
        gm.createInitialBoard(players, 20, tools);

        String[] info = gm.getSlotInfo(8);
        assertEquals("Herança", info[1]);
        assertEquals("T:0", info[2]);
    }

    @Test
    public void testGetSlotInfoSemElemento() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        gm.createInitialBoard(players, 20);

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
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        gm.createInitialBoard(players, 20);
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
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        gm.createInitialBoard(players, 20);
        assertFalse(gm.moveCurrentPlayer(0));
    }

    @Test
    public void testMoveCurrentPlayerNrSpacesMaiorQue6() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        gm.createInitialBoard(players, 20);
        assertFalse(gm.moveCurrentPlayer(7));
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
    public void testMoveCurrentPlayerComJogadorPreso() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        gm.createInitialBoard(players, 20);

        Programmer ana = gm.encontrarJogadorPorId(1);
        ana.setPreso(true);

        assertFalse(gm.moveCurrentPlayer(3));
        assertEquals(1, ana.getPosicao());
    }

    @Test
    public void testMoveCurrentPlayerAssemblyMaisDe2() {
        String[][] players = {
                {"1", "Ana", "Assembly", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        gm.createInitialBoard(players, 20);
        assertFalse(gm.moveCurrentPlayer(3));
    }

    @Test
    public void testMoveCurrentPlayerAssemblyAte2() {
        String[][] players = {
                {"1", "Ana", "Assembly", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        gm.createInitialBoard(players, 20);
        assertTrue(gm.moveCurrentPlayer(2));
    }

    @Test
    public void testMoveCurrentPlayerCMaisDe3() {
        String[][] players = {
                {"1", "Ana", "C", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        gm.createInitialBoard(players, 20);
        assertFalse(gm.moveCurrentPlayer(4));
    }

    @Test
    public void testMoveCurrentPlayerCAte3() {
        String[][] players = {
                {"1", "Ana", "C", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        gm.createInitialBoard(players, 20);
        assertTrue(gm.moveCurrentPlayer(3));
    }

    @Test
    public void testMoveCurrentPlayerValido() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        gm.createInitialBoard(players, 20);

        assertTrue(gm.moveCurrentPlayer(3));
        Programmer ana = gm.encontrarJogadorPorId(1);
        assertEquals(4, ana.getPosicao());
        assertEquals(3, gm.lastDiceValue);
    }

    @Test
    public void testMoveCurrentPlayerUltrapassaWorldSize() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE", "18"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        gm.createInitialBoard(players, 20);

        assertTrue(gm.moveCurrentPlayer(5));
        Programmer ana = gm.encontrarJogadorPorId(1);
        assertEquals(17, ana.getPosicao());
    }

    @Test
    public void testMoveCurrentPlayerRecuaMuitoAlemDe1() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE", "18"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        gm.createInitialBoard(players, 20);

        assertTrue(gm.moveCurrentPlayer(6));
        Programmer ana = gm.encontrarJogadorPorId(1);
        assertEquals(16, ana.getPosicao());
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
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        String[][] tools = {{"1", "0", "5"}};
        gm.createInitialBoard(players, 20, tools);

        gm.moveCurrentPlayer(4);
        String mensagem = gm.reactToAbyssOrTool();

        assertNotNull(mensagem);
        assertTrue(mensagem.contains("agarrou"));
        Programmer ana = gm.encontrarJogadorPorId(1);
        assertTrue(ana.possuiFerramenta(0));
    }

    @Test
    public void testReactToAbyssOrToolFerramentaJaPossuida() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        String[][] tools = {{"1", "0", "5"}};
        gm.createInitialBoard(players, 20, tools);

        Programmer ana = gm.encontrarJogadorPorId(1);
        ana.adicionarFerramenta((Tool) gm.elementos.get(0));

        gm.moveCurrentPlayer(4);
        String mensagem = gm.reactToAbyssOrTool();

        assertNotNull(mensagem);
        assertTrue(mensagem.contains("agarrou"));
    }

    @Test
    public void testReactToAbyssOrToolLibertaJogadorPreso() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN", "5"}
        };
        gm.createInitialBoard(players, 20);

        Programmer bruno = gm.encontrarJogadorPorId(2);
        bruno.setPreso(true);

        gm.moveCurrentPlayer(4);
        gm.reactToAbyssOrTool();

        assertFalse(bruno.isPreso());
        assertEquals("Em Jogo", bruno.getEstado());
    }

    @Test
    public void testReactToAbyssOrToolComAbismo() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        String[][] abysses = {{"0", "2", "5"}};
        gm.createInitialBoard(players, 20, abysses);

        gm.moveCurrentPlayer(4);
        String mensagem = gm.reactToAbyssOrTool();

        assertNotNull(mensagem);
        assertTrue(mensagem.contains("caiu"));
    }

    @Test
    public void testReactToAbyssOrToolSegmentationFaultComDoisJogadores() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN", "5"}
        };
        String[][] abysses = {{"0", "9", "5"}};
        gm.createInitialBoard(players, 20, abysses);

        gm.moveCurrentPlayer(4);
        String mensagem = gm.reactToAbyssOrTool();

        assertNotNull(mensagem);
    }

    @Test
    public void testReactToAbyssOrToolSegmentationFaultComUmJogador() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        String[][] abysses = {{"0", "9", "5"}};
        gm.createInitialBoard(players, 20, abysses);

        gm.moveCurrentPlayer(4);
        String mensagem = gm.reactToAbyssOrTool();

        assertNotNull(mensagem);
        assertEquals("Jogador caiu em Segmentation Fault", mensagem);
    }

    @Test
    public void testReactToAbyssOrToolComProtecao() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        String[][] elements = {
                {"1", "1", "3"},
                {"0", "8", "5"}
        };
        gm.createInitialBoard(players, 20, elements);

        Programmer ana = gm.encontrarJogadorPorId(1);

        gm.moveCurrentPlayer(2);
        gm.reactToAbyssOrTool();

        assertTrue(ana.possuiFerramenta(1));
        assertEquals(3, ana.getPosicao());

        gm.moveCurrentPlayer(1);
        gm.reactToAbyssOrTool();

        gm.moveCurrentPlayer(2);
        gm.reactToAbyssOrTool();

        assertEquals(5, ana.getPosicao());
        assertFalse(ana.isPreso());
        assertEquals("Em Jogo", ana.getEstado());
    }

    @Test
    public void testReactToAbyssOrToolJogadorEliminado() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        String[][] abysses = {{"0", "7", "5"}};
        gm.createInitialBoard(players, 20, abysses);

        gm.moveCurrentPlayer(4);
        String mensagem = gm.reactToAbyssOrTool();

        assertTrue(mensagem.contains("eliminado"));
    }

    @Test
    public void testReactToAbyssOrToolJogadorPreso() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        String[][] abysses = {{"0", "8", "5"}};
        gm.createInitialBoard(players, 20, abysses);

        gm.moveCurrentPlayer(4);
        String mensagem = gm.reactToAbyssOrTool();

        assertTrue(mensagem.contains("preso"));
    }

    @Test
    public void testReactToAbyssOrToolJogadorRecua() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        String[][] abysses = {{"0", "1", "5"}};
        gm.createInitialBoard(players, 20, abysses);

        gm.moveCurrentPlayer(4);
        String mensagem = gm.reactToAbyssOrTool();

        assertTrue(mensagem.contains("recuou"));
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
    public void testReactToAbyssOrToolIncrementaTurnos() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        gm.createInitialBoard(players, 20);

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
    public void testGameIsOverApenasUmVivo() {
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
    public void testGameIsOverTodosEliminados() {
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
    public void testGameIsOverJogoEmAndamento() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        gm.createInitialBoard(players, 20);

        assertFalse(gm.gameIsOver());
    }

    @Test
    public void testGetGameResultsJogadoresNull() {
        ArrayList<String> results = gm.getGameResults();
        assertTrue(results.isEmpty());
    }

    @Test
    public void testGetGameResultsJogadoresVazio() {
        gm.jogadores = new ArrayList<>();
        ArrayList<String> results = gm.getGameResults();
        assertTrue(results.isEmpty());
    }

    @Test
    public void testGetGameResultsJogoNaoTerminou() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        gm.createInitialBoard(players, 20);

        ArrayList<String> results = gm.getGameResults();
        assertTrue(results.isEmpty());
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
    public void testGetGameResultsSemVencedorUmVivo() {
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
    public void testSaveAndLoadGame() throws Exception {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        String[][] abysses = {{"0", "1", "5"}};
        gm.createInitialBoard(players, 20, abysses);

        File tempFile = File.createTempFile("test-game", ".txt");
        tempFile.deleteOnExit();

        assertTrue(gm.saveGame(tempFile));

        GameManager gm2 = new GameManager();
        gm2.loadGame(tempFile);

        assertEquals(gm.worldSize, gm2.worldSize);
        assertEquals(gm.contadorTurnos, gm2.contadorTurnos);
        assertEquals(gm.jogadores.size(), gm2.jogadores.size());
    }

    @Test
    public void testLoadGameFileNotFound() {
        File file = new File("non-existent-file.txt");
        assertThrows(FileNotFoundException.class, () -> gm.loadGame(file));
    }

    @Test
    public void testLoadGameInvalidFormat() {
        try {
            File tempFile = File.createTempFile("test-invalid", ".txt");
            tempFile.deleteOnExit();

            try (PrintWriter pw = new PrintWriter(tempFile)) {
                pw.println("invalid content");
            }

            assertThrows(InvalidFileException.class, () -> gm.loadGame(tempFile));
        } catch (IOException e) {
            fail("Erro ao criar ficheiro de teste");
        }
    }

    @Test
    public void testSaveGameIOException() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        gm.createInitialBoard(players, 20);

        File invalidFile = new File("/invalid/path/file.txt");
        assertFalse(gm.saveGame(invalidFile));
    }

    @Test
    public void testCustomizeBoard() {
        HashMap<String, String> config = gm.customizeBoard();
        assertEquals("true", config.get("hasNewAbyss"));
        assertEquals("true", config.get("hasNewTool"));
    }

    @Test
    public void testAvancarProximoJogador() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"},
                {"3", "Carlos", "C", "PURPLE"}
        };
        gm.createInitialBoard(players, 20);

        gm.avancarProximoJogador();
        assertEquals(2, gm.getCurrentPlayerID());
    }

    @Test
    public void testAvancarProximoJogadorComMortos() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"},
                {"3", "Carlos", "C", "PURPLE"}
        };
        gm.createInitialBoard(players, 20);

        Programmer bruno = gm.encontrarJogadorPorId(2);
        bruno.eliminar(5);

        gm.avancarProximoJogador();
        assertEquals(3, gm.getCurrentPlayerID());
    }

    @Test
    public void testEncontrarJogadorPorIdExistente() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        gm.createInitialBoard(players, 20);

        Programmer ana = gm.encontrarJogadorPorId(1);
        assertNotNull(ana);
        assertEquals("Ana", ana.getNome());
    }

    @Test
    public void testEncontrarJogadorPorIdInexistente() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        gm.createInitialBoard(players, 20);

        assertNull(gm.encontrarJogadorPorId(99));
    }

    @Test
    public void testGetElementoNaPosicao() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        String[][] abysses = {{"0", "1", "5"}};
        gm.createInitialBoard(players, 20, abysses);

        BoardElement elemento = gm.getElementoNaPosicao(5);
        assertNotNull(elemento);
        assertEquals(1, elemento.getId());
    }

    @Test
    public void testGetElementoNaPosicaoInexistente() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        gm.createInitialBoard(players, 20);

        assertNull(gm.getElementoNaPosicao(5));
    }

    @Test
    public void testGetAbismoNaPosicao() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        String[][] abysses = {{"0", "1", "5"}};
        gm.createInitialBoard(players, 20, abysses);

        BoardElement abismo = gm.getAbismoNaPosicao(5);
        assertNotNull(abismo);
        assertTrue(abismo.isAbyss());
    }

    @Test
    public void testGetAbismoNaPosicaoComFerramenta() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        String[][] tools = {{"1", "0", "5"}};
        gm.createInitialBoard(players, 20, tools);

        assertNull(gm.getAbismoNaPosicao(5));
    }

    @Test
    public void testGetFerramentaNaPosicao() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        String[][] tools = {{"1", "0", "5"}};
        gm.createInitialBoard(players, 20, tools);

        BoardElement tool = gm.getFerramentaNaPosicao(5);
        assertNotNull(tool);
        assertTrue(tool.isTool());
    }

    @Test
    public void testGetFerramentaNaPosicaoComAbismo() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        String[][] abysses = {{"0", "1", "5"}};
        gm.createInitialBoard(players, 20, abysses);

        assertNull(gm.getFerramentaNaPosicao(5));
    }

    @Test
    public void testGetJogadoresNaPosicao() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN", "1"}
        };
        gm.createInitialBoard(players, 20);

        ArrayList<Programmer> jogadores = gm.getJogadoresNaPosicao(1);
        assertEquals(2, jogadores.size());
    }

    @Test
    public void testContarJogadoresNaPosicao() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN", "1"}
        };
        gm.createInitialBoard(players, 20);

        assertEquals(2, gm.contarJogadoresNaPosicao(1));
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
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        String[][] abysses = {{"0", "10", "5"}};
        gm.createInitialBoard(players, 20, abysses);

        BoardElement elemento = gm.getElementoNaPosicao(5);
        assertEquals("Race Condition", elemento.getName());
    }

    @Test
    public void testRaceConditionAbyssGetImageName() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        String[][] abysses = {{"0", "10", "5"}};
        gm.createInitialBoard(players, 20, abysses);

        BoardElement elemento = gm.getElementoNaPosicao(5);
        assertEquals("race-condition.png", elemento.getImageName());
    }

    @Test
    public void testRaceConditionAbyssGetId() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        String[][] abysses = {{"0", "10", "5"}};
        gm.createInitialBoard(players, 20, abysses);

        BoardElement elemento = gm.getElementoNaPosicao(5);
        assertEquals(10, elemento.getId());
        assertTrue(elemento.isAbyss());
    }

    @Test
    public void testRaceConditionAbyssAplicaEfeito() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        String[][] abysses = {{"0", "10", "5"}};
        gm.createInitialBoard(players, 20, abysses);

        Programmer ana = gm.encontrarJogadorPorId(1);
        int posicaoInicial = ana.getPosicao();

        gm.moveCurrentPlayer(4);
        gm.reactToAbyssOrTool();

        assertTrue(ana.getPosicao() >= 1);
        assertTrue(ana.getPosicao() <= 20);
    }

    @Test
    public void testRaceConditionNaoRecuaAbaixoDe1() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE", "3"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        String[][] abysses = {{"0", "10", "3"}};
        gm.createInitialBoard(players, 20, abysses);

        Programmer ana = gm.encontrarJogadorPorId(1);

        gm.reactToAbyssOrTool();

        assertTrue(ana.getPosicao() >= 1);
    }

    @Test
    public void testDebuggerToolGetName() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        String[][] tools = {{"1", "6", "5"}};
        gm.createInitialBoard(players, 20, tools);

        BoardElement elemento = gm.getElementoNaPosicao(5);
        assertEquals("Debugger", elemento.getName());
    }

    @Test
    public void testDebuggerToolGetImageName() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        String[][] tools = {{"1", "6", "5"}};
        gm.createInitialBoard(players, 20, tools);

        BoardElement elemento = gm.getElementoNaPosicao(5);
        assertEquals("debugger.png", elemento.getImageName());
    }

    @Test
    public void testDebuggerToolGetId() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        String[][] tools = {{"1", "6", "5"}};
        gm.createInitialBoard(players, 20, tools);

        BoardElement elemento = gm.getElementoNaPosicao(5);
        assertEquals(6, elemento.getId());
        assertTrue(elemento.isTool());
    }

    @Test
    public void testDebuggerProtegeDaRaceCondition() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        String[][] elements = {
                {"1", "6", "3"},
                {"0", "10", "5"}
        };
        gm.createInitialBoard(players, 20, elements);

        Programmer ana = gm.encontrarJogadorPorId(1);

        gm.moveCurrentPlayer(2);
        gm.reactToAbyssOrTool();

        assertTrue(ana.possuiFerramenta(6));
        assertEquals(3, ana.getPosicao());

        gm.moveCurrentPlayer(1);
        gm.reactToAbyssOrTool();

        gm.moveCurrentPlayer(2);
        gm.reactToAbyssOrTool();

        assertEquals(5, ana.getPosicao());
        assertFalse(ana.isPreso());
        assertEquals("Em Jogo", ana.getEstado());
    }

    @Test
    public void testJogadorApaganhaDebugger() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        String[][] tools = {{"1", "6", "5"}};
        gm.createInitialBoard(players, 20, tools);

        gm.moveCurrentPlayer(4);
        String mensagem = gm.reactToAbyssOrTool();

        Programmer ana = gm.encontrarJogadorPorId(1);
        assertTrue(ana.possuiFerramenta(6));
        assertNotNull(mensagem);
        assertTrue(mensagem.contains("agarrou"));
    }

    @Test
    public void testRaceConditionComMultiplosJogadores() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"},
                {"3", "Carlos", "C", "PURPLE"}
        };
        String[][] abysses = {{"0", "10", "5"}};
        gm.createInitialBoard(players, 20, abysses);

        Programmer ana = gm.encontrarJogadorPorId(1);
        Programmer bruno = gm.encontrarJogadorPorId(2);
        Programmer carlos = gm.encontrarJogadorPorId(3);

        gm.moveCurrentPlayer(4);
        gm.reactToAbyssOrTool();

        assertTrue(ana.getPosicao() >= 1 && ana.getPosicao() <= 20);
        assertTrue(bruno.getPosicao() >= 1 && bruno.getPosicao() <= 20);
        assertTrue(carlos.getPosicao() >= 1 && carlos.getPosicao() <= 20);
    }

    @Test
    public void testCriarRaceConditionNoGameManager() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        String[][] elements = {{"0", "10", "8"}};
        assertTrue(gm.createInitialBoard(players, 20, elements));

        BoardElement elemento = gm.getElementoNaPosicao(8);
        assertNotNull(elemento);
        assertEquals(10, elemento.getId());
        assertTrue(elemento.isAbyss());
        assertEquals("Race Condition", elemento.getName());
    }

    @Test
    public void testCriarDebuggerNoGameManager() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        String[][] elements = {{"1", "6", "12"}};
        assertTrue(gm.createInitialBoard(players, 20, elements));

        BoardElement elemento = gm.getElementoNaPosicao(12);
        assertNotNull(elemento);
        assertEquals(6, elemento.getId());
        assertTrue(elemento.isTool());
        assertEquals("Debugger", elemento.getName());
    }

    @Test
    public void testValidarRaceConditionId10() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        String[][] abysses = {{"0", "10", "5"}};
        assertTrue(gm.createInitialBoard(players, 20, abysses));
    }

    @Test
    public void testValidarDebuggerId6() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        String[][] tools = {{"1", "6", "5"}};
        assertTrue(gm.createInitialBoard(players, 20, tools));
    }

    @Test
    public void testRaceConditionEDebuggerJuntos() {
        String[][] players = {
                {"1", "Ana", "Java", "BLUE"},
                {"2", "Bruno", "Python", "GREEN"}
        };
        String[][] elements = {
                {"0", "10", "5"},
                {"1", "6", "8"}
        };
        assertTrue(gm.createInitialBoard(players, 20, elements));
        assertEquals(2, gm.elementos.size());
    }
}