package ui;

import javax.swing.*;
import java.awt.*;
import static ui.Login.usuarioLogueado;

public class MainMenu extends JFrame {
    public MainMenu() {
        setTitle("Sistema de Gestión de Personal - V5");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(4, 1));

        JButton btnEmpleados = new JButton("Gestión de Empleados");
        JButton btnNovedades = new JButton("Gestión de Novedades");

        // ✅ Nuevo botón visible solo para rol Admin
        JButton btnUsuarios = new JButton("Gestión de Usuarios");
        if (usuarioLogueado != null && !"Admin".equals(usuarioLogueado.getRol())) {
            btnUsuarios.setEnabled(false);
        }

        JButton btnSalir = new JButton("Salir");

        btnEmpleados.addActionListener(e -> new VistaEmpleados());
        btnNovedades.addActionListener(e -> new VistaNovedades());
        btnUsuarios.addActionListener(e -> new VistaUsuarios());
        btnSalir.addActionListener(e -> System.exit(0));

        panel.add(btnEmpleados);
        panel.add(btnNovedades);
        panel.add(btnUsuarios);
        panel.add(btnSalir);

        add(panel);
        setVisible(true);
    }
}
