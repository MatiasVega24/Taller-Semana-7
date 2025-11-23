import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Reward_Form {
    private JTextArea reward_area;
    private JButton regresar_button;
    public JPanel JPanel_Reward;

    public Reward_Form(ListaCaballeria n1) {
        reward_area.setText(""); // Limpia antes de llenar
        for (int i = 0; i < n1.getKnight().size() ; i++) {
            reward_area.append(n1.getKnight().get(i).llamartax());
        }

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
}
