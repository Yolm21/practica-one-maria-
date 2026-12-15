package hidrotachira;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Registro extends JFrame {
    private JPanel panelRegistro;
    private JLabel Registro;
    private JLabel ValorNTU;
    private JLabel IDregistro;
    private JTextField txtId;
    private JTextField txtNtu;
    private JButton btnGuardar;
    private JButton btnVolver;
    private JLabel lblMensaje;
    private JScrollPane tblRegistro;
    private JTable tblRegistrados;

    private DefaultTableModel modeloTabla;

    public Registro() {
        setContentPane(panelRegistro);
        setTitle("HIDROTÁCHIRA - Registro de Embalses");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        modeloTabla = new DefaultTableModel(
                new Object[]{"Código", "NTU", "Clasificación", "Alerta"}, 0
        );
        tblRegistrados.setModel(modeloTabla);

        cargarTabla();
        pack();
        setLocationRelativeTo(null);

        btnGuardar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                guardarEmbalse();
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

    private void guardarEmbalse() {
        String codigo = txtId.getText().trim();
        String textoNtu = txtNtu.getText().trim();

        if (codigo.isEmpty() || textoNtu.isEmpty()) {
            lblMensaje.setText("Falta el código o el NTU");
            return;
        }

        int ntu;
        try {
            ntu = Integer.parseInt(textoNtu);
        } catch (NumberFormatException ex) {
            lblMensaje.setText("El NTU debe ser un número entero");
            return;
        }

        if (ntu < 0) {
            lblMensaje.setText("El NTU no puede ser negativo");
            return;
        }

        int posicion = Menu.ubicarEmbalse(codigo);

        if (posicion != -1) {
            Menu.turbidez[posicion] = ntu;
            Menu.clasificacion[posicion] = Menu.clasificarTurbidez(ntu);
            lblMensaje.setText("Se actualizó " + Menu.codigos[posicion]);
        } else {
            if (Menu.cantidadRegistrados >= 50) {
                lblMensaje.setText("Ya llegaste al límite de 50 embalses");
                return;
            }
            Menu.codigos[Menu.cantidadRegistrados] = codigo;
            Menu.turbidez[Menu.cantidadRegistrados] = ntu;
            Menu.clasificacion[Menu.cantidadRegistrados] = Menu.clasificarTurbidez(ntu);
            Menu.cantidadRegistrados++;

            lblMensaje.setText("Guardado (" + Menu.cantidadRegistrados + "/50)");
        }

        cargarTabla();
        txtId.setText("");
        txtNtu.setText("");
        txtId.requestFocus();
    }

    private void cargarTabla() {
        modeloTabla.setRowCount(0);
        for (int i = 0; i < Menu.cantidadRegistrados; i++) {
            modeloTabla.addRow(new Object[]{
                    Menu.codigos[i],
                    Menu.turbidez[i],
                    Menu.clasificacion[i],
                    Menu.obtenerAlerta(Menu.turbidez[i])
            });
        }
    }
}
