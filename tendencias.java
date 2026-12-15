package hidrotachira;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Tendencias extends JFrame {

    private JPanel panelTendencias;
    private JLabel lblTitulo;
    private JLabel IDten;
    private JTextField txtCodigoTendencia;
    private JLabel txtMesPasado;
    private JTextField textMesPasado;
    private JButton btnGuardarTendencia;
    private JTable tblTendencias;
    private JTextArea txtResumenTendencias;
    private JLabel lblMensaje;
    private JButton btnVolver;
    // agregar o limpiar filas en tblTendencias.
    private DefaultTableModel modeloTendencias;

    public Tendencias() {
        setContentPane(panelTendencias);
        setTitle("HIDROTÁCHIRA - Tendencias vs. Mes Pasado");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        modeloTendencias = new DefaultTableModel(
                new Object[]{"Código", "NTU Actual", "NTU Mes Pasado", "Variación", "Tendencia"}, 0
        );
        tblTendencias.setModel(modeloTendencias);

        actualizarTablaYResumen();
        pack();
        setLocationRelativeTo(null);

        btnGuardarTendencia.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                guardarDatoMesPasado();
            }
        });

        btnVolver.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new Menu().setVisible(true);
                dispose();
            }
        });
    }

    private void guardarDatoMesPasado() {
        String codigo = txtCodigoTendencia.getText().trim();
        String textoAnterior = textMesPasado.getText().trim();

        if (codigo.isEmpty() || textoAnterior.isEmpty()) {
            lblMensaje.setText("Falta el código o el NTU del mes pasado");
            return;
        }

        int indice = Menu.ubicarEmbalse(codigo);
        if (indice == -1) {
            lblMensaje.setText("Embalse no registrado");
            JOptionPane.showMessageDialog(
                    this,
                    "Embalse no registrado",
                    "Tendencias",
                    JOptionPane.PLAIN_MESSAGE
            );
            return;
        }

        int ntuAnterior;
        try {
            ntuAnterior = Integer.parseInt(textoAnterior);
        } catch (NumberFormatException ex) {
            lblMensaje.setText("El NTU del mes pasado debe ser un número entero");
            return;
        }

        if (ntuAnterior < 0) {
            lblMensaje.setText("El NTU del mes pasado debe ser 0 o mayor");
            return;
        }

        Menu.turbidezMesPasado[indice] = ntuAnterior;

        txtCodigoTendencia.setText("");
        textMesPasado.setText("");
        actualizarTablaYResumen();

        lblMensaje.setText("Guardado NTU mes pasado para " + Menu.codigos[indice]);
    }

    private void actualizarTablaYResumen() {
        modeloTendencias.setRowCount(0);

        int aumentaron = 0;
        int bajaron = 0;
        int iguales = 0;

        int mayorIncremento = 0;
        String codigoMayorIncremento = "Ninguno";

        for (int i = 0; i < Menu.cantidadRegistrados; i++) {
            int anterior = Menu.turbidezMesPasado[i];
            // Si vale menos de 0 (-1), significa que aún no se ingresó dato del mes pasado.
            if (anterior < 0) {
                continue;
            }

            int actual = Menu.turbidez[i];
            int diferencia = actual - anterior;
            String textoTendencia;

            if (diferencia > 0) {
                textoTendencia = "Aumentó";
                aumentaron++;
                if (diferencia > mayorIncremento) {
                    mayorIncremento = diferencia;
                    codigoMayorIncremento = Menu.codigos[i];
                }
            } else if (diferencia < 0) {
                textoTendencia = "Se redujo";
                bajaron++;
            } else {
                textoTendencia = "Se mantuvo igual";
                iguales++;
            }

            modeloTendencias.addRow(new Object[]{
                    Menu.codigos[i],
                    actual,
                    anterior,
                    diferencia,
                    textoTendencia
            });
        }

        String resumen = "=== REPORTE DE TENDENCIAS ===\n";
        resumen = resumen + "Cantidad donde aumentó: " + aumentaron + "\n";
        resumen = resumen + "Cantidad donde se redujo: " + bajaron + "\n";
        resumen = resumen + "Cantidad donde se mantuvo igual: " + iguales + "\n";
        resumen = resumen + "Mayor incremento absoluto positivo: "
                + codigoMayorIncremento + " (+" + mayorIncremento + " NTU)\n";

        txtResumenTendencias.setText(resumen);
    }
}
