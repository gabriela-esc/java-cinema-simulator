package Clases;
public class Pelicula {
    //Declaración de propiedades / atributos
    private String titulo;
    private double duracion;
    private int edadMinima;
    private String director;
    //Construtor
    public Pelicula(
            String titulo, 
            double duracion, 
            int edadMinima,
            String director
    ){
        this.titulo=titulo;
        this.duracion=duracion;
        this.edadMinima=edadMinima;
        this.director=director;
    }
    
    public String getTitulo(){
        return titulo;
    }
    public double getDuracion(){
        return duracion;
    }
    public int getEdadMinima(){
        return edadMinima;
    }
    public String getDirector(){
        return director;
    }
    //Clase que imprime los datos de las variables
    public void mostrarInformacion(){
        System.out.println("DATOS PELÍCULA:");
        System.out.println("Título: "+titulo);
        System.out.println("Duración (en horas): "+duracion);
        System.out.println("Edad Mínima: "+edadMinima);
        System.out.println("Director: "+director);
    } 
}
