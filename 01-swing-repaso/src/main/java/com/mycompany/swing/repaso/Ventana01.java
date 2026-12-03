
package com.mycompany.swing.repaso;


import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Ventana01 {

    public static void main(String[] args) {
        // Siempre lanzamos la interfaz en el hilo de eventos de Swing (EDT)
        SwingUtilities.invokeLater(() -> {
            // 1. Configuración del JFrame
            JFrame ventana = new JFrame("Mi ventana personalizada");
            ventana.setSize(500, 250);
            ventana.setLocationRelativeTo(null); // Centra la ventana en pantalla
            ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            ventana.setLayout(new BorderLayout(10, 10));

            // 2. Etiqueta centrada
            String textoInicial = "¡Bienvenido a Swing!";
            JLabel lblMensaje = new JLabel(textoInicial, SwingConstants.CENTER);
            lblMensaje.setFont(new Font("SansSerif", Font.BOLD, 20));
            lblMensaje.setForeground(Color.DARK_GRAY);
            ventana.add(lblMensaje, BorderLayout.CENTER);

            // 3. Panel inferior con los tres botones
            JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));

            JButton btnSaludar = new JButton("Saludar");
            JButton btnRestablecer = new JButton("Restablecer");
            JButton btnSalir = new JButton("Salir");

            // Tooltips (texto al dejar el ratón encima)
            btnSaludar.setToolTipText("Muestra un saludo (Alt + S)");
            btnRestablecer.setToolTipText("Recupera el mensaje original (Alt + R)");
            btnSalir.setToolTipText("Cierra la aplicación (Alt + X)");

            // Mnemotécnicos (atajos con Alt + letra)
            btnSaludar.setMnemonic(KeyEvent.VK_S);
            btnRestablecer.setMnemonic(KeyEvent.VK_R);
            btnSalir.setMnemonic(KeyEvent.VK_X);

            // 4. Eventos (ActionListener)
            btnSaludar.addActionListener(e -> {
                lblMensaje.setText("¡Hola! Qué bien va Swing.");
                lblMensaje.setForeground(new Color(0, 128, 0)); // Verde (ampliación opcional)
            });

            btnRestablecer.addActionListener(e -> {
                lblMensaje.setText(textoInicial);
                lblMensaje.setForeground(Color.DARK_GRAY);
            });

            btnSalir.addActionListener(e -> {
                ventana.dispose(); // Cierra la ventana y termina el programa
            });

            // Añadimos botones al panel y el panel al sur de la ventana
            panelBotones.add(btnSaludar);
            panelBotones.add(btnRestablecer);
            panelBotones.add(btnSalir);
            ventana.add(panelBotones, BorderLayout.SOUTH);

            // Mostrar ventana
            ventana.setVisible(true);
        });
    }
}