package com.example.tarea2;

import java.util.Arrays;

public class Pila <T>{
    private T[] pila;
    private int tope;


    public Pila() {
        pila=(T[]) new Object[10];
        tope=-1;
    }

    public Pila(int cantidad) {
        pila=(T[]) new Object[cantidad];
        tope=-1;
    }

    public void push(T dato){
        if(estaLlena()){
            System.out.println("Desbordamiento");
        }else{
            tope++;
            pila[tope]=dato;
        }
    }

    public T pop(){
        T dato=null;
        if(estaVacia()){
            System.out.println("Desbordamiento");
        }else{
            dato= (T) pila[tope];
            tope--;
        }
        return dato;
    }

    public boolean estaVacia(){
        return tope==-1;
    }

    public boolean estaLlena(){
        return tope==pila.length-1;
    }

    @Override
    public String toString() {
        return ""+ Arrays.toString(pila);
    }

    public T verTope() {
        if (estaVacia()) {
            System.out.println("La pila está vacía");
            return null;
        } else {
            return pila[tope];
        }
    }

}
