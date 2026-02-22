import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;
public class StringReader {
    private ArrayList<String> strings = new ArrayList<>();

    public StringReader(String filePath) {
        // Constructor de la clase. Aqui debe leer el archivo y almacenar todas las cadenas que contiene
        try {
            File archivo = new File(filePath);
            Scanner scr = new Scanner(archivo);
            while(scr.hasNextLine()){
                String linea = scr.nextLine().trim(); //obviamos espacios innecesarios
                if(!linea.isEmpty()){
                    strings.add(linea);
                }
            }
            scr.close();
        } 
        catch (FileNotFoundException e){
            System.out.println("Error: No se encontró el archivo de pruebas.");
        }
    }

    public int length() {
        // modifique este metodo para que devuelva la cantidad correcta de cadenas a evaluar
        return strings.size();
    }

    public String get(int index) {
        // modifique este metodo para que devuelva la cadena en la posicion index
        return strings.get(index);
    }
}
