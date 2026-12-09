package com.mycompany.swing.repaso;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Saludo03 extends JFrame {

    private JTextField txtNombre;

    public Saludo03() {
        // 1. Configuración de la ventana con FlowLayout
        setTitle("Saludo personalizado");
        setSize(450, 140);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout(FlowLayout.CENTER, 10, 25));

        // 2. Etiqueta, campo de texto (15 columnas) y botones
        JLabel lblNombre = new JLabel("Nombre:");
        txtNombre = new JTextField(15);
        JButton btnMostrar = new JButton("Mostrar");
        JButton btnLimpiar = new JButton("Limpiar");

        // 3. Asociar etiqueta al campo y asignar mnemotécnico 'N' (Alt + N)
        lblNombre.setDisplayedMnemonic('N');
        lblNombre.setLabelFor(txtNombre);
        
      
        // Mnemotécnicos y tooltips opcionales para los botones
        btnMostrar.setMnemonic(KeyEvent.VK_M);
        btnLimpiar.setMnemonic(KeyEvent.VK_L);
        btnMostrar.setToolTipText("Muestra el saludo (Alt + M o Enter)");
        btnLimpiar.setToolTipText("Borra el campo de texto (Alt + L)");

        // 4. Eventos
        btnMostrar.addActionListener(e -> mostrarSaludo());

        // Ampliación opcional: pulsar Enter en el JTextField ejecuta el saludo
        txtNombre.addActionListener(e -> mostrarSaludo());

        btnLimpiar.addActionListener(e -> {
            txtNombre.setText("");
            txtNombre.requestFocus(); // Devuelve el cursor al campo
        });

        // Añadir componentes a la ventana
        add(lblNombre);
        add(txtNombre);
        add(btnMostrar);
        add(btnLimpiar);
    }

    private void mostrarSaludo() {
        String nombre = txtNombre.getText().trim();

        if (nombre.isEmpty()) {
            JOptionPane.showMessageDialog(
                this,
                "Debes escribir un nombre antes de saludar.",
                "Campo vacío",
                JOptionPane.WARNING_MESSAGE
            );
            txtNombre.requestFocus();
        } else {
            JOptionPane.showMessageDialog(
                this,
                "Hola, " + nombre + "!",
                "Saludo",
                JOptionPane.INFORMATION_MESSAGE
            );
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new Saludo03().setVisible(true);
        });
    }
}