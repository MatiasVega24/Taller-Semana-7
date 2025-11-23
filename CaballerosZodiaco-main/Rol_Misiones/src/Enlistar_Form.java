import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Enlistar_Form {
    private JTextArea enlist_area;
    private JButton regresarButton;
    public JPanel JPanel_enlist;

    public Enlistar_Form(ListaCaballeria n1) {
        enlist_area.setText(""); // Limpia antes de llenar
        for (int i = 0; i < n1.getKnight().size() ; i++) {
            enlist_area.append(n1.getKnight().get(i).llamarcab());
        }

        regresarButton.addActionListener(new ActionListener() {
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
}
