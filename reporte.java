package hidrotachira;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Reporte extends JFrame {

    private JPanel panelReportes;
    private JLabel lblTitulo;
    private JTextArea txtReporte;
    private JLabel lblMensaje;
    private JButton btnVolver;

    public Reporte() {
        setContentPane(panelReportes);
        setTitle("HIDROTÁCHIRA - Reportes y Estadísticas");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        armarReporte();
        pack();
        setLocationRelativeTo(null);

        btnVolver.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new Menu().setVisible(true);
                dispose();
            }
        });
    }

    private void armarReporte() {
        int total = Menu.cantidadRegistrados;

        if (total == 0) {
            txtReporte.setText("Todavía no hay embalses registrados.");
            lblMensaje.setText("0 embalses");
            return;
        }

        int suma = 0;
        int mayor = Menu.turbidez[0];
        int menor = Menu.turbidez[0];
        String codMayor = Menu.codigos[0];
        String codMenor = Menu.codigos[0];

        int azul = 0;
        int verde = 0;
        int amarilla = 0;
        int naranja = 0;
        int roja = 0;

        for (int i = 0; i < total; i++) {
            int ntu = Menu.turbidez[i];
            suma = suma + ntu;

            if (ntu > mayor) {
                mayor = ntu;
                codMayor = Menu.codigos[i];
            }

            if (ntu < menor) {
                menor = ntu;
                codMenor = Menu.codigos[i];
            }

            String alerta = Menu.obtenerAlerta(ntu);
            switch (alerta) {
                case "Azul":
                    azul++;
                    break;
                case "Verde":
                    verde++;
                    break;
                case "Amarilla":
                    amarilla++;
                    break;
                case "Naranja":
                    naranja++;
                    break;
                case "Roja":
                    roja++;
                    break;
                default:
                    break;
            }
        }

        double promedio = (double) suma / total;
        int criticos = naranja + roja;

        double porcAzul = (azul * 100.0) / total;
        double porcVerde = (verde * 100.0) / total;
        double porcAmarilla = (amarilla * 100.0) / total;
        double porcNaranja = (naranja * 100.0) / total;
        double porcRoja = (roja * 100.0) / total;

        String salida = "=== EMBALSES REGISTRADOS ===\n";
        for (int i = 0; i < total; i++) {
            salida = salida + "- Código: " + Menu.codigos[i]
                    + " | NTU: " + Menu.turbidez[i]
                    + " | Clasificación: " + Menu.clasificacion[i]
                    + " | Alerta: " + Menu.obtenerAlerta(Menu.turbidez[i]) + "\n";
        }

        salida = salida + "\n=== RESUMEN ESTADÍSTICO ===\n";
        salida = salida + "Promedio general NTU: " + String.format("%.2f", promedio) + "\n";
        salida = salida + "Mayor turbidez: " + codMayor + " (" + mayor + " NTU)\n";
        salida = salida + "Menor turbidez: " + codMenor + " (" + menor + " NTU)\n";
        salida = salida + "Alerta Azul: " + azul + " (" + String.format("%.1f", porcAzul) + "%)\n";
        salida = salida + "Alerta Verde: " + verde + " (" + String.format("%.1f", porcVerde) + "%)\n";
        salida = salida + "Alerta Amarilla: " + amarilla + " (" + String.format("%.1f", porcAmarilla) + "%)\n";
        salida = salida + "Alerta Naranja: " + naranja + " (" + String.format("%.1f", porcNaranja) + "%)\n";
        salida = salida + "Alerta Roja: " + roja + " (" + String.format("%.1f", porcRoja) + "%)\n";
        salida = salida + "Total en estado crítico (Naranja o Roja): " + criticos + "\n";

        txtReporte.setText(salida);
        lblMensaje.setText("Total analizado: " + total);
    }
}
