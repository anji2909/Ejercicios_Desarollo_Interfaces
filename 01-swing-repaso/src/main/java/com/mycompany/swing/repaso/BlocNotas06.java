package com.mycompany.swing.repaso;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class BlocNotas06 extends JFrame {

    private JTextArea areaTexto;

    public BlocNotas06() {
        // 1. Configuración de la ventana con BorderLayout
        setTitle("Bloc de notas");
        setSize(500, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // 2. Área de texto multilínea con ajuste de línea y por palabras
        areaTexto = new JTextArea(5, 20);
        areaTexto.setFont(new Font("SansSerif", Font.PLAIN, 14));
        areaTexto.setLineWrap(true);      // Salta de línea al llegar al borde
        areaTexto.setWrapStyleWord(true); // Corta por palabras completas, no a mitad de palabra

        // Envolver en JScrollPane y colocar en CENTER
        JScrollPane scrollPane = new JScrollPane(areaTexto);
        add(scrollPane, BorderLayout.CENTER);

        // 3. Panel inferior (SOUTH) con Mostrar texto, Insertar línea (opcional) y Limpiar
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 10));

        JButton btnMostrar = new JButton("Mostrar texto");
        JButton btnInsertarLinea = new JButton("Insertar línea"); // Ampliación opcional
        JButton btnLimpiar = new JButton("Limpiar");

        btnMostrar.setMnemonic(KeyEvent.VK_M);
        btnInsertarLinea.setMnemonic(KeyEvent.VK_I);
        btnLimpiar.setMnemonic(KeyEvent.VK_L);

        // 4. Eventos
        btnMostrar.addActionListener(e -> {
            String contenido = areaTexto.getText();
            if (contenido.trim().isEmpty()) {
                JOptionPane.showMessageDialog(
                    this,
                    "El bloc de notas está vacío.",
                    "Aviso",
                    JOptionPane.INFORMATION_MESSAGE
                );
            } else {
                JOptionPane.showMessageDialog(
                    this,
                    contenido,
                    "Contenido del bloc de notas",
                    JOptionPane.PLAIN_MESSAGE
                );
            }
        });

        // Ampliación opcional: añade una línea al final conservando lo escrito
        btnInsertarLinea.addActionListener(e -> {
            String prefijo = areaTexto.getText().isEmpty() ? "" : "\n";
            areaTexto.append(prefijo + "Nueva línea añadida con append().");
            areaTexto.requestFocus();
        });

        btnLimpiar.addActionListener(e -> {
            areaTexto.setText("");
            areaTexto.requestFocus();
        });

        panelBotones.add(btnMostrar);
        panelBotones.add(btnInsertarLinea);
        panelBotones.add(btnLimpiar);
        add(panelBotones, BorderLayout.SOUTH);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new BlocNotas06().setVisible(true);
        });
    }
}