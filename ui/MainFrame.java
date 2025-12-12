// java
package ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.HashMap;
import java.util.Map;

public class MainFrame extends JFrame {
    private final JList<String> actorList = new JList<>();
    private final DefaultListModel<String> actorListModel = new DefaultListModel<>();
    private final JComboBox<String> actionCombo = new JComboBox<>();
    private final JComboBox<String> targetCombo = new JComboBox<>();
    private final JButton useActionButton = new JButton("Usar acción");
    private final JButton addActionButton = new JButton("Añadir acción");
    private final JButton removeActionButton = new JButton("Eliminar acción");

    private final ResultPanel resultPanel = new ResultPanel();
    private final StatsPanel statsPanel = new StatsPanel();

    // simple storage de atributos por nombre
    private final Map<String, Integer> hpMap = new HashMap<>();
    private final Map<String, Integer> mpMap = new HashMap<>();
    private final Map<String, Integer> levelMap = new HashMap<>();
    private final Map<String, String> classMap = new HashMap<>();

    public MainFrame() {
        super("RPG - Simulador");
        setLayout(new BorderLayout(8, 8));
        initUI();
        populateDefaultActions();
        attachHandlers();
    }

    private void initUI() {
        JPanel center = new JPanel(new BorderLayout(8,8));
        center.setBorder(new EmptyBorder(6,6,6,6));
        add(center, BorderLayout.CENTER);

        // crear personaje
        JPanel createPanel = new JPanel(new GridBagLayout());
        createPanel.setBorder(BorderFactory.createTitledBorder("Crear personaje"));
        createPanel.setBackground(new Color(238,238,238));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(6,6,6,6);
        c.anchor = GridBagConstraints.WEST;

        JLabel nameLabel = new JLabel("Nombre:");
        JTextField nameField = new JTextField(12);
        JLabel classLabel = new JLabel("Clase:");
        JComboBox<String> classCombo = new JComboBox<>(new String[]{"Guerrero","Mago","Curandero"});
        JLabel levelLabel = new JLabel("Nivel:");
        JSpinner levelSpinner = new JSpinner(new SpinnerNumberModel(1,1,99,1));
        JLabel hpLabel = new JLabel("HP base:");
        JSpinner hpSpinner = new JSpinner(new SpinnerNumberModel(50,1,9999,1));
        JLabel mpLabel = new JLabel("MP base:");
        JSpinner mpSpinner = new JSpinner(new SpinnerNumberModel(10,0,9999,1));
        JButton createBtn = new JButton("Crear");

        c.gridx = 0; c.gridy = 0; createPanel.add(nameLabel, c);
        c.gridx = 1; createPanel.add(nameField, c);
        c.gridx = 0; c.gridy = 1; createPanel.add(classLabel, c);
        c.gridx = 1; createPanel.add(classCombo, c);
        c.gridx = 0; c.gridy = 2; createPanel.add(levelLabel, c);
        c.gridx = 1; createPanel.add(levelSpinner, c);
        c.gridx = 0; c.gridy = 3; createPanel.add(hpLabel, c);
        c.gridx = 1; createPanel.add(hpSpinner, c);
        c.gridx = 0; c.gridy = 4; createPanel.add(mpLabel, c);
        c.gridx = 1; createPanel.add(mpSpinner, c);
        c.gridx = 0; c.gridy = 5; c.gridwidth = 2; c.anchor = GridBagConstraints.CENTER;
        createPanel.add(createBtn, c);

        // estadísticas y resultados
        JPanel right = new JPanel(new GridLayout(2,1,6,6));
        right.add(statsPanel);
        right.add(resultPanel);
        right.setPreferredSize(new Dimension(320, 0));

        //  selector de personaje / acciones
        JPanel bottomLeft = new JPanel(new BorderLayout());
        bottomLeft.setBorder(BorderFactory.createTitledBorder("Seleccionar personaje / Acciones"));
        actorList.setModel(actorListModel);
        JScrollPane listScroll = new JScrollPane(actorList);
        bottomLeft.add(listScroll, BorderLayout.CENTER);

        JPanel actionControls = new JPanel(new GridBagLayout());
        actionControls.setBackground(new Color(238,238,238));
        GridBagConstraints a = new GridBagConstraints();
        a.insets = new Insets(4,4,4,4);

        a.gridx = 0; a.gridy = 0;
        actionControls.add(new JLabel("Acción:"), a);
        a.gridx = 1;
        actionControls.add(actionCombo, a);
        a.gridx = 2;
        actionControls.add(addActionButton, a);
        a.gridx = 3;
        actionControls.add(removeActionButton, a);

        a.gridx = 0; a.gridy = 1;
        actionControls.add(new JLabel("Objetivo:"), a);
        a.gridx = 1;
        actionControls.add(targetCombo, a);
        a.gridx = 0; a.gridy = 2; a.gridwidth = 4; a.anchor = GridBagConstraints.CENTER;
        actionControls.add(useActionButton, a);

        bottomLeft.add(actionControls, BorderLayout.SOUTH);


        JSplitPane topSplit = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, createPanel, right);
        topSplit.setResizeWeight(0.65);
        topSplit.setOneTouchExpandable(false);
        center.add(topSplit, BorderLayout.NORTH);

