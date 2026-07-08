package textilecare.administradorC;

import textilecare.administrador.view.RegistrarUsuarioView;
import javax.swing.*;

public class RegistroUsuarioC {

    private RegistrarUsuarioView vista;
    private AdministradorC       adminControlador;
    private String               rol;

    public RegistroUsuarioC(RegistrarUsuarioView vista, AdministradorC adminControlador, String rol) {
        this.vista            = vista;
        this.adminControlador = adminControlador;
        this.rol              = rol;
        inicializarEventos();
    }

    private void inicializarEventos() {
        vista.getBtnGuardar().addActionListener(e  -> guardar());
        vista.getBtnCancelar().addActionListener(e -> vista.dispose());
    }

    private void guardar() {
        String nombre   = vista.getTxtNombre().getText().trim();
        String correo   = vista.getTxtCorreo().getText().trim();
        String telefono = vista.getTxtTelefono().getText().trim();
        String extra    = vista.getTxtExtra().getText().trim();

        if (nombre.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "El nombre es obligatorio.", "Campo vacío", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (correo.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "El correo es obligatorio.", "Campo vacío", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (!correo.contains("@") || !correo.contains(".")) {
            JOptionPane.showMessageDialog(vista, "El correo no tiene un formato válido.", "Correo inválido", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (!telefono.isEmpty() && telefono.length() < 7) {
            JOptionPane.showMessageDialog(vista, "El teléfono debe tener al menos 7 dígitos.", "Teléfono inválido", JOptionPane.WARNING_MESSAGE);
            return;
        }

        adminControlador.guardarUsuario(nombre, correo, telefono, extra, rol);
        JOptionPane.showMessageDialog(vista, rol + " registrado correctamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
        vista.limpiarFormulario();
        vista.dispose();
    }
}