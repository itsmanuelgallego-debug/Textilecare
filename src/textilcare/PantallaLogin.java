/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package textilcare;



import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.geom.*;

/**
 * Login – réplica fiel del prototipo: - Borde exterior café oscuro - Panel
 * izquierdo blanco: logo circular rosa, campos con icono, combo rol, botón café
 * - Panel derecho: fondo degradado oscuro + texto "INICIA SESION"
 */
public class PantallaLogin extends JFrame {

    public PantallaLogin() {
        setTitle("Clínica de Ropa – Iniciar Sesión");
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
        contenedor.add(panelIzquierdo(), BorderLayout.WEST);
        contenedor.add(panelDerecho(), BorderLayout.CENTER);
        setContentPane(contenedor);
    }

    // ── Panel izquierdo blanco ────────────────────────────────────────────────
    private JPanel panelIzquierdo() {
        JPanel p = new JPanel(null);
        p.setBackground(Color.WHITE);
        p.setPreferredSize(new Dimension(300, 0));

        LogoCircular logo = new LogoCircular();
        logo.setBounds(75, 32, 150, 150);
        p.add(logo);

        // Campo usuario
        JPanel cUser = campoIcono("👤", "identificacion", false);
        cUser.setBounds(30, 215, 240, 46);
        p.add(cUser);

        // Campo contraseña
        JPanel cPass = campoIcono("🔒", "", true);
        cPass.setBounds(30, 274, 240, 46);
        p.add(cPass);

        // Combo rol
        JComboBox<String> cbo = new JComboBox<>(new String[]{"Vendedor", "Cliente"});
        cbo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        cbo.setBackground(Color.WHITE);
        cbo.setBounds(30, 334, 240, 34);
        p.add(cbo);

        // Botón Continuar
        JButton btn = new JButton("Continuar");
        btn.setFont(new Font("Georgia", Font.PLAIN, 16));
        btn.setBackground(new Color(180, 130, 80));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setBounds(30, 385, 240, 44);
        p.add(btn);

        return p;
    }

    private JPanel campoIcono(String icono, String placeholder, boolean password) {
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

        JLabel ico = new JLabel(icono, SwingConstants.CENTER);
        ico.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 17));
        ico.setBounds(8, 8, 30, 30);
        panel.add(ico);

        if (password) {
            JPasswordField pf = new JPasswordField("password");
            pf.setEchoChar('•');
            pf.setFont(new Font("Segoe UI", Font.PLAIN, 15));
            pf.setBorder(BorderFactory.createEmptyBorder());
            pf.setOpaque(false);
            pf.setBounds(42, 10, 190, 26);
            panel.add(pf);
        } else {
            JTextField tf = new JTextField(placeholder);
            tf.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            tf.setForeground(new Color(160, 160, 160));
            tf.setBorder(BorderFactory.createEmptyBorder());
            tf.setOpaque(false);
            tf.setBounds(42, 10, 190, 26);
            panel.add(tf);
        }
        return panel;
    }

    // ── Panel derecho fondo oscuro ────────────────────────────────────────────
    private JPanel panelDerecho() {
        JPanel p = new JPanel(null) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                // Degradado café oscuro simulando la foto
                g2.setPaint(new GradientPaint(
                        0, 0, new Color(115, 88, 62),
                        getWidth(), getHeight(), new Color(52, 34, 18)
                ));
                g2.fillRect(0, 0, getWidth(), getHeight());
                // Líneas de textura de tela
                g2.setColor(new Color(255, 255, 255, 12));
                for (int i = 0; i < getHeight(); i += 5) {
                    g2.drawLine(0, i, getWidth(), i + 10);
                }
                // Overlay oscuro
                g2.setColor(new Color(0, 0, 0, 50));
                g2.fillRect(0, 0, getWidth(), getHeight());
                g2.dispose();
            }
        };
        p.setLayout(null);

        JLabel lbl = new JLabel("INICIA SESION", SwingConstants.CENTER);
        lbl.setFont(new Font("Georgia", Font.BOLD, 52));
        lbl.setForeground(new Color(245, 232, 215));
        lbl.setBounds(0, 0, 584, 544);
        p.add(lbl);

        return p;
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
        }
        SwingUtilities.invokeLater(() -> new PantallaLogin().setVisible(true));
    }
}

// ── Logo circular rosa dibujado a mano ───────────────────────────────────────
class LogoCircular extends JPanel {

    public LogoCircular() {
        setOpaque(false);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        int cx = getWidth() / 2, cy = getHeight() / 2;
        int r = Math.min(getWidth(), getHeight()) / 2 - 5;

        // Borde dentado exterior
        Color rosa = new Color(232, 116, 138);
        g2.setColor(rosa);
        int picos = 22, rExt = r + 7, rInt = r + 1;
        int[] xs = new int[picos * 2], ys = new int[picos * 2];
        for (int i = 0; i < picos * 2; i++) {
            double a = Math.PI * i / picos - Math.PI / 2;
            int rr = (i % 2 == 0) ? rExt : rInt;
            xs[i] = (int) (cx + rr * Math.cos(a));
            ys[i] = (int) (cy + rr * Math.sin(a));
        }
        g2.fillPolygon(xs, ys, picos * 2);

        // Círculo rosa principal
        g2.setColor(rosa);
        g2.fillOval(cx - r, cy - r, r * 2, r * 2);

        // Línea punteada interior blanca
        g2.setColor(Color.WHITE);
        g2.setStroke(new BasicStroke(1.5f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND,
                0, new float[]{4f, 3.5f}, 0));
        int ri = r - 10;
        g2.drawOval(cx - ri, cy - ri, ri * 2, ri * 2);
        g2.setStroke(new BasicStroke(1f));

        // Ícono máquina de coser (texto)
        g2.setColor(Color.WHITE);
        g2.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 30));
        FontMetrics fm = g2.getFontMetrics();
        String s = "✂";
        g2.drawString(s, cx - fm.stringWidth(s) / 2, cy + fm.getAscent() / 2 - 4);

        // Texto en arco superior "REPARACIÓN Y"
        g2.setFont(new Font("Segoe UI", Font.BOLD, 10));
        textoArco(g2, "REPARACIÓN Y", cx, cy, r - 14, -148, 296, true);

        // Texto en arco inferior "VENTA DE ROPA"
        textoArco(g2, "VENTA DE ROPA", cx, cy, r - 14, 28, 124, false);

        g2.dispose();
    }

    private void textoArco(Graphics2D g2, String txt, int cx, int cy,
            int radio, double iniGrados, double totalGrados, boolean arriba) {
        char[] chars = txt.toCharArray();
        FontMetrics fm = g2.getFontMetrics();
        double paso = Math.toRadians(totalGrados) / Math.max(chars.length - 1, 1);
        double ang = Math.toRadians(iniGrados);
        for (char c : chars) {
            double x = cx + radio * Math.cos(ang);
            double y = cy + radio * Math.sin(ang);
            Graphics2D gt = (Graphics2D) g2.create();
            gt.translate(x, y);
            gt.rotate(arriba ? ang + Math.PI / 2 : ang - Math.PI / 2);
            int cw = fm.charWidth(c);
            gt.drawString(String.valueOf(c), -cw / 2, arriba ? 0 : fm.getAscent());
            gt.dispose();
            ang += paso;
        }
    }
}
