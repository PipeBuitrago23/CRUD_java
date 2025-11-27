import javax.swing.*;
import java.util.ArrayList;

public class FormProveedor extends JFrame {
    JTextField txtNit, txtNombre, txtTelefono, txtDireccion;
    JButton btnInsert, btnUpdate, btnDelete, btnList;

    ProveedorDAO dao = new ProveedorDAO();

    public FormProveedor() {
        setLayout(null);
        setTitle("CRUD Proveedor");
        setSize(400, 350);

        JLabel lblNit = new JLabel("NIT:");
        JLabel lblNom = new JLabel("Nombre:");
        JLabel lblTel = new JLabel("Telefono:");
        JLabel lblDir = new JLabel("Direccion:");

        txtNit = new JTextField();
        txtNombre = new JTextField();
        txtTelefono = new JTextField();
        txtDireccion = new JTextField();

        btnInsert = new JButton("Insertar");
        btnUpdate = new JButton("Actualizar");
        btnDelete = new JButton("Eliminar");
        btnList = new JButton("Listar");

        lblNit.setBounds(30, 30, 100, 25);
        txtNit.setBounds(120, 30, 200, 25);

        lblNom.setBounds(30, 70, 100, 25);
        txtNombre.setBounds(120, 70, 200, 25);

        lblTel.setBounds(30, 110, 100, 25);
        txtTelefono.setBounds(120, 110, 200, 25);

        lblDir.setBounds(30, 150, 100, 25);
        txtDireccion.setBounds(120, 150, 200, 25);

        btnInsert.setBounds(30, 200, 100, 30);
        btnUpdate.setBounds(140, 200, 100, 30);
        btnDelete.setBounds(250, 200, 100, 30);
        btnList.setBounds(140, 240, 100, 30);

        add(lblNit);
        add(txtNit);
        add(lblNom);
        add(txtNombre);
        add(lblTel);
        add(txtTelefono);
        add(lblDir);
        add(txtDireccion);

        add(btnInsert);
        add(btnUpdate);
        add(btnDelete);
        add(btnList);

        btnInsert.addActionListener(e -> insertar());
        btnUpdate.addActionListener(e -> actualizar());
        btnDelete.addActionListener(e -> eliminar());
        btnList.addActionListener(e -> listar());
    }

    private void insertar() {
        Proveedor p = new Proveedor(
                txtNit.getText(),
                txtNombre.getText(),
                txtTelefono.getText(),
                txtDireccion.getText());

        if (dao.insertar(p))
            JOptionPane.showMessageDialog(this, "Insertado correctamente");
    }

    private void actualizar() {
        Proveedor p = new Proveedor(
                txtNit.getText(),
                txtNombre.getText(),
                txtTelefono.getText(),
                txtDireccion.getText());

        if (dao.actualizar(p))
            JOptionPane.showMessageDialog(this, "Actualizado correctamente");
    }

    private void eliminar() {
        if (dao.eliminar(txtNit.getText()))
            JOptionPane.showMessageDialog(this, "Eliminado correctamente");
    }

    private void listar() {
        ArrayList<Proveedor> lista = dao.listar();
        StringBuilder sb = new StringBuilder("Lista de proveedores:\n\n");
        for (Proveedor p : lista) {
            sb.append(p.getNit()).append(" - ")
                    .append(p.getNombre()).append("\n");
        }
        JOptionPane.showMessageDialog(this, sb.toString());
    }
}
