package modelo.jugador.buenos;

public class Arquero extends Vengador{
    private int punteria;
    private int cantidadFlechas;
    public Arquero(String nombre, int nivel, int punteria, int cantidadFlechas){
        super(nombre, nivel);
        if(cantidadFlechas <= 0 || punteria <=0){
            throw new IllegalArgumentException("La cantidad de flechas y la punteria debe ser mayor a 1");
        }
        this.cantidadFlechas=cantidadFlechas;
        this.punteria=punteria;
    }

    public int atacar(){
        if(!estaVivo()){
            throw new IllegalStateException(devolverNombre()+" esta muerto:(");
        }
        if(cantidadFlechas == 0){
            return 0;
        }
        cantidadFlechas--;
        return punteria + devolverNivel() + devolverDanioBase();
    }
}
