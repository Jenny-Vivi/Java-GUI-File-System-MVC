package ups.vista;

import java.awt.BorderLayout;
import java.awt.Button;
import java.awt.Color;
import java.awt.Font;
import java.awt.Frame;
import java.awt.GridLayout;
import java.awt.Label;
import java.awt.Panel;
import java.awt.TextArea;
import java.awt.TextField;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import ups.modelo.FileArchivo;

public class Ventana extends Frame {
    private FileArchivo archivo;

    public Ventana() {
        this.setSize(600, 400);
        this.setLocationRelativeTo(null);
        this.setLayout(new BorderLayout());
        this.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });
        inicializarVistaPrincipal();
        this.setVisible(true);
    }

    private void inicializarVistaPrincipal() {
        Panel panel1 = new Panel();
        Panel panel2 = new Panel(new GridLayout(5, 1));
        Panel panel3 = new Panel();
        Panel panel4 = new Panel(new BorderLayout());
        Panel panel5 = new Panel();
        Panel panel6 = new Panel();
        Label lblTitulo = new Label("Bienvenido al sistema para leer y guardar archivos .txt");
        Label lblArchivo = new Label("Nombre del archivo:");
        Label lblDirectorio = new Label("Directorio:");
        TextField txtArchivo = new TextField(40);
        TextField txtDirectorio = new TextField();
        TextArea txtPantalla = new TextArea("Escriba el contenido del archivo aquí...");
        Button btnGuardar = new Button("Guardar");
        Button btnBorrar = new Button("Borrar");
        Button btnSeleccionar = new Button("Seleccionar");
        Button btnCarpetas = new Button("Cambiar a crear/borrar carpetas");
        Button btnLeer = new Button("Leer archivos");

        // Configuración del layout y apariencia
        this.add(panel1, BorderLayout.NORTH);
        this.add(panel5, BorderLayout.CENTER);
        this.add(panel4, BorderLayout.SOUTH);

        panel1.setBackground(Color.CYAN);
        panel2.setBackground(Color.YELLOW);
        panel3.setBackground(Color.YELLOW);
        panel4.setBackground(Color.YELLOW);
        panel5.setBackground(Color.YELLOW);
        panel6.setBackground(Color.YELLOW);
        panel5.add(panel2);
        panel5.add(panel3);

        panel1.add(lblTitulo);

        panel2.add(lblArchivo);
        panel2.add(txtArchivo);
        panel2.add(lblDirectorio);
        panel2.add(txtDirectorio);
        panel2.add(btnSeleccionar);

        panel3.add(btnGuardar);
        panel3.add(btnBorrar);
        panel3.add(btnLeer);

        panel4.add(txtPantalla, BorderLayout.CENTER);
        panel4.add(panel6, BorderLayout.SOUTH);
        panel6.add(btnCarpetas);

        lblTitulo.setFont(new Font("Serif", Font.BOLD, 18));
        lblArchivo.setFont(new Font("Serif", Font.PLAIN, 12));
        lblDirectorio.setFont(new Font("Serif", Font.PLAIN, 12));

        archivo = new FileArchivo();

        // Evento para seleccionar directorio
        btnSeleccionar.addActionListener((ActionEvent) -> {
            archivo.escogerDirectorio(txtDirectorio, txtPantalla);
        });

        // Evento para guardar archivo
        btnGuardar.addActionListener((ActionEvent) -> {
            archivo.GuardarArchivo(txtArchivo.getText(), txtPantalla);
        });

        // Evento para borrar archivo
        btnBorrar.addActionListener((ActionEvent) -> {
            archivo.BorrarArchivo(this, txtPantalla);
        });

        // Evento para leer archivo
        btnLeer.addActionListener((ActionEvent) -> {
            archivo.LeerArchivo(txtPantalla, txtDirectorio);
        });

        // Evento para cambiar a la vista de carpetas
        btnCarpetas.addActionListener((ActionEvent) -> {
            this.dispose();
            abrirVentanaCarpetas();
        });
    }

    private void abrirVentanaCarpetas() {
        VentanaCarpetas ventanaCarpetas = new VentanaCarpetas();
        ventanaCarpetas.setVisible(true);
    }
}
