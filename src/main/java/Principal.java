
import javax.swing.JOptionPane;

/**
 *
 * @author henrique
 */
public class Principal {

    public static void main(String[] args) {
       double base, altura, area;
       base = Double.parseDouble(JOptionPane.showInputDialog("digite a base"));
       altura = Double.parseDouble(JOptionPane.showInputDialog("digite altura"));
       area = (base * altura)/2.0;
       JOptionPane.showMessageDialog(null,"A area é" + area);
       
               
              
    }
}
