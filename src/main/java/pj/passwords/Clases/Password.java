package pj.passwords.Clases;

import java.util.Random;

public class Password {
    
    Random rand = new Random();
    
    int longitud=8;
    String contrasena;
    
    public Password(){
        this.longitud=longitud;
        contrasenaAleatoria(longitud);
    }
    public Password(int longitud){
        this.longitud=longitud;
        contrasenaAleatoria(longitud);
    }
    
    public String getContrasena(){
        return contrasena;
    }
    public int getLongitud(){
        return longitud;
    }
    
    public void setLongitud(int longitud){
        this.longitud=longitud;
    }
    
    public void contrasenaAleatoria(int longitudContrasena){
        String contrasena="1234567890qwertyuiopasdfghjklzxcvbnmQWERTYUIOPASDFGHJKLÑZXCVBNM";
        char letraAleatoria;
        String contrasenaAleatoria="";
        for (int i=0; i<longitudContrasena; i++){
            letraAleatoria=contrasena.charAt(rand.nextInt(contrasena.length()));
            contrasenaAleatoria=contrasenaAleatoria+letraAleatoria;
        }
        this.contrasena=contrasenaAleatoria;
    }
    public boolean esFuerte (String contrasena){
        int mayusculas=0;
        int minusculas=0;
        int numeros=0;
        for (int i=0; i<contrasena.length(); i++){
            char c=contrasena.charAt(i);
            if (Character.isUpperCase(c)){
                mayusculas++;
            }
            else if (Character.isLowerCase(c)){
                minusculas++;
            }
            else{
                numeros++;
            }
        }
        if (mayusculas>2 && minusculas>1 && numeros>5){
            return true;
        }
        else {
            return false;
        }
    }
}
