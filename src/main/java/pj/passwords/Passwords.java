package pj.passwords;

import java.util.Scanner;
import pj.passwords.Clases.Password;

public class Passwords {

    public static void main(String[] args) {
        
        Scanner scan = new Scanner (System.in);
        
        int cantidadContrasenas, longitud;
        
        System.out.println("Cuantas contrasenas quieres crear?");
        cantidadContrasenas=scan.nextInt();
        scan.nextLine();
        
        Password [] password = new Password [cantidadContrasenas];
        boolean [] fuerte = new boolean [cantidadContrasenas];
        
        for (int i=0; i<password.length; i++){
            System.out.println("Longitud de la contrasena " + (i+1));
            longitud=scan.nextInt();
            scan.nextLine();
            password[i]=new Password (longitud);
            password[i].contrasenaAleatoria(longitud);
            fuerte[i]=password[i].esFuerte(password[i].getContrasena());
        }
        System.out.println();
        for (int i=0; i<password.length; i++){
            System.out.println("Contrasena " + (i+1) + ":");
            System.out.println(password[i].getContrasena());
            if (fuerte[i]==true){
                System.out.println("Es contrasena fuerte");
            }
            else{
                System.out.println("Es contrasena debil");
            }
            System.out.println();
        }
    }
}
