package org.juaninteriano.view;
import java.util.Scanner;
/**
*
* @author juan interiano
*/
public class viewMenuPrincipal {
    Scanner sc = new Scanner(System.in);
    int opcionMenu = 0;
    public void mostraMenu(){
        while (opcionMenu == 0){
        System.out.println("Bienvenido al menu, Seleccione una opcion");
        System.out.println("1. operaciones matematicas");
        System.out.println("2. operaciones de texto");
        System.out.println("3. operaciones de logica");
        System.out.println("4. salir del sistema");
        
        opcionMenu = Integer.parseInt(sc.nextLine());
        }
    }
    public void mostraMenuMatematica(){
        System.out.println("Menu de operaciones Matemáticas");
 
}
}