
package ui;

import javax.swing.*;
import java.awt.*;

public class StatsPanel extends JPanel {
    private final JTextArea area = new JTextArea();

    public StatsPanel() {
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createTitledBorder("Estadísticas"));
        area.setEditable(false);
        area.setBackground(Color.WHITE);
        add(new JScrollPane(area), BorderLayout.CENTER);
    }

    public void setStats(String name, String cls, Integer level, Integer hp, Integer mp) {
        StringBuilder sb = new StringBuilder();
        sb.append("Nombre: ").append(name).append("\n");
        sb.append("Clase: ").append(cls == null ? "-" : cls).append("\n");
        sb.append("Nivel: ").append(level == null ? "-" : level).append("\n");
        sb.append("HP: ").append(hp == null ? "-" : hp).append("\n");
        sb.append("MP: ").append(mp == null ? "-" : mp).append("\n");
        area.setText(sb.toString());
    }

    public void clear() {
        area.setText("");
    }
}
