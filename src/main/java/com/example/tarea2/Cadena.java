package com.example.tarea2;

public class Cadena {
//invierte una cadena
    public String invierteCadena(String texto) {

        Pila<Character> pila = new Pila<>(texto.length());
        String resultado = "";

        // Meter cada letra en la pila
        for (int i = 0; i < texto.length(); i++) {
            pila.push(texto.charAt(i));
        }

        // Sacarlas para formar la cadena invertida
        while (!pila.estaVacia()) {
            resultado += pila.pop();
        }

        return resultado;
    }
    // revisa la sintaxis {[()]}
    public boolean revisarSintaxis(String cadena) {

        Pila<Character> pila = new Pila<>(cadena.length());

        for (int i = 0; i < cadena.length(); i++) {

            char c = cadena.charAt(i);

            // Si es apertura la metemos
            if (c == '{' || c == '[' || c == '(') {
                pila.push(c);
            }

            // Si es cierre
            if (c == '}' || c == ']' || c == ')') {

                if (pila.estaVacia()) {
                    return false; // no hay con qué comparar
                }

                char tope = pila.pop();

                if ((c == '}' && tope != '{') ||
                        (c == ']' && tope != '[') ||
                        (c == ')' && tope != '(')) {

                    return false; // no coincide
                }
            }
        }
        return pila.estaVacia();
    }
    // menor a mayor
    public Pila<Integer> ordenarNumeros(int[] numeros) {

        Pila<Integer> pila = new Pila<>(numeros.length);
        Pila<Integer> auxiliar = new Pila<>(numeros.length);

        for (int i = 0; i < numeros.length; i++) {

            int actual = numeros[i];

            // Mover los mayores a la auxiliar
            while (!pila.estaVacia() && pila.verTope() > actual) {
                auxiliar.push(pila.pop());
            }

            pila.push(actual);

            // Regresar los elementos
            while (!auxiliar.estaVacia()) {
                pila.push(auxiliar.pop());
            }
        }

        return pila;
    }

    public static void main(String[] args) {

        Cadena obj = new Cadena();

        System.out.println(obj.invierteCadena("Hola"));
        System.out.println(obj.revisarSintaxis("{[()]}"));
        System.out.println(obj.revisarSintaxis("{[(]}]"));

        int[] numeros = {8, 989, 45, 0, 64, 33};
        System.out.println(obj.ordenarNumeros(numeros));
    }
}
