/*  
    Proyecto #1 - Informática III - 2026
    Programa Analizador de BinaryTrees paraClosedAI

    Integrantes: 
    Jean Pacheco - 23005759.
    Anyelo Sánchez - 24001323.
*/

import java.util.Scanner;
import java.util.ArrayList;
import java.io.File; //Provides methods to create, delete, and manipulate files and directories.
import java.io.FileNotFoundException; //Handling FileNotFoundException

public class BinaryTree {
    public BinaryTree(String filePath) {
        // Constructor de la clase. Aqui debes leer el archivo y construir tu arbol binario
        try {
            Scanner scr = new Scanner(new File(filePath));
            //Comprobamos si no hay contenido con lógica negada
            if (!scr.hasNextLine()) {
                scr.close();
                return; 
            }
            //en caso de haber contenido...
            scr.nextLine();
            if (!scr.hasNextLine()) {
                scr.close(); 
                return; 
            }

            //cortamos cada vez que encuentre una "coma" y creamos nodo
            String[] rootData = scr.nextLine().split(",");
            root = new Node(
                rootData[0].charAt(0), //valor del nodo
                rootData[1].charAt(0) == '1', //Indicador de hijo izquierdo
                rootData[2].charAt(0) == '1' //Indicador de hijo derecho
            );

            //array para ir bajando/subiendo en la jerarquía
            ArrayList<Node> actualLevel = new ArrayList<>();
            actualLevel.add(root);

            while (scr.hasNextLine()) {
                String lineaActual = scr.nextLine();

                // Separamos los bloques de cada nodo por el carácter '|'
                String[] nodosEnFila = lineaActual.split("\\|");

                // Array para guardar los hijos que nazcan en esta línea / futuros padres
                ArrayList<Node> nextLevel = new ArrayList<>();
                int sonIndex = 0; // Puntero para recorrer el arreglo de strings

                for(Node parent : actualLevel){
                    // Validamos si el padre espera hijo Y si hay datos disponibles en la fila
                    boolean Firstvalidation = parent.hasLeft && sonIndex < nodosEnFila.length;
                    boolean Secondvalidation = parent.hasRight && sonIndex < nodosEnFila.length;

                    if(Firstvalidation){
                        String bloque = nodosEnFila[sonIndex++];
                        // Construcción directa: valor en pos 0, izq en pos 2, derecha en pos 4
                        parent.left = new Node(
                            bloque.charAt(0), 
                            bloque.charAt(2) == '1', 
                            bloque.charAt(4) == '1'
                        );
                        nextLevel.add(parent.left);
                    }

                    if(Secondvalidation){
                        String bloque = nodosEnFila[sonIndex++];
                        // Aplicamos la misma lógica directa para el hijo derecho
                        parent.right = new Node(
                            bloque.charAt(0), 
                            bloque.charAt(2) == '1', 
                            bloque.charAt(4) == '1'
                        );
                        nextLevel.add(parent.right);
                    }
                }
                // Los hijos recién creados pasan a ser los padres de la siguiente línea
                actualLevel = nextLevel; 
            }
            scr.close();
        } catch (FileNotFoundException e) {
            System.out.println("Error: No se encontró el archivo de arbol.");
        }
    }


    public boolean contains_string(String string) {
        // Evalua si un arbol contiene otro sub arbol que pueda generar la cadena proporcionada
        return busquedaRecursiva(root, string, 0);
    }


    private Node root;
    private static class Node {
        char value;
        boolean hasLeft, hasRight;
        Node left, right;

        Node(char value, boolean hasLeft, boolean hasRight) {
            this.value = value;
            this.hasLeft = hasLeft;
            this.hasRight = hasRight;
        }
    }


        private boolean busquedaRecursiva(Node actual, String s, int index) {
        // Validamos si no existe o null
        if(s == null || s.isEmpty() || actual == null){
            return false;
        }

        // 2. Si la letra del nodo no coincide con la letra que buscamos...
        if(actual.value != s.charAt(index)){
            return false;
        }

        // 3. Si ya llegamos a la última letra de la palabra y coincidió...
        if(index == s.length() - 1){
            return true;
        }

        // 4. Paso Recursivo: Intentamos por ambos lados
        return busquedaRecursiva(actual.left, s, index + 1) || busquedaRecursiva(actual.right, s, index + 1);
    }

}






