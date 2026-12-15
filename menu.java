package hidrotachira;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Menu extends JFrame {

    public static String[] codigos = new String[50];
    public static int[] turbidez = new int[50];
    public static String[] clasificacion = new String[50];
    public static int[] turbidezMesPasado = new int[50];

    public static int cantidadRegistrados = 0;

    private static boolean inicio = false;

    private JPanel panelMenu;
    private JButton btnBusqRango;
    private JButton btnTendencias;
    private JButton btnReporte;
    private JButton btnRegistro;
    private JButton btnSalir;
    private JLabel Titulo;
    private JLabel logo2;

    public Menu() {
        iniciarDatos();

        setContentPane(panelMenu);
        setTitle("HIDROTÁCHIRA - Menú Principal");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();
        setLocationRelativeTo(null);

        btnRegistro.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                abrirVentanas(1);
            }
        });

        btnReporte.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                abrirVentanas(2);
            }
        });

        btnBusqRango.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                abrirVentanas(3);
            }
        });

        btnTendencias.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                abrirVentanas(4);
            }
        });

        btnSalir.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                abrirVentanas(5);
            }
        });
    }

    private static void iniciarDatos() {
        if (inicio) {
            return;
        }
        for (int i = 0; i < 50; i++) {
            turbidezMesPasado[i] = -1;
        }
        cantidadRegistrados = 0;
        inicio = true;
    }

    public static String clasificarTurbidez(int ntu) {
        if (ntu >= 0 && ntu <= 5) {
            return "Excelente";
        } else if (ntu >= 6 && ntu <= 15) {
            return "Aceptable";
        } else if (ntu >= 16 && ntu <= 30) {
            return "Regular";
        } else if (ntu >= 31 && ntu <= 50) {
            return "Alta";
        } else {
            return "Critica";
        }
    }

    public static String obtenerAlerta(int ntu) {
        if (ntu >= 0 && ntu <= 5) {
            return "Azul";
        } else if (ntu >= 6 && ntu <= 15) {
            return "Verde";
        } else if (ntu >= 16 && ntu <= 30) {
            return "Amarilla";
        } else if (ntu >= 31 && ntu <= 50) {
            return "Naranja";
        } else {
            return "Roja";
        }
    }

    public static int ubicarEmbalse(String codigoBuscado) {
        if (codigoBuscado == null) {
            return -1;
        }
        String buscado = codigoBuscado.trim();
        for (int i = 0; i < cantidadRegistrados; i++) {
            if (codigos[i].equalsIgnoreCase(buscado)) {
                return i;
            }
        }
        return -1;
    }

    private void abrirVentanas(int opcion) {
        switch (opcion) {
            case 1:
                new Registro().setVisible(true);
                dispose();
                break;
            case 2:
                new Reporte().setVisible(true);
                dispose();
                break;
            case 3:
                new Consulta().setVisible(true);
                dispose();
                break;
            case 4:
                new Tendencias().setVisible(true);
                dispose();
                break;
            case 5:
                System.exit(0);
                break;
            default:
                JOptionPane.showMessageDialog(
                        this,
                        "Opción no válida",
                        "Aviso",
                        JOptionPane.PLAIN_MESSAGE
                );
                break;
        }
    }
}
