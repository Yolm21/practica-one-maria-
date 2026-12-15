package hidrotachira;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Consulta extends JFrame {

    private JPanel panelConsulta;
    private JLabel lblTitulo;
    private JLabel IDcon;
    private JTextField txtFiltroId;
    private JButton btnBuscar;
    private JButton btnVerTodos;
    private JLabel NtuMin;
    private JTextField txtNtuMin;
    private JLabel NtuMax;
    private JTextField txtNtuMax;
    private JButton btnFiltrarRango;
    private JTable tblConsulta;
    private JLabel lblMensaje;
    private JButton btnVolver;

    private DefaultTableModel modeloConsulta;

    public Consulta() {
        setContentPane(panelConsulta);
        setTitle("HIDROTÁCHIRA - Consulta y Rango de Turbidez");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        modeloConsulta = new DefaultTableModel(
                new Object[]{"Código", "NTU", "Clasificación", "Alerta"}, 0
        );
        tblConsulta.setModel(modeloConsulta);

        mostrarTodos();
        pack();
        setLocationRelativeTo(null);

        btnBuscar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ejecutarConsulta(1);
            }
        });

        btnFiltrarRango.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ejecutarConsulta(2);
            }
        });

        btnVerTodos.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ejecutarConsulta(3);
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

    private void ejecutarConsulta(int opcion) {
        switch (opcion) {
            case 1:
                buscarPorCodigo();
                break;
            case 2:
                filtrarPorRango();
                break;
            case 3:
                mostrarTodos();
                break;
            default:
                break;
        }
    }

    // Busca el código del embalse
    private void buscarPorCodigo() {
        String codigoBuscado = txtFiltroId.getText().trim();
        modeloConsulta.setRowCount(0);

        if (codigoBuscado.isEmpty()) {
            lblMensaje.setText("Escribe un código para buscar");
            return;
        }

        int posicion = Menu.ubicarEmbalse(codigoBuscado);

        if (posicion == -1) {
            lblMensaje.setText("Embalse no registrado");
            JOptionPane.showMessageDialog(
                    this,
                    "Embalse no registrado",
                    "Consulta",
                    JOptionPane.PLAIN_MESSAGE
            );
            return;
        }

        int ntu = Menu.turbidez[posicion];
        String alerta = Menu.obtenerAlerta(ntu);
        modeloConsulta.addRow(new Object[]{
                Menu.codigos[posicion],
                ntu,
                Menu.clasificacion[posicion],
                alerta
        });

        lblMensaje.setText("Encontrado: " + Menu.codigos[posicion]
                + " | NTU: " + ntu
                + " | Clasificación: " + Menu.clasificacion[posicion]
                + " | Alerta: " + alerta);
    }

    // Filtra los embalses
    private void filtrarPorRango() {
        String textoMin = txtNtuMin.getText().trim();
        String textoMax = txtNtuMax.getText().trim();

        if (textoMin.isEmpty() || textoMax.isEmpty()) {
            lblMensaje.setText("Falta el NTU mínimo o el NTU máximo");
            return;
        }

        int minimo;
        int maximo;
        try {
            minimo = Integer.parseInt(textoMin);
            maximo = Integer.parseInt(textoMax);
        } catch (NumberFormatException ex) {
            lblMensaje.setText("El mínimo y el máximo deben ser números enteros");
            return;
        }

        if (minimo > maximo) {
            lblMensaje.setText("El mínimo no puede ser mayor que el máximo");
            return;
        }

        modeloConsulta.setRowCount(0);
        int coincidencias = 0;

        for (int i = 0; i < Menu.cantidadRegistrados; i++) {
            int ntuActual = Menu.turbidez[i];
            if (ntuActual >= minimo && ntuActual <= maximo) {
                modeloConsulta.addRow(new Object[]{
                        Menu.codigos[i],
                        ntuActual,
                        Menu.clasificacion[i],
                        Menu.obtenerAlerta(ntuActual)
                });
                coincidencias++;
            }
        }

        double porcentaje = (coincidencias * 100.0) / 50;

        lblMensaje.setText("En rango [" + minimo + " - " + maximo + "]: "
                + coincidencias + " (" + String.format("%.1f", porcentaje) + "% de 50)");
    }

    private void mostrarTodos() {
        modeloConsulta.setRowCount(0);
        for (int i = 0; i < Menu.cantidadRegistrados; i++) {
            int ntuActual = Menu.turbidez[i];
            modeloConsulta.addRow(new Object[]{
                    Menu.codigos[i],
                    ntuActual,
                    Menu.clasificacion[i],
                    Menu.obtenerAlerta(ntuActual)
            });
        }
        lblMensaje.setText("Registrados: " + Menu.cantidadRegistrados);
    }
}
