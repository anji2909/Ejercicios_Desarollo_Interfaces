
package com.mycompany.flowlayout01;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class FlowLayout01 {

    private static JLabel lblEstado;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            crearVentanaFlow();
            crearVentanaAbsoluta();
        });
    }

    private static void crearVentanaFlow() {
        JFrame f = new JFrame("FlowLayout - Ordenar en una fila");
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // Prueba cambiar CENTER por LEFT o RIGHT, y separaciones (hgap, vgap) a 5 o 25
        f.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 10));

        lblEstado = new JLabel("Estado: listo");
        lblEstado.setPreferredSize(new Dimension(220, 25));
        lblEstado.setHorizontalAlignment(SwingConstants.CENTER);

        JButton btnAceptar = new JButton("Aceptar");
        JButton btnLimpiar = new JButton("Limpiar");
        JButton btnSalir = new JButton("Salir");

        btnAceptar.addActionListener(e -> lblEstado.setText("Estado: Aceptar pulsado"));
        btnLimpiar.addActionListener(e -> lblEstado.setText("Estado: listo"));
        btnSalir.addActionListener(e -> f.dispose());

        f.add(btnAceptar);
        f.add(btnLimpiar);
        f.add(btnSalir);
        f.add(lblEstado);

        f.setSize(420, 180);
        f.setLocationRelativeTo(null);
        f.setVisible(true);
    }

    private static void crearVentanaAbsoluta() {
        JFrame fAbs = new JFrame("Posicionamiento absoluto (setLayout(null))");
        fAbs.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        fAbs.setLayout(null); // Sin gestor de layout

        JButton b1 = new JButton("Aceptar");
        JButton b2 = new JButton("Limpiar");
        JButton b3 = new JButton("Salir");

        b1.setBounds(20, 30, 100, 35);
        b2.setBounds(130, 30, 100, 35);
        b3.setBounds(240, 30, 100, 35);

        b1.addActionListener(e -> JOptionPane.showMessageDialog(fAbs, "Aceptar (absoluto)"));
        b2.addActionListener(e -> JOptionPane.showMessageDialog(fAbs, "Limpiar (absoluto)"));
        b3.addActionListener(e -> fAbs.dispose());

        fAbs.add(b1);
        fAbs.add(b2);
        fAbs.add(b3);

        fAbs.setSize(380, 150);
        fAbs.setLocation(120, 120);
        fAbs.setVisible(true);
    }
}