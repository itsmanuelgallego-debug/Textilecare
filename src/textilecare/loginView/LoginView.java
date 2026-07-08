package textilecare.loginView;



import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;

public class LoginView extends JFrame {

    private JTextField txtDocumento;
    private JPasswordField txtContrasena;
    private JComboBox<String> cboRol;
    private JButton btnContinuar;
    private JLabel lblMensaje;

    public LoginView() {
        setTitle("TextilCare – Iniciar Sesión");
        setSize(900, 560);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        construirUI();
    }

    private void construirUI() {
        JPanel contenedor = new JPanel(new BorderLayout());
        contenedor.setBackground(new Color(90, 58, 35));
        contenedor.setBorder(new EmptyBorder(8, 8, 8, 8));

        contenedor.add(crearPanelIzquierdo(), BorderLayout.WEST);
        contenedor.add(crearPanelDerecho(),   BorderLayout.CENTER);

        setContentPane(contenedor);
    }

    private JPanel crearPanelIzquierdo() {
        JPanel panel = new JPanel(null);
        panel.setBackground(Color.WHITE);
        panel.setPreferredSize(new Dimension(300, 0));

        LogoPanel logo = new LogoPanel();
        logo.setBounds(75, 32, 150, 150);
        panel.add(logo);

        // Campo documento
        JPanel panelDocumento = crearCampoConIcono("👤", "documento", false);
        panelDocumento.setBounds(30, 215, 240, 46);
        panel.add(panelDocumento);

        // Campo contraseña
        JPanel panelPass = crearCampoConIcono("🔒", "", true);
        panelPass.setBounds(30, 274, 240, 46);
        panel.add(panelPass);

        // Combo rol
        cboRol = new JComboBox<>(new String[]{"Administrador", "Supervisor", "Tecnico", "Vendedor"});
        cboRol.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        cboRol.setBackground(Color.WHITE);
        cboRol.setBounds(30, 334, 240, 34);
        panel.add(cboRol);

        // Botón continuar
        btnContinuar = new JButton("Continuar");
        btnContinuar.setFont(new Font("Georgia", Font.PLAIN, 16));
        btnContinuar.setBackground(new Color(180, 130, 80));
        btnContinuar.setForeground(Color.WHITE);
        btnContinuar.setFocusPainted(false);
        btnContinuar.setBorderPainted(false);
        btnContinuar.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnContinuar.setBounds(30, 385, 240, 44);
        panel.add(btnContinuar);

        // Mensaje de error
        lblMensaje = new JLabel(" ");
        lblMensaje.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        lblMensaje.setForeground(Color.RED);
        lblMensaje.setHorizontalAlignment(SwingConstants.CENTER);
        lblMensaje.setBounds(30, 435, 240, 20);
        panel.add(lblMensaje);

        return panel;
    }

    private JPanel crearCampoConIcono(String icono, String placeholder, boolean esPassword) {
        JPanel panel = new JPanel(null) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(Color.WHITE);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);
                g2.setColor(new Color(190, 190, 190));
                g2.setStroke(new BasicStroke(1.5f));
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 30, 30);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        panel.setOpaque(false);

        JLabel lblIcono = new JLabel(icono, SwingConstants.CENTER);
        lblIcono.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 17));
        lblIcono.setBounds(8, 8, 30, 30);
        panel.add(lblIcono);

        if (esPassword) {
            txtContrasena = new JPasswordField();
            txtContrasena.setEchoChar('•');
            txtContrasena.setFont(new Font("Segoe UI", Font.PLAIN, 15));
            txtContrasena.setBorder(BorderFactory.createEmptyBorder());
            txtContrasena.setOpaque(false);
            txtContrasena.setBounds(42, 10, 190, 26);
            panel.add(txtContrasena);
        } else {
            txtDocumento = new JTextField(placeholder);
            txtDocumento.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            txtDocumento.setForeground(new Color(160, 160, 160));
            txtDocumento.setBorder(BorderFactory.createEmptyBorder());
            txtDocumento.setOpaque(false);
            txtDocumento.setBounds(42, 10, 190, 26);
            panel.add(txtDocumento);
        }

        return panel;
    }

    private JPanel crearPanelDerecho() {
        JPanel panel = new JPanel(null) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setPaint(new GradientPaint(
                    0, 0,            new Color(115, 88, 62),
                    getWidth(), getHeight(), new Color(52, 34, 18)
                ));
                g2.fillRect(0, 0, getWidth(), getHeight());
                g2.setColor(new Color(255, 255, 255, 12));
                for (int i = 0; i < getHeight(); i += 5)
                    g2.drawLine(0, i, getWidth(), i + 10);
                g2.setColor(new Color(0, 0, 0, 50));
                g2.fillRect(0, 0, getWidth(), getHeight());
                g2.dispose();
            }
        };

        JLabel lblTexto = new JLabel("INICIA SESION", SwingConstants.CENTER);
        lblTexto.setFont(new Font("Georgia", Font.BOLD, 52));
        lblTexto.setForeground(new Color(245, 232, 215));
        lblTexto.setBounds(0, 0, 584, 544);
        panel.add(lblTexto);

        return panel;
    }

    // ── GETTERS ──
    public String getDocumento() {
        return txtDocumento.getText().trim();
    }

    public String getContrasena() {
        return new String(txtContrasena.getPassword());
    }

    public String getRol() {
        return cboRol.getSelectedItem().toString();
    }

    public void mostrarMensaje(String mensaje) {
        lblMensaje.setText(mensaje);
    }

    public void limpiarMensaje() {
        lblMensaje.setText(" ");
    }

    public JButton getBtnContinuar() {
        return btnContinuar;
    }
}

