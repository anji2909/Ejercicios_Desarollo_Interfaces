package com.mycompany.swing.repaso;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class PanelControles12 extends JFrame {

    private JSlider sliderNivel;
    private JProgressBar barraProgreso;
    private JLabel lblEstadoEdicion;
    private JLabel lblCategoriaNivel;
    private JToggleButton btnToggleBloqueo;

    public PanelControles12() {
        // 1. Configuración de la ventana
        setTitle("Panel de controles");
        setSize(500, 260);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JPanel panelCentro = new JPanel(new GridLayout(3, 1, 10, 10));
        panelCentro.setBorder(BorderFactory.createEmptyBorder(12, 15, 0, 15));

        // 2. JSlider de 0 a 100 con marcas y valor inicial 0
        JPanel panelSlider = new JPanel(new BorderLayout(8, 0));
        panelSlider.add(new JLabel("Nivel:"), BorderLayout.WEST);

        sliderNivel = new JSlider(0, 100, 0);
        sliderNivel.setMajorTickSpacing(25);
        sliderNivel.setMinorTickSpacing(5);
        sliderNivel.setPaintTicks(true);
        sliderNivel.setPaintLabels(true);
        panelSlider.add(sliderNivel, BorderLayout.CENTER);

        // 3. JProgressBar con texto visible
        barraProgreso = new JProgressBar(0, 100);
        barraProgreso.setValue(0);
        barraProgreso.setStringPainted(true);
        barraProgreso.setFont(new Font("SansSerif", Font.BOLD, 14));

        // Fila inferior del centro: estado de edición y categoría de nivel (ampliación opcional)
        JPanel panelInfo = new JPanel(new GridLayout(1, 2, 10, 0));
        lblEstadoEdicion = new JLabel("Edición activada", SwingConstants.LEFT);
        lblEstadoEdicion.setFont(new Font("SansSerif", Font.PLAIN, 13));

        lblCategoriaNivel = new JLabel("Nivel: Bajo", SwingConstants.RIGHT);
        lblCategoriaNivel.setFont(new Font("SansSerif", Font.BOLD, 13));

        panelInfo.add(lblEstadoEdicion);
        panelInfo.add(lblCategoriaNivel);

        // 4. ChangeListener para copiar el valor del deslizador a la barra y actualizar categoría
        sliderNivel.addChangeListener(e -> actualizarControles());

        panelCentro.add(panelSlider);
        panelCentro.add(barraProgreso);
        panelCentro.add(panelInfo);
        add(panelCentro, BorderLayout.CENTER);

        // 5. JToggleButton para bloquear / desbloquear el deslizador
        JPanel panelBoton = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        btnToggleBloqueo = new JToggleButton("Bloquear / desbloquear");
        btnToggleBloqueo.setMnemonic(KeyEvent.VK_B);

        btnToggleBloqueo.addActionListener(e -> {
            boolean bloqueado = btnToggleBloqueo.isSelected();
            sliderNivel.setEnabled(!bloqueado);
            if (bloqueado) {
                lblEstadoEdicion.setText("Edición bloqueada");
                lblEstadoEdicion.setForeground(Color.RED);
            } else {
                lblEstadoEdicion.setText("Edición activada");
                lblEstadoEdicion.setForeground(Color.BLACK);
            }
        });

        panelBoton.add(btnToggleBloqueo);
        add(panelBoton, BorderLayout.SOUTH);

        // Sincronización inicial
        actualizarControles();
    }

    private void actualizarControles() {
        int valor = sliderNivel.getValue();
        barraProgreso.setValue(valor);

        // Ampliación opcional: nivel bajo (0-33), medio (34-66), alto (67-100)
        if (valor <= 33) {
            lblCategoriaNivel.setText("Nivel: Bajo");
            lblCategoriaNivel.setForeground(new Color(0, 128, 0));
        } else if (valor <= 66) {
            lblCategoriaNivel.setText("Nivel: Medio");
            lblCategoriaNivel.setForeground(new Color(204, 119, 0));
        } else {
            lblCategoriaNivel.setText("Nivel: Alto");
            lblCategoriaNivel.setForeground(new Color(180, 0, 0));
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new PanelControles12().setVisible(true);
        });
    }
}