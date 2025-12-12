
package ui;

import controller.GameController;
import model.Action;
import model.Character;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class SelectPanel extends JPanel {
    private final GameController controller;
    private final JList<Character> list = new JList<>(new DefaultListModel<>());
    private final JComboBox<Action> actionsBox = new JComboBox<>();
    private final JComboBox<Character> targetBox = new JComboBox<>();
    private final StatsPanel statsPanel;
    private final ResultPanel resultPanel;

    public SelectPanel(GameController controller, StatsPanel statsPanel, ResultPanel resultPanel) {
        this.controller = controller;
        this.statsPanel = statsPanel;
        this.resultPanel = resultPanel;

        setBorder(BorderFactory.createTitledBorder("Seleccionar personaje / Acciones"));
        setLayout(new BorderLayout(6,6));

        list.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        list.addListSelectionListener(e -> onSelectChanged());
        add(new JScrollPane(list), BorderLayout.CENTER);

        JPanel south = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(4,4,4,4);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0; gbc.gridy = 0;
        south.add(new JLabel("Acción:"), gbc);
        gbc.gridx = 1;
        south.add(actionsBox, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        south.add(new JLabel("Objetivo:"), gbc);
        gbc.gridx = 1;
        south.add(targetBox, gbc);

        JButton useBtn = new JButton("Usar acción");
        useBtn.addActionListener(e -> useAction());
        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2;
        south.add(useBtn, gbc);

        add(south, BorderLayout.SOUTH);

        refreshList();
    }

    public void refreshList() {
        DefaultListModel<Character> model = (DefaultListModel<Character>) list.getModel();
        model.clear();
        List<Character> roster = controller.getRoster();
        for (Character c : roster) model.addElement(c);

        targetBox.removeAllItems();
        for (Character c : roster) targetBox.addItem(c);
    }

    private void onSelectChanged() {
        Character sel = list.getSelectedValue();
        statsPanel.showCharacter(sel);
        actionsBox.removeAllItems();
        if (sel != null) {
            for (Action a : sel.getActions()) actionsBox.addItem(a);
        }
    }

    private void useAction() {
        Character actor = list.getSelectedValue();
        Action action = (Action) actionsBox.getSelectedItem();
        Character target = (Character) targetBox.getSelectedItem();
        if (actor == null || action == null || target == null) {
            JOptionPane.showMessageDialog(this, "Seleccione actor, acción y objetivo.");
            return;
        }
        String resultado = controller.performAction(actor, action, target);
        resultPanel.appendLine(resultado);
        // refresh panels
        statsPanel.showCharacter(actor);
        statsPanel.showCharacter(target); // to update if target was shown
        refreshList();
    }
}
