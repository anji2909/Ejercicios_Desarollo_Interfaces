package com.mycompany.swing.repaso;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Contador02 extends JFrame {

    // Atributos de instancia
    private int contador = 0;
    private JLabel lblContador;

    public Contador02() {
        // 1. Configuración de la ventana
        setTitle("Contador de clics");
        setSize(450, 220);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // 2. Panel central con el contador y texto informativo
        JPanel panelCentro = new JPanel(new GridLayout(2, 1));
        
        lblContador = new JLabel("Contador: 0", SwingConstants.CENTER);
        lblContador.setFont(new Font("SansSerif", Font.BOLD, 24));
        lblContador.setForeground(Color.BLACK);

        JLabel lblInfo = new JLabel("El contador se muestra en rojo cuando supera 5.", SwingConstants.CENTER);
        lblInfo.setFont(new Font("SansSerif", Font.PLAIN, 12));
        lblInfo.setForeground(Color.DARK_GRAY);

        panelCentro.add(lblContador);
        panelCentro.add(lblInfo);
        add(panelCentro, BorderLayout.CENTER);

        // 3. Panel inferior con los botones
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));

        JButton btnIncrementar = new JButton("+1");
        JButton btnDecrementar = new JButton("-1"); // Ampliación opcional
        JButton btnReset = new JButton("Reset");

        // Mnemotécnicos (Alt + tecla)
        btnIncrementar.setMnemonic(KeyEvent.VK_1);
        btnDecrementar.setMnemonic(KeyEvent.VK_2);
        btnReset.setMnemonic(KeyEvent.VK_R);

        // Tooltips
        btnIncrementar.setToolTipText("Suma 1 al contador (Alt + 1)");
        btnDecrementar.setToolTipText("Resta 1 sin bajar de 0 (Alt + 2)");
        btnReset.setToolTipText("Reinicia el contador a 0 (Alt + R)");

        // 4. Eventos conectados al método actualizarEtiqueta()
        btnIncrementar.addActionListener(e -> {
            contador++;
            actualizarEtiqueta();
        });

        btnDecrementar.addActionListener(e -> {
            if (contador > 0) {
                contador--;
                actualizarEtiqueta();
            }
        });

        btnReset.addActionListener(e -> {
            contador = 0;
            actualizarEtiqueta();
        });

        panelBotones.add(btnIncrementar);
        panelBotones.add(btnDecrementar);
        panelBotones.add(btnReset);
        add(panelBotones, BorderLayout.SOUTH);
    }

    // Método para centralizar la actualización de texto y color
    private void actualizarEtiqueta() {
        lblContador.setText("Contador: " + contador);
        if (contador > 5) {
            lblContador.setForeground(Color.RED);
        } else {
            lblContador.setForeground(Color.BLACK);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new Contador02().setVisible(true);
        });
    }
}