``` java
package mx.edu.uttt.arreglos;

public class DeclaringArrays {
    public static void main(String[] args) {
        /*
        **** Sintaxis para declarar un arreglo ****
        */
         double [] arr1;
         String [] arr2;
         boolean [] arr3;
         char [] arr4;
         int [] arr5;

         arr1 = new double[3];

        System.out.println(arr1[0]);

        arr1[1] = 6.7;

        System.out.println(arr1[1]);

        String nombre [] = new String[4];

        System.out.println(nombre[0]);

        double arr7 [] = {25.3, 15.6, 7.9, 12.5};

    }
}
