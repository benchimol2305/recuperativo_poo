// src/ui/CreatePanel.java
package ui;

import model.Character;

import javax.swing.*;
import java.awt.*;
import java.util.function.Consumer;

public class CreatePanel extends JPanel {
    private final JTextField nameField = new JTextField();
    private final JComboBox<String> classBox = new JComboBox<>(new String[]{"Guerrero", "Mago", "caballero"});
    private final JSpinner levelSpinner = new JSpinner(new SpinnerNumberModel(1, 1, 99, 1));
    private final JSpinner hpSpinner = new JSpinner(new SpinnerNumberModel(50, 10, 500, 1));
    private final JSpinner mpSpinner = new JSpinner(new SpinnerNumberModel(10, 0, 500, 1));
    private Consumer<Character> onCreated;

    public CreatePanel(controller.GameController controller) {
        setBorder(BorderFactory.createTitledBorder("Crear personaje"));
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(4,4,4,4);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0; gbc.gridy = 0;
        add(new JLabel("Nombre:"), gbc);
        gbc.gridx = 1; add(nameField, gbc);

        gbc.gridx = 0; gbc.gridy = 1; add(new JLabel("Clase:"), gbc);
        gbc.gridx = 1; add(classBox, gbc);

        gbc.gridx = 0; gbc.gridy = 2; add(new JLabel("Nivel:"), gbc);
        gbc.gridx = 1; add(levelSpinner, gbc);

        gbc.gridx = 0; gbc.gridy = 3; add(new JLabel("HP base:"), gbc);
        gbc.gridx = 1; add(hpSpinner, gbc);

        gbc.gridx = 0; gbc.gridy = 4; add(new JLabel("MP base:"), gbc);
        gbc.gridx = 1; add(mpSpinner, gbc);

        JButton createBtn = new JButton("Crear");
        createBtn.addActionListener(e -> createCharacter());
        gbc.gridx = 0; gbc.gridy = 5; gbc.gridwidth = 2;
        add(createBtn, gbc);
    }

    private void createCharacter() {
        String name = nameField.getText().trim();
        String cls = (String) classBox.getSelectedItem();
        int lvl = (Integer) levelSpinner.getValue();
        int baseHp = (Integer) hpSpinner.getValue();
        int baseMp = (Integer) mpSpinner.getValue();

        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "El nombre es obligatorio.");
            return;
        }

        Character c = Character.createRandom(name, cls, lvl, baseHp, baseMp);
        if (onCreated != null) onCreated.accept(c);
        // limpiar inputs
        nameField.setText("");
    }

    public void setOnCharacterCreated(Consumer<Character> callback) {
        this.onCreated = callback;
    }
}
