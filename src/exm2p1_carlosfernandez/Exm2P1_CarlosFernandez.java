/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package exm2p1_carlosfernandez;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

/**
 *
 * @author cdfer
 */
public class Exm2P1_CarlosFernandez {

    /**
     * @param args the command line arguments
     */
    static Scanner entrada = new Scanner(System.in);
    static Random randomizador = new Random();
    public static void main(String[] args) {
        // TODO code application logic here
        SoyElMenu();
    }//FIN del main
    
    public static void SoyElMenu(){
        System.out.println("=====MENU=====");
        System.out.println("1. Ahorcado Con Arreglos");
        System.out.println("2. Suma de ZN: Version Malvada");
        System.out.println("4. Salir????");
        System.out.print("Ingrese una opcion: ");
        
        int opcion = entrada.nextInt();
        
        switch(opcion){
            case 1->{
                System.out.println("Aqui pendejada 1");
                Ahorcado();
                SoyElMenu();
            }//FIN del case 1 
            case 2->{
                System.out.println("Aqui va pendejada 2");
                SoyElMenu();
            }//FIN del case 2 
            case 4->{
                System.out.println("Saliendo.....");
                return;
            }//FIN del case 4
            default->{
                System.out.println("ERROR: opcion no existe");
                SoyElMenu();
            }//FIN del default
            
        }//FIN del switch
    }//FIn del metodo menu
    
    public static String Ahorcado(){
        String Palabra = "";
        int vidas = 0;
        int dificultad = 0;
        boolean Gano = false;
         char Actual = ' ';
        String UsuarioIngresa ="";
        String[] palarasFacil = {"hangman", "scanner", "validar", "ceviche", "strings", "3arrays", "algebra", "program",
            "calculo", "chatgpt", "pokemon", "strokes", "11yonce", "adriana", "bonjovi", "gongoli"};//SIZe 16

        String[] palabrasDificil = {"abc123bac321", "crabominable", "siguatepeque", "cadenascon12", "hollowknight",
            "thebattlecat", "ventiladores", "programacion", "eloteconatol", "alvaritodiaz", "reinapepiada"};//Size 11

        System.out.print("Que Nivel de dificulta desea jugar (0=facil) (1= dificil): ");
        dificultad = entrada.nextInt();
        
 
        
            switch (dificultad) {
                case 0 -> {
                    System.out.println("Iniciando Ahorcado en dificultad facil");
                    int Vidas = 8;
                    int indiceRandom = randomizador.nextInt(0, palarasFacil.length);
                    String PalabraJuego = palarasFacil[indiceRandom];
                    String PalabraOculta = "";
                    do {
                        
                    
                    for (int i = 0; i < PalabraJuego.length(); i++) {
                        PalabraOculta = "_";
                    }
                    System.out.println("Progreso: " + PalabraOculta);
                    System.out.println("La palabra era " + PalabraJuego);

                    
                    boolean EsValido = false;
                    do {
                        System.out.print("Ingrese un caracter: ");
                        UsuarioIngresa = entrada.next().toLowerCase();
                        if (UsuarioIngresa.length() == 0) {
                            System.out.println("ERROR: No Ingreso nada");
                        }else if(UsuarioIngresa.length() > 1){
                            System.out.println("ERROR: ingrese solo 1 caracter porfavor");
                        }else{
                            EsValido = true;
                            }
                        } while (!EsValido);
                        char CaracterIngresado = UsuarioIngresa.charAt(0);

                        for (int i = 0; i < PalabraJuego.length(); i++) {
                            Actual = PalabraJuego.charAt(i);
                            if (Actual == CaracterIngresado) {
                                System.out.println(CaracterIngresado + " es parte de la cadena ");
//                                PalabraOculta.add(Actual);
                            } else {
                                System.out.println(CaracterIngresado + " no es parte de la cadena");
                            }

                        }//FIN del for recorre la palabra y lo compara con lo ingresado 

                    } while (!Gano);

                }//FIN del case 0
            }//FIN del switch


        


        return Palabra;
    }//FIN del metodo para el Ahorcado
    
    

}//FIN de la clase 
