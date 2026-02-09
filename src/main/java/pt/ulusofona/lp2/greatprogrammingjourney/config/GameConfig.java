package pt.ulusofona.lp2.greatprogrammingjourney.config;

import org.apache.commons.configuration2.Configuration;
import org.apache.commons.configuration2.builder.fluent.Configurations;
import org.apache.commons.configuration2.ex.ConfigurationException;

public class GameConfig {
    private static Configuration config;

    static {
        try {
            Configurations configs = new Configurations();
            config = configs.properties("application.properties");

            // Log da configuração no arranque (conforme solicitado)
            System.out.println("=== Configuração do Jogo - Great Programming Journey ===");
            System.out.println("Largura do tabuleiro: " + config.getInt("board.width"));
            System.out.println("Altura do tabuleiro: " + config.getInt("board.height"));
            System.out.println("Cor de fundo: " + config.getString("board.background.color"));
            System.out.println("Cor da grade: " + config.getString("board.grid.color"));
            System.out.println("Tamanho da célula: " + config.getInt("board.cell.size"));
            System.out.println("Título: " + config.getString("game.title"));
            System.out.println("FPS: " + config.getInt("game.fps"));
            System.out.println("Modo debug: " + config.getBoolean("game.debug.mode"));
            System.out.println("Caminho das imagens: " + config.getString("images.path"));
            System.out.println("Mostrar grade: " + config.getBoolean("visual.show.grid"));
            System.out.println("Animação ativada: " + config.getBoolean("visual.animation.enabled"));
            System.out.println("=========================================================\n");

        } catch (ConfigurationException e) {
            System.err.println("ERRO ao carregar configuração: " + e.getMessage());
            e.printStackTrace();
            // Usar valores padrão se falhar
        }
    }

    // Métodos getter para acessar a configuração
    public static int getBoardWidth() {
        return config != null ? config.getInt("board.width", 800) : 800;
    }

    public static int getBoardHeight() {
        return config != null ? config.getInt("board.height", 600) : 600;
    }

    public static String getBackgroundColor() {
        return config != null ? config.getString("board.background.color", "WHITE") : "WHITE";
    }

    public static String getGridColor() {
        return config != null ? config.getString("board.grid.color", "BLACK") : "BLACK";
    }

    public static int getCellSize() {
        return config != null ? config.getInt("board.cell.size", 40) : 40;
    }

    public static String getGameTitle() {
        return config != null ? config.getString("game.title", "Great Programming Journey") : "Great Programming Journey";
    }

    public static int getFPS() {
        return config != null ? config.getInt("game.fps", 60) : 60;
    }

    public static boolean isDebugMode() {
        return config != null && config.getBoolean("game.debug.mode", false);
    }

    public static String getImagesPath() {
        return config != null ? config.getString("images.path", "/images/") : "/images/";
    }

    public static boolean showGrid() {
        return config != null && config.getBoolean("visual.show.grid", true);
    }

    public static boolean isAnimationEnabled() {
        return config != null && config.getBoolean("visual.animation.enabled", true);
    }
}