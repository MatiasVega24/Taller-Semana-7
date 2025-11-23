import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Modify_Form {
    private JTextField mid_field;
    private JTextField mnombre_field;
    private JSpinner power_spinner;
    private JTextField mconstelacion_field;
    private JComboBox rank_combo;
    private JButton modificar_button;
    private JButton regresar_button;
    private JButton buscar_button;
    public JPanel JPanel_Modify;
    private JLabel txt1;
    private JLabel txt2;
    private JLabel txt3;
    private JLabel txt4;
    private static boolean compr = false;
    private static int i;

    public Modify_Form(ListaCaballeria n1) {
        power_spinner.setModel(new SpinnerNumberModel(1, 1, 10, 1)); //Set de las configuraciones del JSpinner
        ((JSpinner.DefaultEditor) power_spinner.getEditor()).getTextField().setEditable(false); //Modificacion de sus estados

        JComponent editor = power_spinner.getEditor(); //Instancia del editor del combobox
        if (editor instanceof JSpinner.DefaultEditor) { //Comprueba si el editor es instancia del JSpinner de default
            JSpinner.DefaultEditor spinnerEditor = (JSpinner.DefaultEditor) editor; //Instancia las configuraciones del editor
            spinnerEditor.getTextField().setBackground(new Color(83, 83, 83)); // fondo GRIS CLARO
            spinnerEditor.getTextField().setForeground(new Color(201, 118, 163)); // texto ROSA LOLIPOP
        }

        buscar_button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                buscar(n1, mid_field.getText());
                if (compr){
                    txt1.setVisible(true);
                    txt2.setVisible(true);
                    txt3.setVisible(true);
                    txt4.setVisible(true);
                    mnombre_field.setVisible(true);
                    power_spinner.setVisible(true);
                    mconstelacion_field.setVisible(true);
                    rank_combo.setVisible(true);
                    modificar_button.setVisible(true);
                }else{
                    JOptionPane.showMessageDialog(null, "No existe ese ID", "ID Inexistente", JOptionPane.ERROR_MESSAGE);
                    txt1.setVisible(false);
                    txt2.setVisible(false);
                    txt3.setVisible(false);
                    txt4.setVisible(false);
                    mnombre_field.setVisible(false);
                    power_spinner.setVisible(false);
                    mconstelacion_field.setVisible(false);
                    rank_combo.setVisible(false);
                    modificar_button.setVisible(false);
                }
            }
        });

        modificar_button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (mid_field.getText().trim().isEmpty() ||
                        mnombre_field.getText().trim().isEmpty() ||
                        mconstelacion_field.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Todos los campos deben estar llenos.");
                } else {
                    Caballero c1 = buscar(n1, mid_field.getText());
                    for (int i = 0; i < n1.getKnight().size(); i++) {
                        if (n1.getKnight().get(i).getID().equals(c1.getID())) {
                            c1.setName(mnombre_field.getText());
                            c1.setConstelation(mconstelacion_field.getText());
                            c1.setPower((int) power_spinner.getValue());
                            c1.setRango((Rank) rank_combo.getSelectedItem());

                            n1.getKnight().set(i, c1);
                            System.out.println(n1.getKnight().get(i));
                            break;
                        }
                    }
                }
            }
        });
        regresar_button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JFrame frame = new JFrame("Rol de Misiones del Zodiaco ★");
                frame.setContentPane(new Cartelera_Form(n1).JPrincipal);
                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                frame.pack();
                frame.setVisible(true);
            }
        });
    }

    public static Caballero buscar(ListaCaballeria n1, String id) {
        for (i = 0; i < n1.getKnight().size(); i++) {
            if (n1.getKnight().get(i).getID().equals(id)) {
                System.out.println("se encontro");
                compr = true;
                return n1.getKnight().get(i); // Retorna la posición del valor encontrado
            }
        }
        compr=false;
        return null;
    }

    private void createUIComponents() {
        rank_combo = new JComboBox<>(Rank.values());
        // TODO: place custom component creation code here
    }
}
