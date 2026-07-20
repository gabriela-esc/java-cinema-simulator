package Clases;
public class Espectador {
    //Declaración de propiedades / atributos
    private String nombre;
    private int edad;
    private double dinero;
    //Constructor
    public Espectador (String nombre, int edad, double dinero){
        this.nombre=nombre;
        this.edad=edad;
        this.dinero=dinero;
    }
    
    public String getNombre(){
        return nombre;
    }
    public int getEdad(){
        return edad; 
    }
    public double getDinero(){
        return dinero;
    }
    //Clase que imprime los datos de las variables
    public void mostrarInformacion (){
        System.out.println("DATOS ESPECTADOR:");
        System.out.println("Nombre: "+nombre);
        System.out.println("Edad: "+edad);
        System.out.println("Dinero: "+dinero+" €");
    }  
}