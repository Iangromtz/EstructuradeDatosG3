package mx.edu.uttt.arreglos;

import javax.swing.*;

public class OperacionesArreglos {
    private double[] vector;
    private final int TAMANIO = 5;

    public OperacionesArreglos() {
        this.vector = new double[TAMANIO];
    }

    public OperacionesArreglos(int tamaño) {
        this.vector = new double[tamaño];
    }

    public OperacionesArreglos(double[] vector) {
        this.vector = new double[vector.length];
        this.llenarArreglo(vector);
    }

    public void llenarArreglo(double[] vector) {
        int i = 0;
        while (i < this.vector.length) {
            this.vector[i] = vector[i];
            i++;
        }
    }

    public void llenarArreglo(){
        int i=0;
        do{
            this.vector[i] =
                    Double.parseDouble(JOptionPane.showInputDialog("Introduce el valor decimal"));

            i++;
        }while (i < this.vector.length);
    }


    public double sumarValores() {
        double suma = 0;
        for (double valor : this.vector) {
            suma += valor;
        }
        return suma;
    }

    public double sumaValores2(){
        double suma = 0.0;

        for (int i = 0; i < this.vector.length; i++){
            suma+= this.vector[i];
        }
        return suma;
    }

    public double obtenerValorMaximo2(){
        double maximo = 0.0;

        int i = 0;
        while (i < this.vector.length){
            if(maximo<this.vector[i])
                maximo = this.vector[i];
            i++;
        }
        return maximo;
    }

    public double obtenerValorMaximo() {
        double max = this.vector[0];
        for (double elemento : this.vector) {
            if (elemento > max) {
                max = elemento;
            }
        }
        return max;
    }



    public double obtenerValoMinimo() {
        double min = this.vector[0];
        for (double elemento : this.vector) {
            if (elemento < min) {
                min = elemento;
            }
        }
        return min;
    }


    public double compararArreglos(double[] vector) {
        boolean isEquals = true;

        if (vector.length != this.vector.length) {
            isEquals = false;
        }
        else{
            for (int i = 0; i < this.vector.length && isEquals; i++){
                if (this.vector[i] != vector[i]);
            }
        }
        return 1.5;
    }

    public void cambiarTamanio(int tamanio) {
        double[] nuevoVector = new double[tamanio];
        int minLength = Math.min(this.vector.length, tamanio);
        for (int i = 0; i < minLength; i++) {
            nuevoVector[i] = this.vector[i];
        }
        this.vector = nuevoVector;
    }

    public String buscarValor(double valor) {
        for (int i = 0; i < this.vector.length; i++) {
            if (this.vector[i] == valor) {
                return "Valor " + valor + " encontrado en la posición " + i;
            }
        }
        return "Valor " + valor + " no encontrado";
    }

    String salida = "";
    public void printArray() {
        for (double elemento : this.vector) {
            salida += "| " + elemento + " |";
        }
        JOptionPane.showMessageDialog(null, salida);
    }
}
