package com.mycompany.tarea18_introduccionpoo_ejercicio2;

import Clases.Cine;
import Clases.Espectador;
import Clases.Pelicula;

public class Tarea18_IntroduccionPOO_Ejercicio2 {

    public static void main(String[] args) {
        //Objeto de la clase Pelicula.
        Pelicula pelicula=new Pelicula(
                "Godzila",
                1.5,
                18,
                "Jose");
        //Objeto de la clase Espectador.
        Espectador espectador=new Espectador(
                "Sofia",
                18,
                34.50);
        //Objeto de la clase Cine.
        Cine sala=new Cine (
                18,
                30.0,
                pelicula,
                espectador);
        //Llamo al método Sala de la clase Cine. 
        sala.mostrarSala();  
    }
}
