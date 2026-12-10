package com.mycompany.swing.repaso;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ListaColores09 extends JFrame {

    private JList<String> listaColores;
    private JLabel lblMuestraColor;

    public ListaColores09() {
        // 1. Configuración de la ventana
        setTitle("Lista de colores");
        setSize(450, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // 2. Array de colores, JList con SINGLE_SELECTION y JScrollPane
        String[] colores = {"Rojo", "Verde", "Azul", "Amarillo"};
        listaColores = new JList<>(colores);
        listaColores.setFont(new Font("SansSerif", Font.PLAIN, 15));
        listaColores.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JScrollPane scrollLista = new JScrollPane(listaColores);
        scrollLista.setBorder(BorderFactory.createEmptyBorder(10, 12, 0, 12));

        // Ampliación opcional: etiqueta que cambia de color de fondo al seleccionar
        lblMuestraColor = new JLabel("Sin color seleccionado", SwingConstants.CENTER);
        lblMuestraColor.setFont(new Font("SansSerif", Font.BOLD, 14));
        lblMuestraColor.setOpaque(true);
        lblMuestraColor.setBackground(Color.LIGHT_GRAY);
        lblMuestraColor.setForeground(Color.BLACK);
        lblMuestraColor.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        listaColores.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                actualizarMuestraColor(listaColores.getSelectedValue());
            }
        });

        // Panel central con la lista y la etiqueta de muestra
        JPanel panelCentro = new JPanel(new BorderLayout(8, 8));
        panelCentro.add(scrollLista, BorderLayout.CENTER);
        panelCentro.add(lblMuestraColor, BorderLayout.SOUTH);
        add(panelCentro, BorderLayout.CENTER);

        // 3. Botón "Mostrar seleccionado"
        JPanel panelBoton = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        JButton btnMostrar = new JButton("Mostrar seleccionado");
        btnMostrar.setMnemonic(KeyEvent.VK_M);

        btnMostrar.addActionListener(e -> {
            String color = listaColores.getSelectedValue();
            if (color == null) {
                JOptionPane.showMessageDialog(
                    this,
                    "No hay ningún color seleccionado en la lista.",
                    "Aviso",
                    JOptionPane.WARNING_MESSAGE
                );
            } else {
                JOptionPane.showMessageDialog(
                    this,
                    "Has seleccionado el color: " + color,
                    "Color elegido",
                    JOptionPane.INFORMATION_MESSAGE
                );
            }
        });

        panelBoton.add(btnMostrar);
        add(panelBoton, BorderLayout.SOUTH);
    }

    private void actualizarMuestraColor(String color) {
        if (color == null) {
            lblMuestraColor.setText("Sin color seleccionado");
            lblMuestraColor.setBackground(Color.LIGHT_GRAY);
            lblMuestraColor.setForeground(Color.BLACK);
            return;
        }

        lblMuestraColor.setText("Color actual: " + color);
        switch (color) {
            case "Rojo" -> {
                lblMuestraColor.setBackground(new Color(220, 53, 69));
                lblMuestraColor.setForeground(Color.WHITE);
            }
            case "Verde" -> {
                lblMuestraColor.setBackground(new Color(40, 167, 69));
                lblMuestraColor.setForeground(Color.WHITE);
            }
            case "Azul" -> {
                lblMuestraColor.setBackground(new Color(0, 123, 255));
                lblMuestraColor.setForeground(Color.WHITE);
            }
            case "Amarillo" -> {
                lblMuestraColor.setBackground(new Color(255, 193, 7));
                lblMuestraColor.setForeground(Color.BLACK);
            }
            default -> {
                lblMuestraColor.setBackground(Color.LIGHT_GRAY);
                lblMuestraColor.setForeground(Color.BLACK);
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new ListaColores09().setVisible(true);
        });
    }
}