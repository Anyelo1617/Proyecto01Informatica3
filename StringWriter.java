import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class StringWriter {
    private BufferedWriter writter;

    public StringWriter(String filePath) {
        // Constructor de la clase. Aqui debe crear un FileWriter o una estructura similar para escribir a disco
        try {
            // FileWriter abre el archivo, BufferedWriter lo hace eficiente
            writter = new BufferedWriter(new FileWriter(filePath));
        } 
        catch (IOException e) {
            System.out.println("Error al crear el archivo de salida: ");
        }
    }

    public void write(boolean result) {
        // Escribe "true" o "false" en el archivo, uno por linea
        try {
            if (writter != null) {
                // Convertimos el boolean a String y agregamos un salto de línea
                writter.write(String.valueOf(result));
                writter.newLine(); //salto de línea automático
            }
        } 
        catch(IOException e){
            System.out.println("Error al escribir en el archivo.");
        }
    }

    public void close() {
        // Cierra el archivo
        try{
            if(writter != null){
                writter.close();
            }
        } 
        catch(IOException e){
            System.out.println("Error al cerrar el archivo.");
        }
    }
}
