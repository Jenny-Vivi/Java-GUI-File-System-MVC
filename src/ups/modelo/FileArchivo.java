package ups.modelo;

import java.awt.Frame;
import java.awt.TextArea;
import java.awt.TextField;
import java.io.File;
import java.io.PrintWriter;
import java.io.Serializable;
import java.util.Scanner;
import javax.swing.JFileChooser;

public class FileArchivo implements Serializable {
    private JFileChooser f;
    private File archivo;
    
    public FileArchivo() {
        f = new JFileChooser();
    }

    // Método para escoger un directorio
    public void escogerDirectorio(TextField txtDirectorio, TextArea txtPantalla) {
        try {
            f.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
            f.showDialog(null, "Seleccionar");
            txtDirectorio.setText(f.getSelectedFile().toString());
            txtPantalla.setText("Se ha seleccionado un directorio exitosamente...");
        } catch (Exception e) {
            txtPantalla.setText("Error: " + e.getMessage());
        }
    }

    // Método para crear una carpeta
    public void guardarCarpeta(String nomCarpeta, TextArea txtPantalla) {
        try {
            archivo = new File(f.getSelectedFile(), nomCarpeta);
            archivo.mkdir();
            txtPantalla.setText("Se ha creado la carpeta correctamente");
        } catch (Exception e) {
            txtPantalla.setText("Error: " + e.getMessage());
        }
    }

    // Método para borrar una carpeta
    public void BorrarCarpeta(Frame ventana, TextArea txtPantalla) {
        try {
            f.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
            int seleccion = f.showOpenDialog(ventana);
            if (seleccion == JFileChooser.APPROVE_OPTION) {
                archivo = f.getSelectedFile();
                archivo.delete();
                txtPantalla.setText("Se ha borrado la carpeta correctamente...");
            }
        } catch (Exception e) {
            txtPantalla.setText("Error: " + e.getMessage());
        }
    }

    // Método para guardar un archivo de texto
    public void GuardarArchivo(String nomArchivo, TextArea txtPantalla) {
        try {
            archivo = new File(f.getSelectedFile(), nomArchivo + ".txt");
            try (PrintWriter escribirArchivo = new PrintWriter(archivo)) {
                escribirArchivo.write(txtPantalla.getText());
                txtPantalla.setText("Se ha guardado el archivo correctamente...");
            } catch (Exception e) {
                txtPantalla.setText("Error: " + e.getMessage());
            }
        } catch (Exception e) {
            txtPantalla.setText("Error: " + e.getMessage());
        }
    }

    // Método para borrar un archivo de texto
    public void BorrarArchivo(Frame ventana, TextArea txtPantalla) {
        try {
            f.setFileSelectionMode(JFileChooser.FILES_ONLY);
            int seleccion = f.showOpenDialog(ventana);
            if (seleccion == JFileChooser.APPROVE_OPTION) {
                archivo = f.getSelectedFile();
                archivo.delete();
                txtPantalla.setText("Se ha borrado el archivo correctamente...");
            }
        } catch (Exception e) {
            txtPantalla.setText("Error: " + e.getMessage());
        }
    }

    // Método para leer un archivo de texto
    public void LeerArchivo(TextArea txtPantalla, TextField txtDirectorio) {
        try {
            f.setFileSelectionMode(JFileChooser.FILES_ONLY);
            int seleccion = f.showOpenDialog(null);
            if (seleccion == JFileChooser.APPROVE_OPTION) {
                archivo = f.getSelectedFile();
                txtDirectorio.setText(archivo.toString());
                try (Scanner teclado = new Scanner(archivo)) {
                    txtPantalla.setText("");
                    while (teclado.hasNextLine()) {
                        txtPantalla.append(teclado.nextLine() + "\n");
                    }
                }
            }
        } catch (Exception e) {
            txtPantalla.setText("Error: " + e.getMessage());
        }
    }
}
