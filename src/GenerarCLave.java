/* Programa en el cual se lea un fichero de texto, se coja el ultimo caracter
de cada linea y se cree una clave con ellos. La clave debe tener 10 caracteres,
si no se llegan a las 10 lineas se repetira el caracter de la ultima linea hasta llegar a los 10
 */

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class GenerarCLave {

    public static void main(String[] args) {
        List<String> lineasArchivo = new ArrayList<>();


        try (BufferedReader reader = new BufferedReader(new FileReader("clave.txt"))) {
            String linea;
            while ((linea = reader.readLine()) != null && lineasArchivo.size() < 10){
                lineasArchivo.add(linea);
            }

            if (lineasArchivo.size() > 10) {
                System.out.println("Aviso: El archivo tiene más de 10 líneas (" + lineasArchivo.size() + "). Solo se usarán las 10 primeras.");
            } else if (lineasArchivo.size() < 10) {
                System.out.println("Aviso: El archivo tiene menos de 10 líneas (" + lineasArchivo.size() + "). Se repetirá el último carácter.");
            }

        } catch (IOException e) {
                System.out.println("Error: " + e.getMessage());
                return;
        }
        String clave="";
        int totalLineasLeidas = lineasArchivo.size();

        if (totalLineasLeidas == 0) {
            System.out.println("El archivo está vacío.");
            return;
        }


        //se cuenta el numero de lineas, si es menor que 10 se repite el caracter de la ultima linea
        for (int i = 0; i < 10; i++) {
            String lineaUsada;
            if (i < totalLineasLeidas) {
                lineaUsada = lineasArchivo.get(i);
            } else {
                lineaUsada = lineasArchivo.get(totalLineasLeidas - 1);//se usa para repetir el ultimo caracter
            }


        //Se coge le ultimo caracter de cada linea
            char ultimoCaracter = lineaUsada.charAt(lineaUsada.length() - 1);
            clave = clave + ultimoCaracter;
        }

        System.out.println("La clave generada es: " +clave );
    }
}
