package hidrotachira;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Login extends JFrame {
    private JPanel panelLogin;
    private JTextField txtUsuario;
    private JPasswordField txtPass;
    private JButton btnIngresar;
    private JLabel logo;

    private String[] usuarios = {"admin", "empleado"};
    private String[] claves = {"1234", "1234"};
    private String[] roles = {"admin", "empleado"};

    public Login() {
        setContentPane(panelLogin);
        setTitle("HIDROTÁCHIRA - Inicio de Sesión");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();
        setLocationRelativeTo(null);

        btnIngresar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                validarIngreso();
            }
        });
    }

    private void validarIngreso() {
        String usuarioIngresado = txtUsuario.getText().trim();
        String claveIngresada = new String(txtPass.getPassword()).trim();

        int encontrado = -1;
        for (int i = 0; i < usuarios.length; i++) {
            if (usuarios[i].equalsIgnoreCase(usuarioIngresado) && claves[i].equals(claveIngresada)) {
                encontrado = i;
                break;
            }
        }

        if (encontrado == -1) {
            JOptionPane.showMessageDialog(
                    this,
                    "Usuario o contraseña incorrecta",
                    "Error",
                    JOptionPane.PLAIN_MESSAGE
            );
            txtPass.setText("");
        } else {
            String rol = roles[encontrado];

            switch (rol) {
                case "admin":
                    JOptionPane.showMessageDialog(
                            this,
                            "Bienvenido administrador",
                            "Acceso",
                            JOptionPane.PLAIN_MESSAGE
                    );
                    break;
                case "empleado":
                    JOptionPane.showMessageDialog(
                            this,
                            "Bienvenido empleado",
                            "Acceso",
                            JOptionPane.PLAIN_MESSAGE
                    );
                    break;
                default:
                    JOptionPane.showMessageDialog(
                            this,
                            "Bienvenido",
                            "Acceso",
                            JOptionPane.PLAIN_MESSAGE
                    );
                    break;
            }

            new Menu().setVisible(true);
            dispose();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new Login().setVisible(true);
            }
        });
    }
}
