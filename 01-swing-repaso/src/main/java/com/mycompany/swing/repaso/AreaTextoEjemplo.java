package com.mycompany.swing.repaso;

import java.awt.BorderLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

public class AreaTextoEjemplo {

    public static void main(String[] args) {
        JFrame frame = new JFrame("Área de texto");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout(10, 10));
        JTextArea area = new JTextArea(5, 20); // 5 filas, 20 columnas       
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        JScrollPane scroll = new JScrollPane(area); // Añade barras de desplazamiento        
        JButton boton = new JButton("Mostrar texto");
        boton.addActionListener(e -> {
            JOptionPane.showMessageDialog(frame, "Has escrito:\n" + area.getText());
        });
        frame.add(scroll, BorderLayout.CENTER);
        frame.add(boton, BorderLayout.SOUTH);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
