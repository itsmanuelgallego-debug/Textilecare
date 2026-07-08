package textilecare.loginC;

import Conexion.Conexion;
import textilecare.loginView.LoginView;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class LoginC {

    private LoginView vista;

    public LoginC (LoginView  vista) {
        this.vista = vista;
        agregarListeners();
    }

    private void agregarListeners() {
        vista.getBtnContinuar().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                intentarLogin();
            }
        });
    }

    private void intentarLogin() {
        String documento  = vista.getDocumento();
        String contrasena = vista.getContrasena();
        String rol        = vista.getRol();

        if (documento.isEmpty() || contrasena.isEmpty()) {
            vista.mostrarMensaje("Completa todos los campos.");
            return;
        }

        String[] resultado = buscarUsuario(documento, contrasena, rol);

        if (resultado != null) {
            String nombre = resultado[0];
            String estado = resultado[1];

            if (estado.equals("Inactivo")) {
                vista.mostrarMensaje("Tu usuario esta inactivo.");
                return;
            }

            vista.limpiarMensaje();
            vista.dispose();
            abrirModulo(rol, nombre);

        } else {
            vista.mostrarMensaje("Documento, contraseña o rol incorrectos.");
        }
    }

    private String[] buscarUsuario(String documento, String contrasena, String rol) {
        try {
            Connection cn = Conexion.conectar();
            String sql = "SELECT nombre, estado FROM usuarios WHERE documento = ? AND contrasena = ? AND rol = ?";
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setString(1, documento);
            ps.setString(2, contrasena);
            ps.setString(3, rol);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new String[]{ rs.getString("nombre"), rs.getString("estado") };
            }

        } catch (Exception ex) {
            vista.mostrarMensaje("Error de conexion: " + ex.getMessage());
        }
        return null;
    }

    private void abrirModulo(String rol, String nombreUsuario) {
        switch (rol) {
            case "Administrador":
                JOptionPane.showMessageDialog(null, "Bienvenido " + nombreUsuario);
                break;
            case "Supervisor":
                JOptionPane.showMessageDialog(null, "Bienvenido " + nombreUsuario);
                break;
            case "Tecnico":
                JOptionPane.showMessageDialog(null, "Bienvenido " + nombreUsuario);
                break;
            case "Vendedor":
                JOptionPane.showMessageDialog(null, "Bienvenido " + nombreUsuario);
                break;
        }
    }
}