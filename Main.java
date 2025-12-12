
import javax.swing.SwingUtilities;
import ui.MainFrame;
import java.awt.Color;
import java.awt.Dimension;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MainFrame frame = new MainFrame();
            frame.setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
            frame.setSize(1000, 700); // pantalla más grande
            frame.getContentPane().setBackground(Color.BLACK); // fondo negro
            frame.getContentPane().setPreferredSize(new Dimension(1000, 700));
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
