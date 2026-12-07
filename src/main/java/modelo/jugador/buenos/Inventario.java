package modelo.jugador.buenos;

import modelo.arsenal.Objeto;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Inventario {
    private static final int CAPACIDAD_MAXIMA_PESO = 50;
    private List<Objeto> objetos;

    protected Inventario(){
        objetos = new ArrayList<>();
    }

    protected void mostrarInventario(){
        if(objetos.isEmpty()){
            throw new IllegalArgumentException("El inventario esta vacio");
        }
        int i=1;
        for(Objeto x:objetos){
            System.out.println(i+". "+x.mostrarMensaje());
            i++;
        }
    }

    public List<Objeto> devolverInventario(){
        return objetos;
    }

    private int pesoActual(){
        int pesoActual = 0;
        for(Objeto x : objetos){
            pesoActual += x.devolverPeso();
        }
        return pesoActual;
    }

    public void tomarObjeto(Objeto objeto){
        if(objetos.contains(objeto)){
            throw new IllegalArgumentException("Esa pocion ya esta en tu inventario.");
        }
        int pesoSiguiente = pesoActual() + objeto.devolverPeso();
        if(pesoSiguiente > CAPACIDAD_MAXIMA_PESO){
            throw new IllegalArgumentException("Capacidad superada por el objeto a agregar");
        }
        System.out.println("Agregaste "+ objeto.mostrarMensaje());
        objetos.add(objeto);
    }
    public void soltarObjeto(Objeto objeto){
        objetos.remove(objeto);
    }

    public Objeto escogerObjeto(){
        mostrarInventario();
        return objetos.get(escogerOpcion());
    }

    protected int escogerOpcion(){
        Scanner leer = new Scanner(System.in);
        int opcion;
        do {
            System.out.println("Escoja un numero del 1 al "+ objetos.size()+".");
            opcion = leer.nextInt();
        }while(opcion < 1 || opcion > objetos.size());
        return opcion - 1 ;
    }
}
