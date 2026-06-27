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
         char Actual = ' ';
        String UsuarioIngresa ="";
        String[] palarasFacil = {"hangman", "scanner", "validar", "ceviche", "strings", "3arrays", "algebra", "program",
            "calculo", "chatgpt", "pokemon", "strokes", "11yonce", "adriana", "bonjovi", "gongoli"};//SIZe 16

        String[] palabrasDificil = {"abc123bac321", "crabominable", "siguatepeque", "cadenascon12", "hollowknight",
            "thebattlecat", "ventiladores", "programacion", "eloteconatol", "alvaritodiaz", "reinapepiada"};//Size 11

        System.out.print("Que Nivel de dificulta desea jugar (0=facil) (1= dificil): ");
        dificultad = entrada.nextInt();
        entrada.nextLine();
        
 
        
            switch (dificultad) {
                case 0 -> {
                    System.out.println("Iniciando Ahorcado en dificultad facil");
                    int Vidas = 8;
                    int indiceRandom = randomizador.nextInt(0, palarasFacil.length);
                    String PalabraJuego = palarasFacil[indiceRandom];
                    char [] PalabraOculta = new char[PalabraJuego.length()];
                    
                    for (int i = 0; i < PalabraJuego.length(); i++) {
                        PalabraOculta[i] = '_';
                    }
                    boolean SALIR = false;
                    do {
                        
                        System.out.println("Vidas " + Vidas);
                        System.out.print("Progreso:");
                        ImprimirArrgelo(PalabraOculta);
                        System.out.println();
                        System.out.println("La palabra era " + PalabraJuego);

                        boolean EsValido = false;
                        
                        do {
                            System.out.print("Ingrese un caracter: ");
                            UsuarioIngresa = entrada.nextLine().toLowerCase();
                            if (UsuarioIngresa.isEmpty()) {
                                System.out.println("ERROR: No Ingreso nada");
                            } else if (UsuarioIngresa.length() > 1) {
                                System.out.println("ERROR: ingrese solo 1 caracter porfavor");
                            } else {
                                EsValido = true;
                            }
                        } while (!EsValido);
                        char CaracterIngresado = UsuarioIngresa.charAt(0);
                        boolean EstaEnLaPalabra = false;

                        for (int i = 0; i < PalabraJuego.length(); i++) {
                            Actual = PalabraJuego.charAt(i);
                            if (Actual == CaracterIngresado) {
                                PalabraOculta[i]=Actual;
                                EstaEnLaPalabra = true;
                            }
                        }//FIN del for recorre la palabra y lo compara con lo ingresado 
                        
                        if (EstaEnLaPalabra) {
                            System.out.println(CaracterIngresado+" esta en la cadena ");
                        }else{
                            System.out.println(CaracterIngresado+" no esta en la cadena ");
                            Vidas--;
                        }
                        if (Vidas == 0   ) {
                            System.out.println("Perdiste la palabra era: "+PalabraJuego);
                            SALIR = true;
                        }
                        
                        String PalabraComparada ="";
                        for (int i = 0; i < PalabraJuego.length(); i++) {
                            PalabraComparada+=PalabraOculta[i];
                        }
                        
                        System.out.println("la palabra "+PalabraComparada);
                        if (PalabraComparada==PalabraJuego && PalabraOculta.length==PalabraJuego.length()) {
                            System.out.println("Felicidades, ganaste esta ronda en modo facil, la cadena era:  "+PalabraJuego);
                            SALIR = true;
                            break;
                        }

                    } while (!SALIR );

            }//FIN del case 0
                
            case 1 -> {
                System.out.println("Iniciando Ahorcado en dificultad dificil");
                int Vidas = 10;
                int indiceRandom = randomizador.nextInt(0, palabrasDificil.length);
                String PalabraJuego = palabrasDificil[indiceRandom];
                char[] PalabraOculta = new char[PalabraJuego.length()];

                for (int i = 0; i < PalabraJuego.length(); i++) {
                    PalabraOculta[i] = '_';
                }
                  boolean SALIR = false;

                do {

                    System.out.println("Vidas " + Vidas);
                    System.out.print("Progreso:");
                    ImprimirArrgelo(PalabraOculta);
                    System.out.println();
                    System.out.println("La palabra era " + PalabraJuego);

                    boolean EsValido = false;
                    do {
                        System.out.print("Ingrese un caracter: ");
                        UsuarioIngresa = entrada.next().toLowerCase();
                        if (UsuarioIngresa.equals(" ")) {
                            System.out.println("ERROR: No Ingreso nada");
                        } else if (UsuarioIngresa.length() > 1) {
                            System.out.println("ERROR: ingrese solo 1 caracter porfavor");
                        } else {
                            EsValido = true;
                        }
                    } while (!EsValido);
                    char CaracterIngresado = UsuarioIngresa.charAt(0);
                    boolean EstaEnLaPalabra = false;

                    for (int i = 0; i < PalabraJuego.length(); i++) {
                        Actual = PalabraJuego.charAt(i);
                        if (Actual == CaracterIngresado) {
                            PalabraOculta[i] = Actual;
                            EstaEnLaPalabra = true;
                        }
                    }//FIN del for recorre la palabra y lo compara con lo ingresado 

                    if (EstaEnLaPalabra) {
                        System.out.println(CaracterIngresado + " esta en la cadena ");
                    } else {
                        System.out.println(CaracterIngresado + " no esta en la cadena ");
                        Vidas--;
                    }
                    
                    if (Vidas == 0) {
                        System.out.println("Perdiste la palabra era: " + PalabraJuego);
                        break;
                    }

                    String PalabraComparada = "";
                    for (int i = 0; i < PalabraJuego.length(); i++) {
                        PalabraComparada += PalabraOculta[i];
                    }

                    System.out.println(PalabraComparada);
                    if (PalabraComparada == PalabraJuego) {
                        System.out.println("Felicidades, ganaste esta ronda en modo dificil, la cadena era:  " + PalabraJuego);
                        break;
                    }

                } while (!SALIR);
            }
        }//FIN del switch


        


        return Palabra;
    }//FIN del metodo para el Ahorcado
    
    public static void SumaZN() {
        int Size = 0;
        boolean esValido = false;
        do {
            System.out.println("Ingrese un Size mayor o igual a 3 para una matrix nxn: ");
            Size = entrada.nextInt();
            
            if (Size >= 3) {
                esValido = true;
            }else{
                System.out.println("ERROR: Size debe de ser mayor o igual a 3");
            }
        } while (!esValido);

    }//FIn del metodo Suma
    
    public static void ImprimirArrgelo(char[] arreglo){
        for (int i = 0; i < arreglo.length; i++) {
            System.out.print(arreglo[i]);
        }
        
    }//FIN del metodo imprimir arreglo 




}//FIN de la clase 
