import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class CajaRegistradora extends JFrame {
    // Definición de arreglos (Estructuras solicitadas) [cite: 18, 19]
    private int[] denominaciones = {50000, 20000, 10000, 5000, 2000, 1000, 500, 200, 100, 50};
    private int[] existencias = new int[10]; // Se llena con "Actualizar Existencia" [cite: 55]
    private String[] presentaciones = {"billete", "billete", "billete", "billete", "billete", "billete", "moneda", "moneda", "moneda", "moneda"};

    private JComboBox<Integer> comboDenom;
    private JTextField txtExistencia, txtValorDevolver;
    private DefaultTableModel modeloTabla;

    public CajaRegistradora() {
        // Configuración de la interfaz [cite: 58, 67]
        setTitle("Caja registradora");
        setLayout(new FlowLayout());
        setSize(500, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Componentes para actualizar existencia [cite: 55, 60]
        add(new JLabel("Denominación:"));
        comboDenom = new JComboBox<>();
        for (int d : denominaciones) comboDenom.addItem(d);
        add(comboDenom);

        txtExistencia = new JTextField(5);
        add(txtExistencia);
        
        JButton btnActualizar = new JButton("Actualizar Existencia");
        add(btnActualizar);

        // Componentes para devolver dinero [cite: 62, 63]
        add(new JLabel("Valor a Devolver:"));
        txtValorDevolver = new JTextField(10);
        add(txtValorDevolver);
        
        JButton btnDevolver = new JButton("Devolver");
        add(btnDevolver);

        // Tabla de resultados [cite: 66, 74, 75, 76]
        String[] columnas = {"Cantidad", "Presentacion", "Denominación"};
        modeloTabla = new DefaultTableModel(columnas, 0);
        JTable tabla = new JTable(modeloTabla);
        add(new JScrollPane(tabla));

        // Evento: Actualizar existencias [cite: 55]
        btnActualizar.addActionListener(e -> {
            int index = comboDenom.getSelectedIndex();
            try {
                // Aquí es donde probablemente tenías el error de sintaxis:
                existencias[index] = Integer.parseInt(txtExistencia.getText()); 
                JOptionPane.showMessageDialog(null, "Existencia actualizada.");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Error: Ingrese un número válido.");
            }
        });

        // Evento: Calcular devuelta [cite: 14, 24]
        btnDevolver.addActionListener(e -> calcularDevuelta());
    }

    // Subprograma para la lógica de la devuelta [cite: 7, 14]
    private void calcularDevuelta() {
        try {
            int monto = Integer.parseInt(txtValorDevolver.getText());
            modeloTabla.setRowCount(0); // Limpiar tabla anterior

            for (int i = 0; i < denominaciones.length; i++) {
                if (monto >= denominaciones[i] && existencias[i] > 0) {
                    int cantidadNecesaria = monto / denominaciones[i];
                    
                    // Solo usar lo que hay disponible en existencia [cite: 14, 55]
                    int aEntregar = Math.min(cantidadNecesaria, existencias[i]);

                    if (aEntregar > 0) {
                        // Agregar fila a la tabla [cite: 66, 77-88]
                        modeloTabla.addRow(new Object[]{
                            aEntregar, 
                            presentaciones[i], 
                            denominaciones[i]
                        });
                        monto -= (aEntregar * denominaciones[i]);
                        existencias[i] -= aEntregar; // Restar de la existencia
                    }
                }
            }

            if (monto > 0) {
                JOptionPane.showMessageDialog(null, "No hay suficiente existencia para completar la devuelta. Faltaron: $" + monto);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Ingrese un valor válido para devolver.");
        }
    }

    public static void main(String[] args) {
        new CajaRegistradora().setVisible(true);
    }
}