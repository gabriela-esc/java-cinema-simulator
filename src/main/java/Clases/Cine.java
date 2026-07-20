package Clases;
public class Cine {
    //Declaración de propiedades / atributos
    private int numeroSala;
    private double precio;
    private Pelicula pelicula;
    private Espectador espectador;
    
    private String [][] asientos;
    private boolean [][] sillas;
    private int ocupados;
    private int libres;
    //Constructor
    public Cine(
            int numeroSala,
            double precio,
            Pelicula pelicula,
            Espectador espectador
    ){
        //Propiedades que se pedirán en main
        this.numeroSala=numeroSala;
        this.precio=precio;
        this.pelicula=pelicula;
        this.espectador=espectador;
        //Propiedades propias de la clase
        this.asientos=new String[8][9];
        this.sillas=new boolean[8][9];
        this.ocupados=0;
        this.libres=0;
        //Inicialización de métodos
        asignarSillas();
        asignarOcupado();
        contarAsientos();
    }
    //Método que asigna a la matriz (sillas) una letra y un número
    private void asignarSillas(){
        //Declaro la varible letra y le asigno valor inicial "A"
        char letraInicial='A';
        //Bucle for iterar por cada fila.
        for(int i=0;i<asientos.length;i++){
            /*Declaro variable numero fila: para que las filas vayan de mayor a 
            menor, le resto el contador al total de filas en cada vuelta*/
            int numeroFila=asientos.length-i;
            /*Bucle for para pasar por cada celda*/
            for(int j=0;j<asientos[i].length;j++){
                /*Asignación a fila i, columna j el numerofila y además una
                letra a partir de la A siguiendo con la secuencia.
                --> Las "" convierten numerofila en un string, para que se pueda
                mezclar con char. 
                --> (char)(letra+j) suma 1 letra (A, B, C, D...)*/
                char letraAsiento = (char) (letraInicial+j);
                asientos[i][j]= numeroFila+String.valueOf(letraAsiento);
            }
        }
    }
    //Clase que asigna a la matriz 2 (sillas) True y False según condición.
    private void asignarOcupado(){
        //Bucle for para iterar 
        for(int i=0;i<sillas.length;i++){
            for(int j=0;j<sillas[i].length;j++){
                //Si Math.random()>=0.5 --> asigna True, else False.
                sillas[i][j]=Math.random()>=0.5;}
        }
    }
    /*Clase que cuenta las sillas "ocupadas" (asignarOcupado=True) 
    y "libres"(asignarOcupado=False)*/
    private void contarAsientos(){ 
        ocupados=0;
        libres=0;
        //Bucle for para iterar por matriz 2.
        for(int i=0; i<sillas.length;i++)
        {for(int j=0;j<sillas[i].length;j++){
            /*Si la posición especificada contiene True suma 1 a la variable 
            ocupados, else suma 1 a la variable libres*/
                if (sillas[i][j]){
                    ocupados++;
                } else {libres++;
                }
            }
        }
    }
    //Clase para mostrar la información recolectada. 
    public void mostrarSala()
    {
        /*Variable para saber el #total de celdas (# de filas x # de celdas en 
        la fila 0)*/
        int numeroTotalAsientos=asientos.length*asientos[0].length;
        //Impresión de información
        System.out.println("Sala de Cine :"+numeroSala);
        pelicula.mostrarInformacion();
        System.out.println("Precio: "+precio+" €");
        espectador.mostrarInformacion();
        System.out.println("El cine tiene: "+numeroTotalAsientos+" asientos");
        System.out.println("De las cuales: "+ocupados+" están ocupados");
        System.out.println("De las cuales: "+libres+" están libres");
    }
}