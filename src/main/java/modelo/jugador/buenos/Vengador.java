package modelo.jugador.buenos;

import modelo.arsenal.Objeto;
import modelo.jugador.Personaje;

import java.util.ArrayList;
import java.util.List;

public abstract class Vengador extends Personaje {
    private Inventario inventario;
    private int danioTemporal;

    protected Vengador(String nombre, int nivel){
        super(nombre,nivel);
        inventario = new Inventario();
        danioTemporal = 0;
    }

    public void establecerDanioBase(int danio){
        danioTemporal = danio;
    }

    public int devolverDanioBase(){
        int danioExtra = danioTemporal;
        danioTemporal = 0;
        return danioExtra;
    }

    public Inventario accederInventario(){
        return inventario;
    }

    // Composicion: el inventario muere con el personaje. Devuelve los objetos
    public List<Objeto> soltarInventario(){
        if(!estaVivo()){
            throw new IllegalArgumentException(devolverNombre()+" esta muerto :(");
        }
        List<Objeto> objetos = new ArrayList<>(inventario.devolverInventario());
        inventario = null;
        return objetos;
    }
}