class LogoPanel extends JPanel {

    public LogoPanel() {
        setOpaque(false);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,      RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        int cx = getWidth() / 2;
        int cy = getHeight() / 2;
        int r  = Math.min(getWidth(), getHeight()) / 2 - 5;
        Color rosa = new Color(232, 116, 138);

        int picos = 22, rExt = r + 7, rInt = r + 1;
        int[] xs = new int[picos * 2];
        int[] ys = new int[picos * 2];
        for (int i = 0; i < picos * 2; i++) {
            double a  = Math.PI * i / picos - Math.PI / 2;
            int    rr = (i % 2 == 0) ? rExt : rInt;
            xs[i] = (int)(cx + rr * Math.cos(a));
            ys[i] = (int)(cy + rr * Math.sin(a));
        }
        g2.setColor(rosa);
        g2.fillPolygon(xs, ys, picos * 2);

        g2.fillOval(cx - r, cy - r, r * 2, r * 2);

        g2.setColor(Color.WHITE);
        g2.setStroke(new BasicStroke(1.5f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND,
            0, new float[]{4f, 3.5f}, 0));
        int ri = r - 10;
        g2.drawOval(cx - ri, cy - ri, ri * 2, ri * 2);
        g2.setStroke(new BasicStroke(1f));

        g2.setColor(Color.WHITE);
        g2.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 30));
        FontMetrics fm = g2.getFontMetrics();
        String s = "✂";
        g2.drawString(s, cx - fm.stringWidth(s) / 2, cy + fm.getAscent() / 2 - 4);

        g2.setFont(new Font("Segoe UI", Font.BOLD, 10));
        dibujarTextoEnArco(g2, "REPARACIÓN Y",  cx, cy, r - 14, -148, 296, true);
        dibujarTextoEnArco(g2, "VENTA DE ROPA", cx, cy, r - 14,   28, 124, false);

        g2.dispose();
    }

    private void dibujarTextoEnArco(Graphics2D g2, String texto, int cx, int cy,
                                     int radio, double iniGrados, double totalGrados, boolean arriba) {
        char[]     chars = texto.toCharArray();
        FontMetrics fm   = g2.getFontMetrics();
        double paso = Math.toRadians(totalGrados) / Math.max(chars.length - 1, 1);
        double ang  = Math.toRadians(iniGrados);

        for (char c : chars) {
            double x = cx + radio * Math.cos(ang);
            double y = cy + radio * Math.sin(ang);
            Graphics2D gt = (Graphics2D) g2.create();
            gt.translate(x, y);
            gt.rotate(arriba ? ang + Math.PI / 2 : ang - Math.PI / 2);
            gt.drawString(String.valueOf(c), -fm.charWidth(c) / 2,
                          arriba ? 0 : fm.getAscent());
            gt.dispose();
            ang += paso;
        }
    }
}