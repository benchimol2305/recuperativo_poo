
package ui;

import javax.swing.*;
import java.awt.*;

public class ResultPanel extends JPanel {
    private final JTextArea area = new JTextArea();

    public ResultPanel() {
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createTitledBorder("Resultados"));
        area.setEditable(false);
        area.setBackground(Color.WHITE);
        add(new JScrollPane(area), BorderLayout.CENTER);
    }

    public void append(String text) {
        area.append(text + "\n");
        area.setCaretPosition(area.getDocument().getLength());
    }
}
