package ui;

import dao.UsuarioDAO;
import model.Usuario;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class VistaUsuarios extends JFrame {
    private UsuarioDAO dao;
    private JTable tabla;
    private DefaultTableModel modelo;

    public VistaUsuarios() {
        dao = new UsuarioDAO();
        setTitle("Gestión de Usuarios");
        setSize(500, 300);
        setLocationRelativeTo(null);

        modelo = new DefaultTableModel(new String[]{"ID", "Usuario", "Rol"}, 0);
        tabla = new JTable(modelo);
        JScrollPane scroll = new JScrollPane(tabla);

        JButton btnAgregar = new JButton("Agregar Usuario");
        btnAgregar.addActionListener(e -> agregarUsuario());

        JPanel panelBotones = new JPanel();
        panelBotones.add(btnAgregar);

        add(scroll, BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);

        cargarUsuarios();
        setVisible(true);
    }

    private void cargarUsuarios() {
        modelo.setRowCount(0);
        List<Usuario> lista = dao.listar();
        for (Usuario u : lista) {
            modelo.addRow(new Object[]{u.getId(), u.getUsername(), u.getRol()});
        }
    }

    private void agregarUsuario() {
        JTextField txtUser = new JTextField();
        JPasswordField txtPass = new JPasswordField();
        String[] roles = {"Admin", "Consulta"};
        JComboBox<String> cbRol = new JComboBox<>(roles);

        Object[] message = {
                "Usuario:", txtUser,
                "Contraseña:", txtPass,
                "Rol:", cbRol
        };

        int option = JOptionPane.showConfirmDialog(this, message, "Nuevo Usuario", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            dao.crearUsuario(new Usuario(null, txtUser.getText(), new String(txtPass.getPassword()), cbRol.getSelectedItem().toString()));
            cargarUsuarios();
        }
    }
}
