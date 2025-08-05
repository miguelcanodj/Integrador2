package ui;

import dao.EmpleadoDAO;
import model.Empleado;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.util.List;

import static ui.Login.usuarioLogueado;

public class VistaEmpleados extends JFrame {
    private EmpleadoDAO dao;
    private JTable tabla;
    private DefaultTableModel modelo;

    public VistaEmpleados() {
        dao = new EmpleadoDAO();
        setTitle("Gestión de Empleados");
        setSize(700, 400);
        setLocationRelativeTo(null);

        modelo = new DefaultTableModel(new String[]{"ID", "Nombre", "Cédula", "Cargo", "Salario", "Fecha Ingreso", "Activo"}, 0);
        tabla = new JTable(modelo);
        JScrollPane scroll = new JScrollPane(tabla);

        JButton btnCargar = new JButton("Cargar");
        JButton btnAgregar = new JButton("Agregar");
        JButton btnEditar = new JButton("Editar");
        JButton btnActivar = new JButton("Activar");
        JButton btnInactivar = new JButton("Inactivar");

        btnCargar.addActionListener(e -> cargarEmpleados());
        btnAgregar.addActionListener(e -> agregarEmpleado());
        btnEditar.addActionListener(e -> editarEmpleado());
        btnActivar.addActionListener(e -> cambiarEstado(true));
        btnInactivar.addActionListener(e -> cambiarEstado(false));



        JPanel panelBtns = new JPanel();
        panelBtns.add(btnCargar);
        panelBtns.add(btnAgregar);
        panelBtns.add(btnEditar);
        panelBtns.add(btnActivar);
        panelBtns.add(btnInactivar);

        add(scroll, BorderLayout.CENTER);
        add(panelBtns, BorderLayout.SOUTH);
        setVisible(true);
    }

    private void cargarEmpleados() {
        modelo.setRowCount(0);
        List<Empleado> lista = dao.listarEmpleados();
        for (Empleado e : lista) {
            modelo.addRow(new Object[]{e.getId(), e.getNombre(), e.getCedula(), e.getCargo(), e.getSalario(), e.getFechaIngreso(), e.isActivo()});
        }
    }

    private void agregarEmpleado() {
        JTextField nombre = new JTextField();
        JTextField cedula = new JTextField();
        JTextField cargo = new JTextField();
        JTextField salario = new JTextField();
        JTextField fecha = new JTextField("2024-01-01");
        Object[] campos = {"Nombre:", nombre, "Cédula:", cedula, "Cargo:", cargo, "Salario:", salario, "Fecha Ingreso:", fecha};
        int opcion = JOptionPane.showConfirmDialog(this, campos, "Agregar empleado", JOptionPane.OK_CANCEL_OPTION);
        if (opcion == JOptionPane.OK_OPTION) {
            dao.crearEmpleado(new Empleado(null, nombre.getText(), cedula.getText(), cargo.getText(), Double.parseDouble(salario.getText()), LocalDate.parse(fecha.getText()), true));
            cargarEmpleados();
        }
    }

    private void editarEmpleado() {
        int fila = tabla.getSelectedRow();
        if (fila == -1) return;
        String id = tabla.getValueAt(fila, 0).toString();
        JTextField nombre = new JTextField(tabla.getValueAt(fila, 1).toString());
        JTextField cedula = new JTextField(tabla.getValueAt(fila, 2).toString());
        JTextField cargo = new JTextField(tabla.getValueAt(fila, 3).toString());
        JTextField salario = new JTextField(tabla.getValueAt(fila, 4).toString());
        JTextField fecha = new JTextField(tabla.getValueAt(fila, 5).toString());
        JCheckBox activo = new JCheckBox("Activo", (boolean) tabla.getValueAt(fila, 6));
        Object[] campos = {"Nombre:", nombre, "Cédula:", cedula, "Cargo:", cargo, "Salario:", salario, "Fecha Ingreso:", fecha, "Activo:", activo};
        int opcion = JOptionPane.showConfirmDialog(this, campos, "Editar empleado", JOptionPane.OK_CANCEL_OPTION);
        if (opcion == JOptionPane.OK_OPTION) {
            dao.editarEmpleado(new Empleado(id, nombre.getText(), cedula.getText(), cargo.getText(), Double.parseDouble(salario.getText()), LocalDate.parse(fecha.getText()), activo.isSelected()));
            cargarEmpleados();
        }
    }

    private void cambiarEstado(boolean estado) {
        int fila = tabla.getSelectedRow();
        if (fila == -1) return;
        String id = tabla.getValueAt(fila, 0).toString();
        dao.actualizarEstado(id, estado);
        cargarEmpleados();
    }
}
