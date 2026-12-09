package com.mycompany.swing.repaso;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Selector08 extends JFrame {

    private JComboBox<String> cmbCurso;
    private JSpinner spnHoras;
    private JLabel lblHorasSeleccionadas;

    public Selector08() {
        // 1. Configuración de la ventana
        setTitle("Selector de opciones");
        setSize(480, 230);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JPanel panelCentro = new JPanel(new GridLayout(3, 1, 8, 8));
        panelCentro.setBorder(BorderFactory.createEmptyBorder(12, 15, 0, 15));

        // 2. JComboBox con los cursos indicados
        JPanel panelCurso = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 2));
        JLabel lblCurso = new JLabel("Curso:");
        String[] cursos = {"1.º DAM", "2.º DAM", "1.º DAW", "2.º DAW"};
        cmbCurso = new JComboBox<>(cursos);
        cmbCurso.setSelectedItem("2.º DAM");
        panelCurso.add(lblCurso);
        panelCurso.add(cmbCurso);

        // 3. JSpinner con valor inicial 1, mínimo 1, máximo 10 y paso 1
        JPanel panelHoras = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 2));
        JLabel lblHoras = new JLabel("Horas semanales:");
        spnHoras = new JSpinner(new SpinnerNumberModel(1, 1, 10, 1));
        spnHoras.setToolTipText("Selecciona entre 1 y 10 horas semanales"); // Ampliación opcional
        panelHoras.add(lblHoras);
        panelHoras.add(spnHoras);

        // Etiqueta actualizada mediante ChangeListener
        lblHorasSeleccionadas = new JLabel("", SwingConstants.CENTER);
        lblHorasSeleccionadas.setFont(new Font("SansSerif", Font.BOLD, 14));
        lblHorasSeleccionadas.setOpaque(true);
        lblHorasSeleccionadas.setBackground(new Color(224, 244, 224));
        lblHorasSeleccionadas.setForeground(new Color(0, 100, 0));
        actualizarEtiquetaHoras();

        // ChangeListener en el JSpinner
        spnHoras.addChangeListener(e -> actualizarEtiquetaHoras());

        panelCentro.add(panelCurso);
        panelCentro.add(panelHoras);
        panelCentro.add(lblHorasSeleccionadas);
        add(panelCentro, BorderLayout.CENTER);

        // 4. Botón Mostrar en la parte inferior
        JPanel panelBoton = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        JButton btnMostrar = new JButton("Mostrar");
        btnMostrar.setMnemonic(KeyEvent.VK_M);

        btnMostrar.addActionListener(e -> {
            String curso = (String) cmbCurso.getSelectedItem();
            int horas = (Integer) spnHoras.getValue();
            String plural = (horas == 1) ? "hora semanal" : "horas semanales";

            JOptionPane.showMessageDialog(
                this,
                "Curso: " + curso + "\nDedicación: " + horas + " " + plural + ".",
                "Selección actual",
                JOptionPane.INFORMATION_MESSAGE
            );
        });

        panelBoton.add(btnMostrar);
        add(panelBoton, BorderLayout.SOUTH);
    }

    private void actualizarEtiquetaHoras() {
        int horas = (Integer) spnHoras.getValue();
        String plural = (horas == 1) ? "hora semanal" : "horas semanales";
        lblHorasSeleccionadas.setText("Has seleccionado " + horas + " " + plural + ".");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new Selector08().setVisible(true);
        });
    }
}