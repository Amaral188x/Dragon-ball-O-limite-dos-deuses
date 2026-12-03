import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import java.awt.GraphicsEnvironment;
import java.awt.GraphicsDevice;
import java.awt.DisplayMode;

public class Main {

    public static void main(String[] args) throws Exception {

        // Ignora a escala do Windows (100%, 125%, 150%...).
        // A propriedade sun.java2d.uiScale so funciona se for definida ANTES
        // da JVM iniciar o sistema grafico, entao, se ela nao vier da linha
        // de comando, o jogo relanca a si mesmo com ela ativa.
        if (!"1.0".equals(System.getProperty("sun.java2d.uiScale"))) {
            relancarComEscalaFixa();
            return;
        }

        JFrame janela = new JFrame("Dragon Ball: O limite dos deuses");

        GraphicsDevice tela = null;
        try {
            tela = GraphicsEnvironment
                    .getLocalGraphicsEnvironment()
                    .getDefaultScreenDevice();
            DisplayMode modo = tela.getDisplayMode();
            janela.setSize(modo.getWidth(), modo.getHeight());
        } catch (Exception ex) {
            janela.setSize(1920, 1080);
        }

        janela.setUndecorated(true); // sem barra de titulo
        janela.setResizable(false);
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        TelaIntro intro = new TelaIntro(janela);

        janela.setContentPane(intro);

        if (tela != null && tela.isFullScreenSupported()) {
            try {
                tela.setFullScreenWindow(janela);
            } catch (Exception ex) {
                janela.setExtendedState(JFrame.MAXIMIZED_BOTH);
                janela.setVisible(true);
            }
        } else {
            janela.setExtendedState(JFrame.MAXIMIZED_BOTH);
            janela.setVisible(true);
        }

        SwingUtilities.invokeLater(() -> {
            intro.requestFocusInWindow();
        });
    }

    // Relanca a JVM com -Dsun.java2d.uiScale=1.0, que desliga o
    // escalonamento do Windows e faz o jogo usar os pixels reais da tela.
    private static void relancarComEscalaFixa() {
        try {
            String java = System.getProperty("java.home") + "\\bin\\java.exe";
            String classpath = System.getProperty("java.class.path");

            ProcessBuilder pb = new ProcessBuilder(
                    java,
                    "-Dsun.java2d.uiScale=1.0",
                    "-Dsun.java2d.win.uiScale=1.0",
                    "-cp", classpath,
                    "Main");
            pb.inheritIO();
            pb.start();
        } catch (Exception ex) {
            // Se o relanco falhar, continua na JVM atual (pode ficar ampliado
            // apenas quando a escala do Windows nao for 100%).
        }
    }
}
