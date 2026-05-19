/*
Para la evitar trolles en un red social nos han encargado realizar un programa en java que lea líneas y me muestre en la pantalla OK si la linea es correcta, lo que permitirá la entrada de nuevas lineas hasta que el contenido de la línea sea igual a la cadena “.”
Una línea no será correcta cuando incluya alguna de las palabras prohibidas que tenemos almacenado en un ArrayList.   Ej- caca, culo, pedo, pis

La idea es crear un método leerlineaOK que permita leer líneas y que chequea si hay alguna palabra prohibida, en ese caso generará una excepción de captura obligatoria denominada BurradasNOException  que debe ser tratada por el programa que llama al método.

Ejemplo de ejecución:
Introduce tus mensajes, o pulsa . Para terminar:
Hola soy Manolo
OK
Eres una caca
Error no se permite lenguaje obsceno
Eres una mariposa
OK
Me gusta los pedos
Error no se permite lenguaje obsceno.
Pues me voy
OK
.
Fin de programa.

*/
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;
public class Test {
		//lista de palabras prohibidas
		 static ArrayList<String> tpalabros = new ArrayList <String>( Arrays.asList("caca","culo","pedo","pis"));

		    
		    public static void main ( String argv[]){
		        
		        Scanner sc= new Scanner(System.in);
		        System.out.println("Introduce tus mensajes, o pulsa . Para terminar:");
		        // Completar
		        String linea="";
		       //bucle para pedir mensajes hasta que se introduzca un "."
		        while(!linea.equals(".")) {
		        	try {
		        		//llamamos al metodo
		        		linea=leerLineaOK(sc);
		        		//si la linea es correcta y no es un . se imprime OK
		        		if(!linea.equals(".")) {
		        			System.out.println("OK");
		        		}
		        	}catch(BurradasNOException e) {
		        		//si salta la excepcion,se captura el error
		        		System.out.println(e.getMessage());
		        	}
		        
		        }
		        System.out.println("FIN DEL PROGRAMA");
		        sc.close();
		    }
		     
		    public static String leerLineaOK (Scanner sc) throws BurradasNOException {
		        //completar
		    	String cadenaLeida=sc.nextLine();//se lee lo que esribe el usuario
		    	//si es un punto,salimos rapido devolviendo el punto
		    	if(cadenaLeida.equals(".")) {
		    		return cadenaLeida;
		    	}
		    	//Pasamos todo a minusculas
		    	String cadenaMinusculas=cadenaLeida.toLowerCase();
		    	for(String palabra: tpalabros) {
		    		if(cadenaMinusculas.contains(palabra)) {
		    			//si se encunetra una coincidencia se lanza la exception
		    			throw new BurradasNOException(palabra);
		    		}
		    	}
		    	return cadenaLeida;
		    }
		}

