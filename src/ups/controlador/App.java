package ups.controlador;

import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;
import ups.vista.Ventana;

public class App {
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (ClassNotFoundException | InstantiationException | IllegalAccessException | UnsupportedLookAndFeelException e) {
            e.printStackTrace();
        }
        
        Ventana ventana = new Ventana();
        ventana.setVisible(true);
    }
}
