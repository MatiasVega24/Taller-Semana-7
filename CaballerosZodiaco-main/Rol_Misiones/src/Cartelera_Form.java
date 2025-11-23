import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


public class Cartelera_Form {
    private JButton call_button;
    private JButton modify_button;
    private JButton enlistar_button;
    private JButton reward_button;
    public JPanel JPrincipal;
    private JLabel Img_label;
    private JLabel txt1;
    private JButton asignar_button;

    public Cartelera_Form(ListaCaballeria n2) {
        ListaCaballeria n1 = n2; //Lista enlazada para enviar a los caballeros
        modify_button.setEnabled(true);
        enlistar_button.setEnabled(true);
        reward_button.setEnabled(true);
        asignar_button.setEnabled(true);

        call_button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JFrame frame = new JFrame("Formulario Secundario");
                frame.setContentPane(new Call_Form(n1).JPanel_Call);
                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                frame.pack();
                frame.setVisible(true);
            }
        });

        asignar_button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JFrame frame = new JFrame("Formulario Secundario");
                frame.setContentPane(new Asignar_Form(n1).JPanel_Asignar);
                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                frame.setSize(600, 200);
                frame.setVisible(true);
                n1.reproducirLista();
            }
        });

        modify_button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JFrame frame = new JFrame("Formulario Secundario");
                frame.setContentPane(new Modify_Form(n1).JPanel_Modify);
                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                frame.setSize(600, 1000);
                frame.setVisible(true);
                n1.reproducirLista();
            }
        });

        enlistar_button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JFrame frame = new JFrame("Rol de Misiones del Zodiaco ★");
                frame.setContentPane(new Enlistar_Form(n1).JPanel_enlist);
                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                frame.pack();
                frame.setVisible(true);
            }
        });

        reward_button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JFrame frame = new JFrame("Rol de Misiones del Zodiaco ★");
                frame.setContentPane(new Reward_Form(n1).JPanel_Reward);
                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                frame.pack();
                frame.setVisible(true);
            }
        });

    }

    public Cartelera_Form() {
        ListaCaballeria n1 = new ListaCaballeria(); //Lista enlazada para enviar a los caballeros

        call_button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JFrame frame = new JFrame("Formulario Secundario");
                frame.setContentPane(new Call_Form(n1).JPanel_Call);
                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                frame.pack();
                frame.setVisible(true);
            }
        });

    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Rol de Misiones del Zodiaco ★");
        frame.setContentPane(new Cartelera_Form().JPrincipal);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }
}
