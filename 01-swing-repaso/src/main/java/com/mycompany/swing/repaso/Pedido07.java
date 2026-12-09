package com.mycompany.swing.repaso;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.*;

public class Pedido07 extends JFrame {

    private JRadioButton rbMediano;
    private JRadioButton rbGrande;
    private JRadioButton rbPequeño;
    private JCheckBox chkQueso;
    private JCheckBox chkTomate;
    private JCheckBox chkChampiñones;
    private JLabel lblResumen;

    public Pedido07() {
        // 1. Configuración de la ventana
        setTitle("Configura tu pedido");
        setSize(520, 260);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // Panel superior/central para Tamaño y Extras + resumen en vivo
        JPanel panelOpciones = new JPanel(new GridLayout(3, 1, 8, 8));
        panelOpciones.setBorder(BorderFactory.createEmptyBorder(10, 12, 10, 12));

        // 2. Panel con borde titulado: Tamaño (JRadioButton + ButtonGroup)
        JPanel panelTamano = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 5));
        panelTamano.setBorder(new TitledBorder("Tamaño"));

        rbMediano = new JRadioButton("Mediano", true); // Seleccionado por defecto
        rbGrande = new JRadioButton("Grande");
        rbPequeño = new JRadioButton("Pequeño");

        ButtonGroup grupoTamano = new ButtonGroup();
        grupoTamano.add(rbMediano);
        grupoTamano.add(rbGrande);
        grupoTamano.add(rbPequeño);

        panelTamano.add(rbMediano);
        panelTamano.add(rbGrande);
        panelTamano.add(rbPequeño);

        // 3. Panel con borde titulado: Extras (JCheckBox independientes)
        JPanel panelExtras = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 5));
        panelExtras.setBorder(new TitledBorder("Extras"));

        chkQueso = new JCheckBox("Queso");
        chkTomate = new JCheckBox("Tomate");
        chkChampiñones = new JCheckBox("Champiñones");

        panelExtras.add(chkQueso);
        panelExtras.add(chkTomate);
        panelExtras.add(chkChampiñones);

        // Etiqueta de resumen (se actualiza en vivo con ItemListener y al pulsar Mostrar pedido)
        lblResumen = new JLabel("", SwingConstants.CENTER);
        lblResumen.setFont(new Font("SansSerif", Font.BOLD, 14));
        lblResumen.setOpaque(true);
        lblResumen.setBackground(new Color(224, 244, 224));
        lblResumen.setForeground(new Color(0, 100, 0));

        panelOpciones.add(panelTamano);
        panelOpciones.add(panelExtras);
        panelOpciones.add(lblResumen);
        add(panelOpciones, BorderLayout.CENTER);

        // 4. Botones inferiores: Mostrar pedido y Limpiar
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        JButton btnMostrar = new JButton("Mostrar pedido");
        JButton btnLimpiar = new JButton("Limpiar");

        btnMostrar.setMnemonic(KeyEvent.VK_M);
        btnLimpiar.setMnemonic(KeyEvent.VK_L);

        // Ampliación opcional: ItemListener para actualizar la etiqueta al cambiar cualquier opción
        ItemListener actualizador = e -> actualizarResumen();
        rbMediano.addItemListener(actualizador);
        rbGrande.addItemListener(actualizador);
        rbPequeño.addItemListener(actualizador);
        chkQueso.addItemListener(actualizador);
        chkTomate.addItemListener(actualizador);
        chkChampiñones.addItemListener(actualizador);

        btnMostrar.addActionListener(e -> {
            String resumen = construirResumen();
            lblResumen.setText(resumen);
            JOptionPane.showMessageDialog(
                this,
                resumen,
                "Resumen del pedido",
                JOptionPane.INFORMATION_MESSAGE
            );
        });

        btnLimpiar.addActionListener(e -> {
            rbMediano.setSelected(true);
            chkQueso.setSelected(false);
            chkTomate.setSelected(false);
            chkChampiñones.setSelected(false);
            actualizarResumen();
        });

        panelBotones.add(btnMostrar);
        panelBotones.add(btnLimpiar);
        add(panelBotones, BorderLayout.SOUTH);

        // Inicializar etiqueta con valores por defecto
        actualizarResumen();
    }

    private String construirResumen() {
        String tamano = rbMediano.isSelected() ? "Mediano"
                      : rbGrande.isSelected()  ? "Grande"
                      : "Pequeño";

        StringBuilder sb = new StringBuilder("Pedido: " + tamano);
        if (chkQueso.isSelected()) {
            sb.append(" + queso");
        }
        if (chkTomate.isSelected()) {
            sb.append(" + tomate");
        }
        if (chkChampiñones.isSelected()) {
            sb.append(" + champiñones");
        }
        return sb.toString();
    }

    private void actualizarResumen() {
        lblResumen.setText(construirResumen());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new Pedido07().setVisible(true);
        });
    }
}