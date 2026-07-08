package textilecaree;

import textilecare.loginView.LoginView;
import textilecare.loginC.LoginC;
import javax.swing.*;

/**
 * INDEX - Punto de entrada de la aplicacion TextilCare.
 * Aqui arranca todo: se crea la vista de login,
 * se conecta con su controlador y se muestra en pantalla.
 */
public class Index {

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
        }

        SwingUtilities.invokeLater(() -> {
            // 1. Crear la vista de login
            LoginView vista = new LoginView();

            // 2. Crear el controlador y conectarlo con la vista
            new LoginC(vista);

            // 3. Mostrar la ventana
            vista.setVisible(true);
        });
    }
}