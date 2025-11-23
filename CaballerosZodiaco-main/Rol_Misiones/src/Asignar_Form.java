import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Asignar_Form {
    private JTextField buscar_field;
    private JButton buscar_button;
    private JComboBox<Mision> mision_box;
    private JButton asignarButton;
    private JLabel txt1;
    public JPanel JPanel_Asignar;
    private JLabel txt3;
    private JLabel txt2;
    private JButton regresar_button;
    private static boolean compr = false;

    public Asignar_Form(ListaCaballeria n1) {
        Mision m1 = new Mision("Rescate en el bosque", (short) 3, 752500 );
        Mision m2 = new Mision("Defensa del castillo", (short) 4, 300500);
        Mision m3 = new Mision("Caza del dragón", (short) 5, 800750);
        Mision m4 = new Mision("Entrega urgente", (short) 1, 150000);
        Mision m5 = new Mision("Exploración de ruinas", (short) 2, 220000);

        mision_box.addItem(m1);
        mision_box.addItem(m2);
        mision_box.addItem(m3);
        mision_box.addItem(m4);
        mision_box.addItem(m5);

        buscar_button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                buscar(n1, buscar_field.getText());
                if (compr){
                    asignarButton.setVisible(true);
                    mision_box.setVisible(true);
                    txt3.setVisible(true);
                }
            }
        });

        asignarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Caballero c1 = buscar(n1, buscar_field.getText());
                for (int i = 0; i < n1.getKnight().size(); i++) {
                    if (n1.getKnight().get(i).getID().equals(c1.getID())) {
                        c1.setM1((Mision) mision_box.getSelectedItem());
                        n1.getKnight().set(i, c1);
                        System.out.println(n1.getKnight().get(i).llamarcab());
                        break;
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
        for (int i = 0; i < n1.getKnight().size(); i++) {
            if (n1.getKnight().get(i).getID().equals(id)) {
                System.out.println("se encontro");
                compr = true;
                return n1.getKnight().get(i); // Retorna la posición del valor encontrado
            }
        }
        JOptionPane.showMessageDialog(null,"No se encontro Caballero, intente de nuevo");
        compr=false;
        return null; // Retorna -1 si el valor no se encuentra en el array
    }

}
