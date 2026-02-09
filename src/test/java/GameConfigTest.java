
import org.junit.jupiter.api.Test;
import pt.ulusofona.lp2.greatprogrammingjourney.config.GameConfig;

import static org.junit.jupiter.api.Assertions.*;

class GameConfigTest {

    @Test
    void testConfigurationLoads() {
        // Verifica se a configuração carrega corretamente
        assertNotNull(GameConfig.getBoardWidth());
        assertNotNull(GameConfig.getBoardHeight());
        assertNotNull(GameConfig.getGameTitle());
    }

    @Test
    void testBoardDimensions() {
        // Verifica dimensões do tabuleiro
        assertEquals(800, GameConfig.getBoardWidth());
        assertEquals(600, GameConfig.getBoardHeight());
    }

    @Test
    void testBoardColors() {
        // Verifica cores
        assertEquals("WHITE", GameConfig.getBackgroundColor());
        assertEquals("BLACK", GameConfig.getGridColor());
    }

    @Test
    void testCellSize() {
        assertEquals(40, GameConfig.getCellSize());
    }

    @Test
    void testGameTitle() {
        assertEquals("Great Programming Journey", GameConfig.getGameTitle());
    }

    @Test
    void testDebugMode() {
        // Por padrão deve estar desativado
        assertFalse(GameConfig.isDebugMode());
    }

    @Test
    void testFPS() {
        assertEquals(60, GameConfig.getFPS());
    }

    @Test
    void testImagesPath() {
        assertEquals("/images/", GameConfig.getImagesPath());
    }

    @Test
    void testVisualSettings() {
        assertTrue(GameConfig.showGrid());
        assertTrue(GameConfig.isAnimationEnabled());
    }
}