package com.mycompany.swing.repaso;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Teclas05 extends JFrame {

    private int pulsaciones = 0;
    private JTextField txtCampo;
    private JLabel lblPulsaciones;
    private JLabel lblCaracteres;

    public Teclas05() {
        // 1. Ventana con GridLayout de 4 filas (1 columna)
        setTitle("Contador de teclas");
        setSize(450, 220);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(4, 1, 8, 8));

        // Fila 1: Instrucción
        JLabel lblInstruccion = new JLabel("Escribe algo en el campo:", SwingConstants.CENTER);
        lblInstruccion.setFont(new Font("SansSerif", Font.PLAIN, 14));

        // Fila 2: Campo de texto
        txtCampo = new JTextField();
        txtCampo.setFont(new Font("SansSerif", Font.PLAIN, 15));

        // Fila 3: Etiqueta de pulsaciones (y caracteres actuales)
        JPanel panelContadores = new JPanel(new GridLayout(1, 2));
        lblPulsaciones = new JLabel("Pulsaciones: 0", SwingConstants.CENTER);
        lblPulsaciones.setFont(new Font("SansSerif", Font.BOLD, 14));

        lblCaracteres = new JLabel("Caracteres actuales: 0", SwingConstants.CENTER);
        lblCaracteres.setFont(new Font("SansSerif", Font.PLAIN, 13));

        panelContadores.add(lblPulsaciones);
        panelContadores.add(lblCaracteres);

        // Fila 4: Botón Reset centrado
        JPanel panelBoton = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JButton btnReset = new JButton("Reset");
        btnReset.setMnemonic(KeyEvent.VK_R);
        panelBoton.add(btnReset);

        // 2. KeyAdapter en el campo de texto
        txtCampo.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                pulsaciones++;
                actualizarEtiquetas();
            }

            @Override
            public void keyReleased(KeyEvent e) {
                // Actualizamos caracteres al soltar para reflejar el texto ya procesado en el campo
                actualizarEtiquetas();
            }
        });

        // 3. Botón Reset: borra el texto y pone el contador a 0
        btnReset.addActionListener(e -> {
            txtCampo.setText("");
            pulsaciones = 0;
            actualizarEtiquetas();
            txtCampo.requestFocus();
        });

        // Añadir las 4 filas a la ventana
        add(lblInstruccion);
        add(txtCampo);
        add(panelContadores);
        add(panelBoton);
    }

    private void actualizarEtiquetas() {
        lblPulsaciones.setText("Pulsaciones: " + pulsaciones);
        lblCaracteres.setText("Caracteres actuales: " + txtCampo.getText().length());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new Teclas05().setVisible(true);
        });
    }
}