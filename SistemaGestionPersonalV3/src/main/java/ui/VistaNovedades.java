package ui;

import dao.EmpleadoDAO;
import dao.NovedadDAO;
import model.Empleado;
import model.Novedad;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.util.List;

import static ui.Login.usuarioLogueado;

public class VistaNovedades extends JFrame {
    private NovedadDAO dao;
    private EmpleadoDAO empleadoDAO;
    private JTable tabla;
    private DefaultTableModel modelo;
    private JComboBox<String> comboEmpleados;
    private List<Empleado> empleados;

    public VistaNovedades() {
        dao = new NovedadDAO();
        empleadoDAO = new EmpleadoDAO();

        setTitle("Gestión de Novedades");
        setSize(800, 400);
        setLocationRelativeTo(null);

        empleados = empleadoDAO.listarEmpleados();
        comboEmpleados = new JComboBox<>();
        for (Empleado e : empleados) {
            comboEmpleados.addItem(e.getNombre() + " - " + e.getId());
        }

        modelo = new DefaultTableModel(new String[]{"ID", "Tipo", "Fecha Inicio", "Fecha Fin", "Observación"}, 0);
        tabla = new JTable(modelo);
        JScrollPane scroll = new JScrollPane(tabla);

        JButton btnCargar = new JButton("Cargar");
        JButton btnAgregar = new JButton("Agregar");
        JButton btnEditar = new JButton("Editar");
        JButton btnEliminar = new JButton("Eliminar");

        btnCargar.addActionListener(e -> cargarNovedades());
        btnAgregar.addActionListener(e -> agregarNovedad());
        btnEditar.addActionListener(e -> editarNovedad());
        btnEliminar.addActionListener(e -> eliminarNovedad());


        JPanel panelTop = new JPanel();
        panelTop.add(new JLabel("Empleado:"));
        panelTop.add(comboEmpleados);
        panelTop.add(btnCargar);

        JPanel panelBtns = new JPanel();
        panelBtns.add(btnAgregar);
        panelBtns.add(btnEditar);
        panelBtns.add(btnEliminar);

        add(panelTop, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
        add(panelBtns, BorderLayout.SOUTH);

        setVisible(true);
    }

    private String getEmpleadoIdSeleccionado() {
        int index = comboEmpleados.getSelectedIndex();
        if (index >= 0) return empleados.get(index).getId();
        return null;
    }

    private void cargarNovedades() {
        modelo.setRowCount(0);
        String empleadoId = getEmpleadoIdSeleccionado();
        List<Novedad> lista = dao.listarNovedadesPorEmpleado(empleadoId);
        for (Novedad n : lista) {
            modelo.addRow(new Object[]{n.getId(), n.getTipo(), n.getFechaInicio(), n.getFechaFin(), n.getObservacion()});
        }
    }

    private void agregarNovedad() {
        JTextField tipo = new JTextField();
        JTextField inicio = new JTextField("2024-01-01");
        JTextField fin = new JTextField("2024-01-02");
        JTextField obs = new JTextField();
        Object[] campos = {"Tipo:", tipo, "Fecha Inicio:", inicio, "Fecha Fin:", fin, "Observación:", obs};
        int opcion = JOptionPane.showConfirmDialog(this, campos, "Agregar Novedad", JOptionPane.OK_CANCEL_OPTION);
        if (opcion == JOptionPane.OK_OPTION) {
            dao.crearNovedad(new Novedad(null, getEmpleadoIdSeleccionado(), tipo.getText(), LocalDate.parse(inicio.getText()), LocalDate.parse(fin.getText()), obs.getText()));
            cargarNovedades();
        }
    }

    private void editarNovedad() {
        int fila = tabla.getSelectedRow();
        if (fila == -1) return;
        String id = tabla.getValueAt(fila, 0).toString();
        JTextField tipo = new JTextField(tabla.getValueAt(fila, 1).toString());
        JTextField inicio = new JTextField(tabla.getValueAt(fila, 2).toString());
        JTextField fin = new JTextField(tabla.getValueAt(fila, 3).toString());
        JTextField obs = new JTextField(tabla.getValueAt(fila, 4).toString());
        Object[] campos = {"Tipo:", tipo, "Fecha Inicio:", inicio, "Fecha Fin:", fin, "Observación:", obs};
        int opcion = JOptionPane.showConfirmDialog(this, campos, "Editar Novedad", JOptionPane.OK_CANCEL_OPTION);
        if (opcion == JOptionPane.OK_OPTION) {
            dao.editarNovedad(new Novedad(id, getEmpleadoIdSeleccionado(), tipo.getText(), LocalDate.parse(inicio.getText()), LocalDate.parse(fin.getText()), obs.getText()));
            cargarNovedades();
        }
    }

    private void eliminarNovedad() {
        int fila = tabla.getSelectedRow();
        if (fila == -1) return;
        String id = tabla.getValueAt(fila, 0).toString();
        dao.eliminarNovedad(id);
        cargarNovedades();
    }
}
