package com.mycompany.swing.repaso;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;

public class PrimeraTabla13 extends JFrame {

    private DefaultTableModel modeloTabla;
    private JTable tablaAlumnos;
    private JTextField txtNuevoNombre;
    private JComboBox<String> cmbNuevoCurso;

    public PrimeraTabla13() {
        // 1. Configuración de la ventana
        setTitle("Mi primera tabla");
        setSize(560, 360);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // 2. Barra de menú: Archivo > Salir y Ayuda > Acerca de
        JMenuBar menuBar = new JMenuBar();

        JMenu menuArchivo = new JMenu("Archivo");
        menuArchivo.setMnemonic(KeyEvent.VK_A);
        JMenuItem itemSalir = new JMenuItem("Salir", KeyEvent.VK_S);
        itemSalir.addActionListener(e -> dispose());
        menuArchivo.add(itemSalir);

        JMenu menuAyuda = new JMenu("Ayuda");
        menuAyuda.setMnemonic(KeyEvent.VK_H);
        JMenuItem itemAcercaDe = new JMenuItem("Acerca de", KeyEvent.VK_C);
        itemAcercaDe.addActionListener(e -> JOptionPane.showMessageDialog(
            this,
            "Práctica 1 - Java Swing\nEjercicio 13: Mi primera tabla",
            "Acerca de",
            JOptionPane.INFORMATION_MESSAGE
        ));
        menuAyuda.add(itemAcercaDe);

        menuBar.add(menuArchivo);
        menuBar.add(menuAyuda);
        setJMenuBar(menuBar);

        // 3. JTable con columnas Nombre y Curso y tres filas iniciales (Ana, Mario y Lucía)
        String[] columnas = {"Nombre", "Curso"};
        Object[][] datosIniciales = {
            {"Ana", "2.º DAM"},
            {"Mario", "1.º DAW"},
            {"Lucía", "2.º DAM"}
        };

        // Usamos DefaultTableModel para poder añadir filas dinámicamente (ampliación opcional)
        modeloTabla = new DefaultTableModel(datosIniciales, columnas) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Evita editar celdas directamente con doble clic
            }
        };

        tablaAlumnos = new JTable(modeloTabla);
        tablaAlumnos.setFont(new Font("SansSerif", Font.PLAIN, 14));
        tablaAlumnos.setRowHeight(24);
        tablaAlumnos.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JScrollPane scrollTabla = new JScrollPane(tablaAlumnos);

        // Barra superior dentro de la pestaña Alumnos para añadir filas dinámicamente
        JPanel panelAlta = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 6));
        panelAlta.add(new JLabel("Nombre:"));
        txtNuevoNombre = new JTextField(12);
        panelAlta.add(txtNuevoNombre);

        panelAlta.add(new JLabel("Curso:"));
        cmbNuevoCurso = new JComboBox<>(new String[]{"1.º DAM", "2.º DAM", "1.º DAW", "2.º DAW"});
        panelAlta.add(cmbNuevoCurso);

        JButton btnAnadirFila = new JButton("Añadir fila");
        btnAnadirFila.addActionListener(e -> anadirFila());
        txtNuevoNombre.addActionListener(e -> anadirFila());
        panelAlta.add(btnAnadirFila);

        JPanel panelPestanaAlumnos = new JPanel(new BorderLayout(8, 8));
        panelPestanaAlumnos.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
        panelPestanaAlumnos.add(panelAlta, BorderLayout.NORTH);
        panelPestanaAlumnos.add(scrollTabla, BorderLayout.CENTER);

        // 4. Pestaña Información con una etiqueta
        JPanel panelPestanaInfo = new JPanel(new BorderLayout());
        JLabel lblInfo = new JLabel(
            "Selecciona un alumno en la pestaña \"Alumnos\" y pulsa \"Ver datos\".",
            SwingConstants.CENTER
        );
        lblInfo.setFont(new Font("SansSerif", Font.PLAIN, 14));
        panelPestanaInfo.add(lblInfo, BorderLayout.CENTER);

        // JTabbedPane con las dos pestañas
        JTabbedPane pestanas = new JTabbedPane();
        pestanas.addTab("Alumnos", panelPestanaAlumnos);
        pestanas.addTab("Información", panelPestanaInfo);
        add(pestanas, BorderLayout.CENTER);

        // 5. Botón inferior "Ver datos"
        JPanel panelBoton = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        JButton btnVerDatos = new JButton("Ver datos");
        btnVerDatos.setMnemonic(KeyEvent.VK_V);

        btnVerDatos.addActionListener(e -> {
            int fila = tablaAlumnos.getSelectedRow();
            if (fila == -1) {
                JOptionPane.showMessageDialog(
                    this,
                    "Selecciona primero una fila de la tabla.",
                    "Sin selección",
                    JOptionPane.WARNING_MESSAGE
                );
                return;
            }

            Object nombre = modeloTabla.getValueAt(fila, 0);
            Object curso = modeloTabla.getValueAt(fila, 1);
            JOptionPane.showMessageDialog(
                this,
                "Fila seleccionada #" + (fila + 1) + "\nNombre: " + nombre + "\nCurso: " + curso,
                "Datos del alumno",
                JOptionPane.INFORMATION_MESSAGE
            );
        });

        panelBoton.add(btnVerDatos);
        add(panelBoton, BorderLayout.SOUTH);
    }

    private void anadirFila() {
        String nombre = txtNuevoNombre.getText().trim();
        if (nombre.isEmpty()) {
            JOptionPane.showMessageDialog(
                this,
                "Escribe un nombre para añadir una fila.",
                "Campo vacío",
                JOptionPane.WARNING_MESSAGE
            );
            txtNuevoNombre.requestFocus();
            return;
        }

        String curso = (String) cmbNuevoCurso.getSelectedItem();
        modeloTabla.addRow(new Object[]{nombre, curso});
        txtNuevoNombre.setText("");
        txtNuevoNombre.requestFocus();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new PrimeraTabla13().setVisible(true);
        });
    }
}