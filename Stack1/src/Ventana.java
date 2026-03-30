import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Ventana {
    private JPanel panel;
    private JTextField txtTitulo;
    private JTextArea txtListar;
    private JButton btagregar;
    private JButton bteliminar;
    private JButton btcima;
    private JButton btlistar;
    private JTextArea txtlis;
    private JLabel txMensaje;

    Pila pila1=new Pila();

    public Ventana() {
        btagregar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String titulo=txtTitulo.getText();
                String mensaje=txMensaje.getText();
                Publicacion obj=new Publicacion(titulo,mensaje);
                pila1.push(obj);
                JOptionPane.showMessageDialog(null,"Se agrego correctamtne");
            }
        });
        bteliminar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try{
                    Publicacion eliminar=pila1.pop();
                    txtListar.setText("se lo comieron los gatos"+eliminar);
                }catch (Exception ex){
                    JOptionPane.showMessageDialog(null,ex.getMessage());
                }

            }
        });
        btcima.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try{
                    Publicacion datos=pila1.peek();
                    txtListar.setText("el elemento de la cima actual es"+datos);
                }catch (Exception ex){
                    JOptionPane.showMessageDialog(null,ex.getMessage());
                }

            }
        });
        btlistar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                txtlis.setText(pila1.listartodo());
            }
        });
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Ventana");
        frame.setContentPane(new Ventana().panel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }
}
