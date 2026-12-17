package com.mycompany.swing.repaso;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ListaTareas11 extends JFrame {

    private DefaultListModel<String> modelo;
    private JList<String> listaTareas;
    private JTextField txtNuevaTarea;

    public ListaTareas11() {
        // 1. Configuración de la ventana
        setTitle("Mi lista de tareas");
        setSize(480, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // 2. Campo de texto superior para escribir nuevas tareas
        JPanel panelSuperior = new JPanel(new BorderLayout(8, 8));
        panelSuperior.setBorder(BorderFactory.createEmptyBorder(10, 12, 0, 12));
        panelSuperior.add(new JLabel("Nueva tarea:"), BorderLayout.WEST);

        txtNuevaTarea = new JTextField();
        txtNuevaTarea.setFont(new Font("SansSerif", Font.PLAIN, 14));
        panelSuperior.add(txtNuevaTarea, BorderLayout.CENTER);
        add(panelSuperior, BorderLayout.NORTH);

        // 3. DefaultListModel con las tres tareas iniciales y JList
        modelo = new DefaultListModel<>();
        modelo.addElement("Leer apuntes");
        modelo.addElement("Hacer ejercicios");
        modelo.addElement("Entregar práctica");

        listaTareas = new JList<>(modelo);
        listaTareas.setFont(new Font("SansSerif", Font.PLAIN, 14));
        // Permitimos selección múltiple para la ampliación opcional de eliminar varias
        listaTareas.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);

        JScrollPane scrollLista = new JScrollPane(listaTareas);
        scrollLista.setBorder(BorderFactory.createEmptyBorder(0, 12, 0, 12));
        add(scrollLista, BorderLayout.CENTER);

        // 4. Botones inferiores: Añadir y Eliminar
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        JButton btnAnadir = new JButton("Añadir");
        JButton btnEliminar = new JButton("Eliminar");

        btnAnadir.setMnemonic(KeyEvent.VK_A);
        btnEliminar.setMnemonic(KeyEvent.VK_E);

        // Eventos para añadir (botón y tecla Enter en el campo)
        btnAnadir.addActionListener(e -> anadirTarea());
        txtNuevaTarea.addActionListener(e -> anadirTarea());

        // Evento para eliminar (recorriendo índices de mayor a menor)
        btnEliminar.addActionListener(e -> eliminarTareasSeleccionadas());

        panelBotones.add(btnAnadir);
        panelBotones.add(btnEliminar);
        add(panelBotones, BorderLayout.SOUTH);
    }

    private void anadirTarea() {
        String tarea = txtNuevaTarea.getText().trim();

        if (tarea.isEmpty()) {
            JOptionPane.showMessageDialog(
                this,
                "Escribe una tarea antes de añadirla.",
                "Campo vacío",
                JOptionPane.WARNING_MESSAGE
            );
            txtNuevaTarea.requestFocus();
            return;
        }

        // Comprobar si ya existe (ignorando mayúsculas/minúsculas)
        for (int i = 0; i < modelo.size(); i++) {
            if (modelo.getElementAt(i).equalsIgnoreCase(tarea)) {
                JOptionPane.showMessageDialog(
                    this,
                    "La tarea \"" + tarea + "\" ya está en la lista.",
                    "Tarea duplicada",
                    JOptionPane.WARNING_MESSAGE
                );
                txtNuevaTarea.selectAll();
                txtNuevaTarea.requestFocus();
                return;
            }
        }

        modelo.addElement(tarea);
        txtNuevaTarea.setText("");
        txtNuevaTarea.requestFocus();
    }

    private void eliminarTareasSeleccionadas() {
        int[] indices = listaTareas.getSelectedIndices();

        if (indices.length == 0) {
            JOptionPane.showMessageDialog(
                this,
                "Selecciona al menos una tarea para eliminar.",
                "Sin selección",
                JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        // Ampliación opcional: recorrer de mayor a menor para no desplazar los índices
        for (int i = indices.length - 1; i >= 0; i--) {
            modelo.removeElementAt(indices[i]);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new ListaTareas11().setVisible(true);
        });
    }
}