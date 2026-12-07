package modelo.jugador.buenos;

public class Guerrero extends Vengador{
    private int fuerza;
    public Guerrero(String nombre, int nivel, int fuerza){
        super(nombre, nivel);
        if(fuerza <= 0 ){
            throw new IllegalArgumentException("La fuerza debe ser mayor a 1");
        }
        this.fuerza=fuerza;
    }

    public int atacar(){
        if(!estaVivo()){
            throw new IllegalStateException(devolverNombre()+" esta muerto:(");
        }
        return fuerza + 2 * devolverNivel() + devolverDanioBase() ;
    }
}
