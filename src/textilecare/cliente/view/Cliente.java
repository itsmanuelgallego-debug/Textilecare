package textilecare.cliente.view;

import Conexion.Conexion;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class Cliente extends JFrame {

    private JButton btnSalir;
    private List<JButton> botonesDetalle = new ArrayList<>();
    private List<Integer> idsPrendas = new ArrayList<>();

    private int idCliente;
    private JPanel panelFilas;

    public Cliente(int idCliente) {
        this.idCliente = idCliente;

        setTitle("Mis Prendas - TextilCare");
        setSize(700, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);
        getContentPane().setBackground(Color.WHITE);

        construirUI();
        cargarPrendas();
    }

    private void construirUI() {
        Color cafe = new Color(181, 137, 103);

        // ── Encabezado ──
        JLabel lblTitulo = new JLabel("Mis Prendas", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 24));
        lblTitulo.setForeground(cafe);
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(15, 0, 10, 0));
        add(lblTitulo, BorderLayout.NORTH);

        // ── Panel de filas (una fila por prenda) ──
        panelFilas = new JPanel();
        panelFilas.setLayout(new BoxLayout(panelFilas, BoxLayout.Y_AXIS));
        panelFilas.setBackground(Color.WHITE);

        JScrollPane scroll = new JScrollPane(panelFilas);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        add(scroll, BorderLayout.CENTER);

        // ── Botón salir ──
        btnSalir = new JButton("Salir");
        btnSalir.setBackground(cafe);
        btnSalir.setForeground(Color.WHITE);
        btnSalir.setFocusPainted(false);

        JPanel panelInferior = new JPanel();
        panelInferior.setBackground(Color.WHITE);
        panelInferior.add(btnSalir);
        add(panelInferior, BorderLayout.SOUTH);
    }

    /**
     * Carga las prendas del cliente desde la base de datos
     * y crea una fila con boton "Detalle" por cada una.
     */
    private void cargarPrendas() {
        try {
            Connection cn = Conexion.conectar();
            String sql = "SELECT id, tipo, descripcion, estado, fecha FROM prendas WHERE id_cliente = ?";
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setInt(1, idCliente);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                int idPrenda = rs.getInt("id");
                String tipo = rs.getString("tipo");
                String estado = rs.getString("estado");
                String fecha = rs.getString("fecha");

                agregarFila(idPrenda, tipo, estado, fecha);
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al cargar prendas: " + ex.getMessage());
        }
    }

    private void agregarFila(int idPrenda, String tipo, String estado, String fecha) {
        JPanel fila = new JPanel(new BorderLayout());
        fila.setBackground(Color.WHITE);
        fila.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
        fila.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));

        JLabel lblInfo = new JLabel(tipo + "  -  " + estado + "  -  " + fecha);
        lblInfo.setFont(new Font("Arial", Font.PLAIN, 14));

        JButton btnDetalle = new JButton("Detalle");
        btnDetalle.setBackground(new Color(181, 137, 103));
        btnDetalle.setForeground(Color.WHITE);
        btnDetalle.setFocusPainted(false);

        fila.add(lblInfo, BorderLayout.WEST);
        fila.add(btnDetalle, BorderLayout.EAST);

        panelFilas.add(fila);
        panelFilas.add(Box.createRigidArea(new Dimension(0, 5)));

        botonesDetalle.add(btnDetalle);
        idsPrendas.add(idPrenda);

        panelFilas.revalidate();
        panelFilas.repaint();
    }

    // ═══════════════════════════════════════════════════════════════════════
    //  GETTERS que usa el Controlador
    // ═══════════════════════════════════════════════════════════════════════

    public JButton getBtnSalir() {
        return btnSalir;
    }

    public int getCantidadFilas() {
        return botonesDetalle.size();
    }

    public JButton getBtnDetalle(int indice) {
        return botonesDetalle.get(indice);
    }

    public int getIdPrenda(int indice) {
        return idsPrendas.get(indice);
    }
}