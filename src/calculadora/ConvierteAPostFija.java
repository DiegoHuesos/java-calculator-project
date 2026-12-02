/* <pre>
 * Proyecto: Calculadora
 * Materia: Estructuras de datos
 * Maestra: Silvia Guardati
 * Fecha de entrega: 21/02/2019
 * Equipo: Daniela Coello, Diego Merodio, Alvaro Romo , Diego Hernández
 * Clase: ConvierteAPostFija
 * @author Alvaro y Diego

 *</pre>
 */
package calculadora;

import pila.*;
import java.util.ArrayList;

/**
 * Clase que convierte una operacion en notacion infija, a notacion postfija. 
 * @author Alvaro y Diego. 
 */

public class ConvierteAPostFija {
    
    /**
     * Compila los metodos "strToArrayList" y "creaPostFija" para realizar la conversion de la cadena a notacion postfija.
     * @param <T> de tipo generico. 
     * @param cadena recibe el String capturado de la calculadora. 
     * @return lista ArrayList 
     */
    public static <T> ArrayList<Object> convierteAPostFija (String cadena){
        
        ArrayList<Object> lista= ConvierteAPostFija.strToArrayList(cadena);
        
        ArrayList<Object> listaPostFija = ConvierteAPostFija.creaPostFija(lista);
        
        return listaPostFija;
    }
    
    /**
     * Convierte la cadena recibida a una ArrayList con numeros en cada casilla y operadores en otras.
     * @param <T> de tipo generico
     * @param cadena recibe el String capturado de la calculadora
     * @return lista con los numeros, operadores y parentesis.
     */
    
    public static <T> ArrayList strToArrayList(String cadena){ 
        ArrayList<Object> lista = new ArrayList();
        String cad="";
        int i = 0;
        while(i < cadena.length()){
            if(AnalizaErrores.esOperadorOParentesis(cadena.charAt(i))){
               
                lista.add((Character)cadena.charAt(i));
                i++;
            }
            else{
                while(i < cadena.length() && !AnalizaErrores.esOperadorOParentesis(cadena.charAt(i))){
                    cad+=""+cadena.charAt(i);
                    i++;
                }
                lista.add(cad);
                cad="";
            }
        }
        return lista; 
    }
    
   
   /**
    * Convierte la cadena recibida de notacion infija a notacion portfija
    * @param entrada lista con los elementos del String reicbido de la calculadora
    * @return lista en notacion postfija
    */
    public static ArrayList<Object> creaPostFija(ArrayList<Object> entrada) {
        ArrayList<Object> posFijo = new ArrayList<>();
        Pila<Character> operadores = new Pila<>();

        for (Object token : entrada) {
            if (!(token instanceof Character)) {
                posFijo.add(token);
                continue;
            }

            char operador = (Character) token;
            switch (operador) {
                case '(':
                    operadores.push(operador);
                    break;
                case ')':
                    while (operadores.peek() != '(') {
                        posFijo.add(operadores.pop());
                    }
                    operadores.pop();
                    break;
                case '+':
                case '–':
                case 'x':
                case '÷':
                    while (!operadores.isEmpty() && operadores.peek() != '('
                            && precedencia(operadores.peek()) >= precedencia(operador)) {
                        posFijo.add(operadores.pop());
                    }
                    operadores.push(operador);
                    break;
            }
        }

        while (!operadores.isEmpty()) {
            posFijo.add(operadores.pop());
        }
        return posFijo;
    }

    private static int precedencia(char operador) {
        return operador == 'x' || operador == '÷' ? 2 : 1;
    }
}
