package com.mycompany.swing.repaso;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class CestaFrutas10 extends JFrame {

    private JList<String> listaFrutas;

    public CestaFrutas10() {
        // 1. Configuración de la ventana
        setTitle("Cesta de frutas");
        setSize(450, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // 2. Cinco frutas, MULTIPLE_INTERVAL_SELECTION y JScrollPane
        String[] frutas = {"Manzana", "Plátano", "Pera", "Naranja", "Fresa"};
        listaFrutas = new JList<>(frutas);
        listaFrutas.setFont(new Font("SansSerif", Font.PLAIN, 15));
        listaFrutas.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);

        JScrollPane scrollFrutas = new JScrollPane(listaFrutas);
        scrollFrutas.setBorder(BorderFactory.createEmptyBorder(10, 12, 0, 12));
        add(scrollFrutas, BorderLayout.CENTER);

        // 3. Botón "Mostrar selección"
        JPanel panelBoton = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        JButton btnMostrar = new JButton("Mostrar selección");
        btnMostrar.setMnemonic(KeyEvent.VK_M);

        btnMostrar.addActionListener(e -> {
            List<String> seleccionadas = listaFrutas.getSelectedValuesList();

            if (seleccionadas.isEmpty()) {
                JOptionPane.showMessageDialog(
                    this,
                    "No has seleccionado ninguna fruta.",
                    "Cesta vacía",
                    JOptionPane.WARNING_MESSAGE
                );
            } else {
                StringBuilder mensaje = new StringBuilder();
                mensaje.append("Frutas seleccionadas (")
                       .append(seleccionadas.size())
                       .append("):\n");

                for (String fruta : seleccionadas) {
                    mensaje.append("- ").append(fruta).append("\n");
                }

                JOptionPane.showMessageDialog(
                    this,
                    mensaje.toString().trim(),
                    "Tu cesta de frutas",
                    JOptionPane.INFORMATION_MESSAGE
                );
            }
        });

        panelBoton.add(btnMostrar);
        add(panelBoton, BorderLayout.SOUTH);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new CestaFrutas10().setVisible(true);
        });
    }
}