        JSplitPane bottomSplit = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, bottomLeft, new JPanel()); // right panel placeholder
        bottomSplit.setResizeWeight(0.65);
        bottomSplit.setOneTouchExpandable(false);
        center.add(bottomSplit, BorderLayout.CENTER);


        createBtn.addActionListener(e -> {
            String name = nameField.getText().trim();
            if (name.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Ingrese un nombre.");
                return;
            }
            if (actorListModel.contains(name)) {
                JOptionPane.showMessageDialog(this, "El personaje ya existe.");
                return;
            }
            int level = (Integer) levelSpinner.getValue();
            int hp = (Integer) hpSpinner.getValue();
            int mp = (Integer) mpSpinner.getValue();
            String cls = (String) classCombo.getSelectedItem();

            actorListModel.addElement(name);
            hpMap.put(name, hp);
            mpMap.put(name, mp);
            levelMap.put(name, level);
            classMap.put(name, cls);
            nameField.setText("");
            updateTargetCombo();
            resultPanel.append("Personaje creado: " + name + " (" + cls + ")");
        });


        setPreferredSize(new Dimension(1000,700));
        pack();
    }

    private void populateDefaultActions() {
        DefaultComboBoxModel<String> model = new DefaultComboBoxModel<>();
        model.addElement("Atacar");
        model.addElement("Curar");
        model.addElement("Defender");
        actionCombo.setModel(model);
    }

    private void attachHandlers() {
        actorList.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                String sel = actorList.getSelectedValue();
                if (sel != null) {
                    statsPanel.setStats(sel, classMap.get(sel), levelMap.get(sel), hpMap.get(sel), mpMap.get(sel));
                } else {
                    statsPanel.clear();
                }
                updateTargetCombo();
            }
        });

        addActionButton.addActionListener(e -> {
            String name = JOptionPane.showInputDialog(this, "Nombre de la acción:");
            if (name != null) {
                name = name.trim();
                if (!name.isEmpty()) {
                    ((DefaultComboBoxModel<String>) actionCombo.getModel()).addElement(name);
                }
            }
        });

        removeActionButton.addActionListener(e -> {
            Object sel = actionCombo.getSelectedItem();
            if (sel != null) {
                ((DefaultComboBoxModel<String>) actionCombo.getModel()).removeElement(sel);
            }
        });

        useActionButton.addActionListener(this::onUseAction);
    }

    private void updateTargetCombo() {
        DefaultComboBoxModel<String> model = new DefaultComboBoxModel<>();
        for (int i = 0; i < actorListModel.getSize(); i++) {
            model.addElement(actorListModel.getElementAt(i));
        }
        targetCombo.setModel(model);
        String selected = actorList.getSelectedValue();
        if (selected != null) {

            model.removeElement(selected); // evitar target sea el mismo actor
            DefaultComboBoxModel<String> newModel = new DefaultComboBoxModel<>();
            for (int i=0;i<model.getSize();i++) newModel.addElement(model.getElementAt(i));
            targetCombo.setModel(newModel);
        }
    }

    private void onUseAction(ActionEvent ev) {
        String actor = actorList.getSelectedValue();
        String action = (String) actionCombo.getSelectedItem();
        String target = (String) targetCombo.getSelectedItem();

        if (actor == null) {
            JOptionPane.showMessageDialog(this, "Seleccione un personaje que realice la acción.");
            return;
        }
        if (action == null) {
            JOptionPane.showMessageDialog(this, "Seleccione una acción.");
            return;
        }

        String msg;
        if (action.equalsIgnoreCase("Atacar")) {
            if (target == null) {
                JOptionPane.showMessageDialog(this, "Seleccione un objetivo.");
                return;
            }
            int dmg = 5 + (levelMap.getOrDefault(actor,1) * 2);
            int hpTarget = hpMap.getOrDefault(target, 0) - dmg;
            hpMap.put(target, Math.max(0, hpTarget));
            msg = actor + " usa " + action + " sobre " + target + " y causa " + dmg + " de daño.";
            statsPanel.setStats(target, classMap.get(target), levelMap.get(target), hpMap.get(target), mpMap.get(target));
        } else if (action.equalsIgnoreCase("Curar")) {
            int heal = 5 + levelMap.getOrDefault(actor,1);
            if (target == null) target = actor;
            int newHp = hpMap.getOrDefault(target,0) + heal;
            hpMap.put(target, newHp);
            msg = actor + " cura a " + target + " por " + heal + " HP.";
            statsPanel.setStats(target, classMap.get(target), levelMap.get(target), hpMap.get(target), mpMap.get(target));
        } else {
            msg = actor + " usa " + action + ".";
        }

        resultPanel.append(msg);
        // refrescar estadisticas del actor seleccionado
        String sel = actorList.getSelectedValue();
        if (sel != null) {
            statsPanel.setStats(sel, classMap.get(sel), levelMap.get(sel), hpMap.get(sel), mpMap.get(sel));
        }
    }
}
