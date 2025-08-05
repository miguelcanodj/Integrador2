package ui;

import dao.UsuarioDAO;
import model.Usuario;

import javax.swing.*;
import java.awt.*;

public class Login extends JFrame {
    private JTextField txtUser;
    private JPasswordField txtPass;
    private UsuarioDAO dao;

    // ✅ Variable estática para almacenar el usuario logueado
    public static Usuario usuarioLogueado;

    public Login() {
        dao = new UsuarioDAO();
        setTitle("Login");
        setSize(300, 150);
        setLayout(new GridLayout(3, 2));
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        add(new JLabel("Usuario:"));
        txtUser = new JTextField();
        add(txtUser);

        add(new JLabel("Contraseña:"));
        txtPass = new JPasswordField();
        add(txtPass);

        JButton btnLogin = new JButton("Ingresar");
        btnLogin.addActionListener(e -> autenticar());
        add(btnLogin);

        setVisible(true);
    }

    private void autenticar() {
        String username = txtUser.getText();
        String password = new String(txtPass.getPassword());

        usuarioLogueado = dao.login(username, password);

        if (usuarioLogueado != null) {
            JOptionPane.showMessageDialog(this, "Bienvenido " + usuarioLogueado.getUsername());
            dispose(); // cerrar ventana login
            new MainMenu(); // abrir menú
        } else {
            JOptionPane.showMessageDialog(this, "Credenciales incorrectas");
        }
    }
}
