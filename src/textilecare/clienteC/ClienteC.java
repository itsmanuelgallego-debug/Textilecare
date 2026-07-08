package textilecare.clienteC;

import Conexion.Conexion;
import textilecare.cliente.view.Cliente;
import javax.swing.JOptionPane;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ClienteC {

    private Cliente vista;

    public ClienteC(Cliente vista) {
        this.vista = vista;
        agregarListeners();
    }

    // ── LISTENERS ─────────────────────────────────────────────────────────────
    private void agregarListeners() {
        vista.getBtnSalir().addActionListener(e -> {
            vista.dispose();
        });

        for (int i = 0; i < vista.getCantidadFilas(); i++) {
            int indice = i;
            vista.getBtnDetalle(indice).addActionListener(e -> {
                verDetalle(indice);
            });
        }
    }

    // ── LÓGICA ────────────────────────────────────────────────────────────────
    private void verDetalle(int indice) {
        int idPrenda = vista.getIdPrenda(indice);

        try {
            Connection cn = Conexion.conectar();
            String sql = "SELECT tipo, descripcion, estado, fecha_inicio, fecha_fin FROM prendas WHERE id = ?";
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setInt(1, idPrenda);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                String mensaje = "Tipo: " + rs.getString("tipo") + "\n"
                        + "Descripcion: " + rs.getString("descripcion") + "\n"
                        + "Estado: " + rs.getString("estado") + "\n"
                        + "Fecha inicio: " + rs.getString("fecha_inicio") + "\n"
                        + "Fecha fin: " + rs.getString("fecha_fin");

                JOptionPane.showMessageDialog(
                        vista, mensaje, "Detalle de prenda", JOptionPane.INFORMATION_MESSAGE
                );
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(vista, "Error al obtener detalle: " + ex.getMessage());
        }
    }
}