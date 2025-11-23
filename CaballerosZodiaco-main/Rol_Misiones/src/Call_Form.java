import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Call_Form {
    private JTextField ID_field;
    private JTextField name_field;
    private JTextField constelation_field;
    private JComboBox<Rank> range_combo;
    private JSpinner power_spinner;
    private JButton enviar_button;
    public JPanel JPanel_Call;
    private JLabel txt1;
    private JLabel txt2;
    private JLabel txt3;
    private JLabel txt4;
    private JLabel txt6;
    private JLabel txt7;
    private JButton back_button;

    public Call_Form(ListaCaballeria n1) {
        power_spinner.setModel(new SpinnerNumberModel(1, 1, 10, 1)); //Set de las configuraciones del JSpinner
        ((JSpinner.DefaultEditor) power_spinner.getEditor()).getTextField().setEditable(false); //Modificacion de sus estados

        JComponent editor = power_spinner.getEditor(); //Instancia del editor del combobox
        if (editor instanceof JSpinner.DefaultEditor) { //Comprueba si el editor es instancia del JSpinner de default
            JSpinner.DefaultEditor spinnerEditor = (JSpinner.DefaultEditor) editor; //Instancia las configuraciones del editor
            spinnerEditor.getTextField().setBackground(new Color(83, 83, 83)); // fondo GRIS CLARO
            spinnerEditor.getTextField().setForeground(new Color(201, 118, 163)); // texto ROSA LOLIPOP
        }

        enviar_button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                if (ID_field.getText().trim().isEmpty() ||
                        name_field.getText().trim().isEmpty() ||
                        constelation_field.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Todos los campos deben estar llenos.");
                } else {
                    Caballero c1=new Caballero(ID_field.getText(), name_field.getText(), constelation_field.getText(), (int) power_spinner.getValue());
                    c1.setRango((Rank) range_combo.getSelectedItem());
                    JOptionPane.showMessageDialog(null,"Caballero registrado exitosamente!");
                    n1.agregarCaballero(c1);
                }

            }
        });

        back_button.addActionListener(new ActionListener() {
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

    private void createUIComponents() {
        range_combo = new JComboBox<>(Rank.values());
        // TODO: place custom component creation code here
    }
}
