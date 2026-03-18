package ups.vista;

import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import ups.modelo.FileArchivo;

public class VentanaCarpetas extends Frame {
    private final FileArchivo archivo;

    public VentanaCarpetas() {
        this.setSize(600, 400);
        this.setLocationRelativeTo(null);
        this.setLayout(new BorderLayout());
        this.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });

        Panel panelPrincipal = new Panel(new BorderLayout());
        Panel panelCentro = new Panel(new GridLayout(5, 1));
        Panel panelBotones = new Panel(new FlowLayout());
        TextArea txtPantalla = new TextArea("Aquí se mostrarán los mensajes...");
        TextField txtCarpeta = new TextField();
        TextField txtDirectorio = new TextField();
        Label lblTitulo = new Label("Bienvenido al sistema para crear y borrar carpetas");
        Label lblCarpeta = new Label("Nombre de la carpeta:");
        Label lblDirectorio = new Label("Seleccione un directorio:");
        Button btnSeleccionar = new Button("Seleccionar");
        Button btnGuardar = new Button("Guardar");
        Button btnBorrar = new Button("Borrar");
        Button btnArchivos = new Button("Cambiar a crear/borrar archivos");

        archivo = new FileArchivo();

        lblTitulo.setFont(new Font("Serif", Font.BOLD, 18));
        lblCarpeta.setFont(new Font("Serif", Font.PLAIN, 12));
        lblDirectorio.setFont(new Font("Serif", Font.PLAIN, 12));

        panelPrincipal.setBackground(Color.LIGHT_GRAY);
        panelCentro.setBackground(Color.LIGHT_GRAY);
        panelBotones.setBackground(Color.LIGHT_GRAY);

        panelCentro.add(lblCarpeta);
        panelCentro.add(txtCarpeta);
        panelCentro.add(lblDirectorio);
        panelCentro.add(txtDirectorio);
        panelCentro.add(btnSeleccionar);

        panelBotones.add(btnGuardar);
        panelBotones.add(btnBorrar);

        panelPrincipal.add(lblTitulo, BorderLayout.NORTH);
        panelPrincipal.add(panelCentro, BorderLayout.CENTER);
        panelPrincipal.add(txtPantalla, BorderLayout.SOUTH);

        this.add(panelPrincipal);

        // Evento para seleccionar directorio
        btnSeleccionar.addActionListener((ActionEvent) -> {
            archivo.escogerDirectorio(txtDirectorio, txtPantalla);
        });

        // Evento para guardar carpeta
        btnGuardar.addActionListener((ActionEvent) -> {
            archivo.guardarCarpeta(txtCarpeta.getText(), txtPantalla);
        });

        // Evento para borrar carpeta
        btnBorrar.addActionListener((ActionEvent) -> {
            archivo.BorrarCarpeta(this, txtPantalla);
        });

        // Evento para cambiar a la vista de archivos
        btnArchivos.addActionListener((ActionEvent) -> {
            this.dispose();
            abrirVentanaArchivos();
        });

        this.setVisible(true);
    }

    private void abrirVentanaArchivos() {
        Ventana ventanaArchivos = new Ventana();
        ventanaArchivos.setVisible(true);
    }
}
