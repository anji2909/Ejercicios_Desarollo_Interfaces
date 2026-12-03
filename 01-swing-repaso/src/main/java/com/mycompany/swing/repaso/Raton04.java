package com.mycompany.swing.repaso;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Raton04 extends JFrame {

    private JLabel lblZona;
    private JLabel lblClic;

    public Raton04() {
        // 1. Configuración de la ventana
        setTitle("Jugando con el ratón");
        setSize(450, 220);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // 2. Etiqueta principal (grande, centrada, opaca y fondo gris)
        lblZona = new JLabel("Pasa el ratón por aquí.", SwingConstants.CENTER);
        lblZona.setFont(new Font("SansSerif", Font.BOLD, 20));
        lblZona.setOpaque(true); // IMPRESCINDIBLE para que se vea el color de fondo
        lblZona.setBackground(Color.LIGHT_GRAY);

        // Etiqueta inferior para la ampliación opcional del clic
        lblClic = new JLabel("Haz clic en la zona superior.", SwingConstants.CENTER);
        lblClic.setFont(new Font("SansSerif", Font.PLAIN, 13));
        lblClic.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));

        // 3. Escuchador de ratón usando MouseAdapter
        lblZona.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                lblZona.setText("¡Ratón dentro!");
                lblZona.setBackground(new Color(144, 238, 144)); // Verde claro
            }

            @Override
            public void mouseExited(MouseEvent e) {
                lblZona.setText("Pasa el ratón por aquí.");
                lblZona.setBackground(Color.LIGHT_GRAY);
            }

            @Override
            public void mouseClicked(MouseEvent e) {
                lblClic.setText("¡Has hecho clic! Coordenadas: (" + e.getX() + ", " + e.getY() + ")");
            }
        });

        // 4. Añadir componentes a la ventana
        add(lblZona, BorderLayout.CENTER);
        add(lblClic, BorderLayout.SOUTH);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new Raton04().setVisible(true);
        });
    }
}